# smart-home-sdk

Shared domain and API models of the Smart Home Automation System: room names, device types,
Eaton configuration, RabbitMQ payloads, the household registry, the device registry, the
calendar, the waste collections. A **model-only** library - no
Spring, no logic. Organization-wide rules (who writes code, branches, reviews, releases) are in
the org's `organization.md`; this file holds what is specific to this repository.

## How it is built

- **The source of truth is `swagger/`**, not `src/main/java`. One schema file per domain
  (`home.yaml`, `device-commons.yaml`, `eaton.yaml`, `rabbit.yaml`, `household.yaml`,
  `device-registry.yaml`, `calendar.yaml`, `device-events.yaml`, `household-notification.yaml`, `waste.yaml`);
  `smart-home.yaml` aggregates them and is the only file the generator reads. **A schema that
  is not referenced from `smart-home.yaml` generates nothing** - `shelly.yaml` is such a file
  today, and so are single schemas inside the others (marked `# not used`).
- `mvn verify` runs the OpenAPI generator (models only, custom templates in
  `swagger/templates/`), then the formatter and the import sorter, and writes the classes into
  `src/main/java/cloud/cholewa/home/model`. **The generated classes are committed**: after a
  schema change run `mvn verify` and commit the result together with the schema. Never edit a
  generated class by hand - the next build overwrites it (`mvn clean` deletes the folder).
- **Line endings are LF** (`.gitattributes`, `.editorconfig`, HAS-565): the formatter and the import sorter are set to
  `lineEnding` `LF` - their default `AUTO` wrote CRLF on Windows, and every generated class then showed as changed.
- A change to a template changes **every** generated class: check `git diff` on the models
  that were not meant to change.
- Tests (`src/test`) are plain JUnit on the generated classes - they pin what consumers rely
  on (defaults, enum values, JSON names). There is no Jackson on the test classpath.

## Rules that are easy to break

- **No `jackson-databind`.** The library depends on `jackson-annotations` only (HAS-119): the
  consumers run Jackson 3, whose databind lives in `tools.jackson`, and both major versions
  read the `com.fasterxml.jackson.annotation` annotations. The generator still knows places
  where it wants databind, and the build then fails on
  `package com.fasterxml.jackson.databind... does not exist`. Do not add the dependency -
  change the schema so the generator does not need it.
- **No `uniqueItems`** (HAS-191). It is the known such place: the generator turns the array
  into a `Set` and puts `@JsonDeserialize(as = LinkedHashSet.class)` on the setter. Without
  that annotation Jackson fills a plain `HashSet`, and the order of the items is lost - for
  enums it even differs between two runs of the JVM. A list that must not repeat an item
  stays a list here, and the service that owns the data refuses the repetition.
- **A default makes "not sent" invisible** (HAS-191, and `active` before it). A field with a
  default reads the same whether the caller left it out or sent the default, so an update
  that omits it resets it: `database-service` needed separate activate / deactivate
  operations because `active` defaults to `true`. Give a field a default only when no
  consumer updates it partially. An array is the exception that cannot be helped: the
  generator always starts it as an empty list.
- **`$ref` paths**: inside `swagger/` a sibling file is `./home.yaml#/components/schemas/X`.
  (`eaton.yaml` and `rabbit.yaml` use `../home.yaml`, which works only together with the
  trailing slash in the references of `smart-home.yaml` - do not copy that form.) **The two
  forms do not mix inside one file**: a `./x.yaml` reference added to `rabbit.yaml` fails the
  generator with `Unable to load RELATIVE ref: ./rabbit.yaml/x.yaml` - which is why the device
  event, a RabbitMQ payload, has a file of its own (HAS-221). A new model that refers to
  another file goes into a file referenced without the slash.
- **A default on an enum goes on the enum schema**, should one ever be wanted: a `default`
  written next to a `$ref` is ignored by OpenAPI 3.0.
- **Defaults reach `new X()` and deserialization, not the builder.** The classes carry
  Lombok's `@SuperBuilder` without `@Builder.Default`, so `X.builder().build()` leaves every
  defaulted field `null`.
- **A permission is a value of `MemberPermission`, never a boolean field** (HAS-202). What a
  member may do beyond their role is a list on `HouseholdMember` and `HouseholdProfile`: the
  next thing somebody is allowed is one more enum value, not one more field with a default
  that a partial update would reset. The constant names are what the registry stores - a
  rename needs a migration there, as for `RoomName` and `MemberRole`. **Adding a value is
  cheap here and not for the readers**: a consumer that has the field fails on a value it does
  not know, and `presence-service` reads the whole registry at once - so a new value is
  released, taken by every consumer that deserializes the household models, and only then
  granted to anybody.
- **`readOnly` keeps a setter away, not a value** (HAS-221). For `SmartDevice.id` the generator
  writes no setter and a `@JsonCreator` constructor taking the id instead - so Jackson still
  reads an id a client sends. "The registry gives the id" is a rule of the registry, not of
  the model.
- **A device is described by optional parts the model does not tie together** (HAS-221):
  `SmartDevice` has eight bindings (`inverter` since 1.15.0, HAS-326; `gree` since 1.18.0,
  HAS-377; `blebox` since 1.20.0, HAS-424; `hikvision` since 1.22.0, HAS-445; `xsense` since 1.24.0, HAS-456) and fields of one kind only, all optional. Which of
  them a device must have follows from its vendor and kind, and the schema does not say it
  (`oneOf` was not tried - one flat class is what the registry stores a row of). So the rule
  lives in the registry, and the README says so to every consumer.
- **A new kind or vendor is not additive for a reader of the whole registry** (HAS-377, HAS-424):
  `database-service` and the dashboard read every device, so they move to the SDK that has the value
  first and the registry stores no device of it before; the domain services read by `?kind=` and
  move with their next task.
- **1.8.0 took a field away from a model of 1.7.0** (`BthomeBinding.gatewayDeviceId`, HAS-222) and
  was still a minor: no service had been released on 1.7.0, so nothing could send or expect
  it. That is the only case in which removing a field is not a major - check the consumer
  list of `organization.md` before repeating it. The package 1.7.0 stays in GitHub Packages
  until `cleanup-releases` prunes it: it must never be consumed, the README says so.
- **An enum value with a space** (`opening sensor`, `day off`) becomes a constant with an
  underscore, and `fromValue` reads the value, in any case, never the constant name. Tests pin
  both, because the registry stores the name and the JSON carries the value.
- **An old spelling of a value is read through `x-enum-aliases`** (HAS-289): a list of
  `alias` / `constant` pairs on a top-level enum schema, which `modelEnum.mustache` turns into
  extra checks in `fromValue` after the real values (an inline enum ignores it:
  `modelInnerEnum.mustache` has no such block). The check ignores case, as the values do -
  so `HALL_UP` is read too, as it already was under the old spelling. `RoomName` reads `hall_up` as `HALL_UP` since
  1.10.0, when the value became `hall up`. An alias is a transition, not a second value: drop
  it once no stored row or message carries the old spelling (and say so in the release).
- **`format: uri` makes a `java.net.URI`** (HAS-271), and Bean Validation has no `@Pattern` or
  `@Size` validator for one: the generated class compiles, and the first `@Valid` body fails
  with `UnexpectedTypeException` instead of a 400. A bounded address stays a `string` without the
  format (`PushSubscription.endpoint`). No time type either: OpenAPI 3.0 has none for a local
  time, so a time of day is `HH:mm` text with a pattern (`ApplianceSettings.quietFrom`).
- **Keys of a browser stay off the household models** (HAS-271): `PushSubscription` is a model
  of its own and never a field of `HouseholdMember` or `HouseholdProfile` - a whole write of a
  member would drop it, and the routed read of the household would hand it out. A test pins it.
- **The errands of a member stay off the household models too** (`MemberRequest`, 1.17.0, HAS-408): a
  model of its own, served on endpoints of their own by `database-service`; a client sends `text` and
  `author`, the server sets the rest. A test pins both. Since 1.19.0 (HAS-414) it carries three
  optional server marks - `remindedAt`, `doneAnnouncedAt`, `staleAnnouncedAt` - for the evening
  reminders of `notification-service` and what the author was told.
- **The smog of the household** (1.21.0, HAS-429): `HouseholdEvent` gains `smog warning` / `smog over` and
  `HouseholdNotification` the optional `pm10` / `pm25` (whole ug/m3, from 0) - fields of the one payload, not a
  model of their own, left out for the appliance events. notification-service reads a new event before
  weather-service publishes it.
- **The intercom and the gate** (1.22.0, HAS-445, epic HAS-442): `DeviceKind` gains `intercom` (the door
  station, vendor `hikvision` - the third new `SmartVendor` - with `HikvisionBinding`: address and serial number,
  no account) and `gate` (the Shelly that opens the gate, an ordinary `shelly` device); `HouseholdEvent` gains
  `doorbell ringing` / `gate opened` and `HouseholdNotification` the optional `source` (`GateOpenSource`:
  `screen`, `dashboard`). Both registry values are read by `database-service` and the dashboard before a device
  of them is stored; the events by notification-service before gate-service publishes them. No picture travels:
  the station gives none (HAS-444).
- **A garage gate left open** (1.23.0, HAS-470, epic HAS-442): `HouseholdEvent` gains `garage gate open cold`,
  `garage gate open empty house` (both alarms), `garage gate open long` (a warning) and `garage gate closed`;
  `HouseholdNotification` the optional `openSince` and `temperature` (a `Double`, -60 to 60 - **the first decimal
  bound of the library**: `model.mustache` imports `DecimalMin` / `DecimalMax` since then, and the import sorter
  drops them from every class without one, so no other class changed). `reminder` keeps its 0-10: the publisher
  of the garage events stops repeating at 10. `openingSensors` is allowed for a `gate` too - its description
  only, no new field: a gate with sensors is a garage gate. notification-service (HAS-472) reads the events
  before gate-service publishes them (HAS-475); database-service (HAS-471) and the dashboard accept the list on
  a gate before one is stored.
- **The fire detectors** (1.24.0, HAS-456, epic HAS-455): `DeviceKind` gains `smoke detector`, `co detector` and
  `heat detector` at once (a reader of the whole registry moves only once), `SmartVendor` the fourth new vendor
  `xsense`, `SmartDevice` the binding `xsense` (`XsenseBinding`: `stationSerial` `^SBS50[0-9A-F]{8}$` - the client id
  of the base on the broker - and `deviceId` `^[0-9A-F]{8}$`; the base itself is not a registry device, no
  account of the X-Sense cloud is stored). `HouseholdEvent` gains `fire alarm` and `fire alarm over`,
  `HouseholdNotification` the optional `room` (`RoomName`). database-service (HAS-457) and the dashboard (HAS-458)
  read the registry values before a detector is stored; notification-service (HAS-462) the events before
  safety-service publishes them (HAS-461). The example serials of the schema are invented - the repository is
  public.
- **The entrance panel** (1.25.0, HAS-480, epic HAS-479): `GateOpenSource` gains `panel` - the AMX panel at the door
  as a third way to open the driveway gate. `fromValue` throws on a value it does not know, so notification-service
  (HAS-481) reads it before gate-service publishes it (HAS-483); gate-service maps its own source onto the enum, and
  the dashboard (HAS-482) prints a word it does not know as it comes.
- **The amplifier unlock** (1.26.0, HAS-509, epic HAS-508): `MemberPermission` gains `amplifier_unlock`
  (`AMPLIFIER_UNLOCK`) - the button of media-service that unhangs the amplifier after a loss of the grid. Not
  additive for the readers of the household models: database-service (HAS-510), presence-service (HAS-511),
  appliance-service (HAS-512), gate-service (HAS-513) and the dashboard take 1.26.0 before the permission is
  granted to anybody; notification-service reads the registry with a model of its own.
- **Load shedding** (1.27.0, HAS-521, epic HAS-520): `HouseholdEvent` gains `load shedding started`,
  `load shedding device running` and `load shedding over` - the loads kept off while the house runs on the battery,
  published by energy-service; the subject is the inverter of the registry that tells the grid (the SOLAX).
  `HouseholdNotification` the optional `devices` - a list of names (1-50 each, at most 20 - a short plug name never refuses the whole message) of the loads an event is
  about: plugs of the configuration of energy-service, no subject of the registry. A list, not a set (no
  `uniqueItems`); like every array it starts empty and is left out of the JSON then. notification-service (HAS-522)
  reads the events before energy-service publishes them (HAS-525). They carry `reminder` 0: never repeated.
- **A room opening left open in the cold** (1.28.0, HAS-545, epic HAS-543): `HouseholdEvent` gains
  `room opening open cold` (an alarm) and `room opening closed` (its end) - an opening sensor of a room (a window or
  a door, first the door of sanctum) standing open while it is cold outside, published by heating-service; the
  garage gate keeps its own events, which are worded as a gate. No new field: the payload uses `subject` (the registry
  name of the sensor), `deviceId`, `room` (1.24.0), `openSince` and `temperature` (1.23.0), and `reminder` 0-10 - the
  publisher stops repeating at 10. notification-service (HAS-546) reads the events before heating-service publishes
  them (HAS-547).
- **The driveway gate left open** (1.29.0, HAS-550, epic HAS-548): `HouseholdEvent` gains `driveway gate open long`
  (the one alarm - the gate open for long, whoever is or is not at home; no cold and no empty-house event) and
  `driveway gate closed` (its end, `reminder` 0) - events of their own, so that notification-service words the driveway
  gate and never a garage gate. No new field: `subject` (the gate of the registry), `deviceId`, `openSince` and
  `reminder` 0-10 - the publisher stops repeating at 10. A `gate` with `openingSensors` is now a gate whose state is
  known - a garage gate or the driveway gate; which one is the driveway gate is the rule of gate-service (the room of
  the registry), no longer "the gate without sensors" (the description of the list only). notification-service
  (HAS-551) reads the events before gate-service publishes them (HAS-552..554).
- **A load cut after its work** (1.30.0, HAS-565, epic HAS-520): `HouseholdEvent` gains `load shedding device cut`
  (`LOAD_SHEDDING_DEVICE_CUT`), the fourth load shedding event beside the three of 1.27.0 - a load named in a
  `load shedding device running` message of the episode was cut once its work finished. Same subject (the SOLAX) and
  the existing `devices` (the loads cut in one pass together, each once an episode); no new field, `reminder` 0. A
  load cut at once or switched off by hand is not told. notification-service (HAS-566) reads the event before
  energy-service publishes it (HAS-567).
- **The sauna** (1.31.0, HAS-589, epic HAS-588): `HouseholdEvent` gains `sauna started`, `sauna ready` and
  `sauna heating stalled` (`SAUNA_STARTED`, `SAUNA_READY`, `SAUNA_HEATING_STALLED`) - information of sauna-service,
  none an alarm, each told once a session, `reminder` 0. No new field: `subject` `Sauna`, `deviceId` the probe of the
  cabin in the registry (still required - the owner kept it so, 2026-12-09), `room` `sauna`, `temperature` the cabin at
  the event. **The upper bound of `temperature` went from 60 to 150** - a widened bound, like `channel` in 1.12.0: a
  reader on an older version that validates the payload refuses a hotter reading, so it is the same order as for a new
  event. notification-service (HAS-590) reads the events before sauna-service publishes them; the other publishers are not
  affected (heating and gate switch over no `HouseholdEvent`, energy-service has a `default`).
- **The waste collections** (1.32.0, HAS-623, epic HAS-622): `WasteFraction` (`mixed`, `selective` - paper, glass,
  metals and plastics as one fraction, as the leaflet shows it - `bio`, `bulky`, `textiles`, `christmas trees`), the
  written day `WasteCollectionEntry` (`date`, `fractions` 1-6) and the served day `WasteCollection` (the same plus the
  optional server marks `putOutAt`, `putOutBy`, `advanceRemindedAt`, `eveningRemindedAt`), in `waste.yaml`. Two models,
  not one with read-only marks: a written day carries no mark, so a rewrite of the year cannot touch a confirmation or a
  reminder. No mark has a default - a missing one is unknown, never "not done". `fractions` is a list (no
  `uniqueItems`); database-service refuses a repeated value. New types only, so no reader of a registry moved; a new
  fraction later is read by database-service, notification-service and the dashboard before a day is stored with it.
- **The rain** (1.33.0, HAS-635, epic HAS-630): `HouseholdEvent` gains `rain started`, `rain over` and
  `room opening open rain` (`RAIN_STARTED`, `RAIN_OVER`, `ROOM_OPENING_OPEN_RAIN`), published by weather-service,
  `reminder` 0; `HouseholdNotification` the optional `rainfall` (a `Double` in mm, 0 to 1000) and `openingsKnown`
  (a `Boolean` without a default). `rain started`: `subject` / `deviceId` the station, `occurredAt` the start,
  `openingsKnown` true with the open watched sensors in `devices`, false when they could not be read, missing when
  nothing is said. `rain over`: the same subject, `occurredAt` the last rise, `openSince` the start of the rain,
  `rainfall` the amount. `room opening open rain`: `subject` / `deviceId` the sensor, `room`, `occurredAt`.
  **"All closed" is `openingsKnown` true and no `devices`**: an empty list is left out of the JSON (the rule below), so
  `devices` alone never tells it from "nothing said" - a reader asks `openingsKnown` first, and takes a `null` list (the
  builder) as an empty one; a sensor whose own state is unknown is named in `devices` too, marked by the publisher (the
  mark counts to the 50 characters of an item). notification-service (HAS-636) reads the events before weather-service
  publishes them (HAS-638, HAS-639).
- **Empty collections are omitted from JSON** (`@JsonInclude(NON_EMPTY)` on every class): a
  reader of the JSON treats a missing array as empty.
- **Bounds belong in the schema** (`required`, `minLength`, `pattern`, `enum`, `uniqueItems`):
  the generated model then carries them as Bean Validation annotations or types, and a
  service validates a payload with `@Valid` alone.

## Versioning and consumers

- The pom keeps `0.0.1-SNAPSHOT`; the version comes from the release tag (`package.yml`
  publishes to GitHub Packages of the organization on a GitHub release).
- Additive change -> minor; a tightened or removed field, or a renamed enum value -> think of
  every consumer first. The consumer list is in the org's `organization.md`; a review of a
  change here includes its impact on each of them, recorded on the PR.
- A new **optional** field is safe for a consumer still on the old version only because
  Jackson ignores unknown properties there - when in doubt, run the old jar against the new
  JSON instead of assuming.
- The Installation snippet of `readme.md` is moved to the coming version inside the PR that
  will be released as it (as every release so far) - so release right after the merge, and
  under that number.

## Public repository

No hosts, addresses, tokens or names of household members - examples use invented people and
numbers.
