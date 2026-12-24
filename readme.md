# smart-home-sdk

[![CI](https://github.com/smart-home-automation-system/smart-home-sdk/actions/workflows/CI.yml/badge.svg)](https://github.com/smart-home-automation-system/smart-home-sdk/actions/workflows/CI.yml)
![GitHub Release Date - Published_At](https://img.shields.io/github/release-date/smart-home-automation-system/smart-home-sdk?style=plastic)
![GitHub Release](https://img.shields.io/github/v/release/smart-home-automation-system/smart-home-sdk?style=plastic)

![GitHub top language](https://img.shields.io/github/languages/top/smart-home-automation-system/smart-home-sdk?style=plastic)
![Java](https://img.shields.io/badge/java-21-yellow?style=plastic)

![GitHub issues](https://img.shields.io/github/issues/smart-home-automation-system/smart-home-sdk?style=plastic)
![GitHub contributors](https://img.shields.io/github/contributors/smart-home-automation-system/smart-home-sdk?style=plastic)
![GitHub pull requests](https://img.shields.io/github/issues-pr-raw/smart-home-automation-system/smart-home-sdk?style=plastic)

![GitHub last commit](https://img.shields.io/github/last-commit/smart-home-automation-system/smart-home-sdk?style=plastic)
![GitHub commit activity](https://img.shields.io/github/commit-activity/m/smart-home-automation-system/smart-home-sdk?style=plastic)

Shared domain and API models for the smart-home-automation-system services. The model
classes (`cloud.cholewa.home.model`) are generated at build time from the OpenAPI schemas
in [`swagger/`](swagger/) (`smart-home.yaml` aggregates the home, device-commons, Eaton,
RabbitMQ, household, device-registry, calendar, device-events, household-notification and waste schemas) and cover room names, device vendors/types, Eaton gateway
configuration and datagram replies, RabbitMQ message payloads such as `TemperatureMessage`,
and the household registry (`HouseholdMember` with its Wi-Fi devices, `MemberPhoneDetails`,
and with its role, rooms and permissions - `MemberRole`, `MemberPermission`), and - since
1.7.0 - the device registry (`SmartDevice` and its bindings), the calendar of workdays and
days off (`CalendarDay`) and the event of an AMX device (`DeviceEvent`), and - since 1.13.0 -
the settings of an appliance (`ApplianceSettings`), the household notification
(`HouseholdNotification`) and the push subscription of a browser (`PushSubscription`), and - since
1.15.0 - the inverter as a device of the registry (`InverterBinding`, `InverterBrand`), and - since
1.16.0 - the water valve as a device kind (`DeviceKind.WATER_VALVE`), and - since 1.17.0 - the
errand of one household member for another (`MemberRequest`), and - since 1.18.0 - the air
conditioner as a device of the registry (`DeviceKind.AIR_CONDITIONER`, `GreeBinding`,
`SmartVendor.GREE`), and - since 1.19.0 - the marks of the reminders and announcements of a
`MemberRequest`, and - since 1.20.0 - the air quality sensor as a device of the registry
(`DeviceKind.AIR_QUALITY_SENSOR`, `BleboxBinding`, `SmartVendor.BLEBOX`), and - since 1.21.0 - the smog
of the household (`HouseholdEvent.SMOG_WARNING`, `SMOG_OVER`, `HouseholdNotification.pm10` / `pm25`), and -
since 1.22.0 - the intercom and the gate as devices of the registry (`DeviceKind.INTERCOM`, `GATE`,
`HikvisionBinding`, `SmartVendor.HIKVISION`) and their household events (`HouseholdEvent.DOORBELL_RINGING`,
`GATE_OPENED`, `HouseholdNotification.source`, `GateOpenSource`), and - since 1.23.0 - a garage gate left
open (`HouseholdEvent.GARAGE_GATE_OPEN_COLD`, `GARAGE_GATE_OPEN_EMPTY_HOUSE`, `GARAGE_GATE_OPEN_LONG`,
`GARAGE_GATE_CLOSED`, `HouseholdNotification.openSince` / `temperature`) and the opening sensors of a gate
(`SmartDevice.openingSensors` for the kind `gate`), and - since 1.24.0 - the fire detectors as devices of the
registry (`DeviceKind.SMOKE_DETECTOR`, `CO_DETECTOR`, `HEAT_DETECTOR`, `XsenseBinding`, `SmartVendor.XSENSE`)
and their household events (`HouseholdEvent.FIRE_ALARM`, `FIRE_ALARM_OVER`, `HouseholdNotification.room`), and - since
1.25.0 - the entrance panel as a source of an opening of the gate (`GateOpenSource.PANEL`), and - since 1.26.0 -
the permission to unhang the amplifier (`MemberPermission.AMPLIFIER_UNLOCK`), and - since 1.27.0 - the household
events of load shedding during a grid outage (`HouseholdEvent.LOAD_SHEDDING_STARTED`, `LOAD_SHEDDING_DEVICE_RUNNING`,
`LOAD_SHEDDING_OVER`, `HouseholdNotification.devices`), and - since 1.28.0 - the household events of a room opening
(a window or a door) left open while it is cold outside (`HouseholdEvent.ROOM_OPENING_OPEN_COLD`,
`ROOM_OPENING_CLOSED`), published by heating-service and read first by notification-service, and - since 1.29.0 -
the household events of the driveway gate left open (`HouseholdEvent.DRIVEWAY_GATE_OPEN_LONG`, `DRIVEWAY_GATE_CLOSED`),
published by gate-service and read first by notification-service, and - since 1.30.0 - the household event of a
load cut after its work during a load shedding (`HouseholdEvent.LOAD_SHEDDING_DEVICE_CUT`), published by
energy-service and read first by notification-service, and - since 1.31.0 - the household events of the sauna
(`HouseholdEvent.SAUNA_STARTED`, `SAUNA_READY`, `SAUNA_HEATING_STALLED`), published by sauna-service and read first
by notification-service, and - since 1.32.0 - the waste collections of the house (`WasteFraction`, the written day
`WasteCollectionEntry` and the served day `WasteCollection` with its marks), kept by database-service, reminded by
notification-service and shown by the dashboard, and - since 1.33.0 - the household events of the rain
(`HouseholdEvent.RAIN_STARTED`, `RAIN_OVER`, `ROOM_OPENING_OPEN_RAIN`, `HouseholdNotification.rainfall` /
`openingsKnown`), published by weather-service and read first by notification-service.

Current consumers: `aircon-service`, `amx-service`, `appliance-service`, `blinds-service`, `boiler-service`,
`database-service`, `energy-service`, `gate-service`, `heating-service`, `light-service`, `notification-service`,
`media-service`, `presence-service`, `sauna-service`, `shelly-cloud-service`, `water-service`, `weather-service`.

## Installation

The artifact is published to GitHub Packages by the [`package.yml`](.github/workflows/package.yml)
workflow on release.

```xml
<dependency>
    <groupId>cloud.cholewa</groupId>
    <artifactId>smart-home-sdk</artifactId>
    <version>1.33.0</version>
</dependency>
```

Add the organization's GitHub Packages repository (requires a GitHub token with
`read:packages` in your Maven `settings.xml`):

```xml
<repositories>
    <repository>
        <id>github-org-smart-home</id>
        <url>https://maven.pkg.github.com/smart-home-automation-system/*</url>
    </repository>
</repositories>
```

## Usage

All models are plain Jackson-annotated classes — enums with case-insensitive
`@JsonCreator` factories and DTOs with builders and fluent setters:

```java
TemperatureMessage message = TemperatureMessage.builder()
    .date(LocalDateTime.now())
    .room(RoomName.LIVING_ROOM)
    .temperature(21.5)
    .build();

RoomName room = RoomName.fromValue("living room");
```

A room of two words is written with a space (`living room`, `hall down`). `HALL_UP` was the
one exception until 1.10.0 (`hall_up`); it is `hall up` now, and `RoomName.fromValue` still
reads `hall_up` as `HALL_UP` - a transition, so that a service on 1.10.0 understands one still
on 1.9.0. A service on 1.9.0 or older does **not** read `hall up`: no room may be set to it
before every reader has moved.

### Household member: role and rooms

Since 1.4.0 a `HouseholdMember` carries what the web dashboard shows that person:

| Field | Type | In JSON |
|---|---|---|
| `role` | `MemberRole` - `admin` or `resident` | optional, **no default**: left out, it reads as `null` - "not sent" |
| `rooms` | `List<RoomName>` | optional; a member can have several rooms or none, in the order they are to be shown |
| `permissions` | `List<MemberPermission>` (since 1.6.0) | optional; what the member may do beyond their role, none for most |

```java
HouseholdMember member = new HouseholdMember()
    .name("Anna")
    .phone("+48505602702")
    .role(MemberRole.ADMIN)
    .addRoomsItem(RoomName.OFFICE)
    .addRoomsItem(RoomName.SANCTUM);
```

```json
{"name":"Anna","phone":"+48505602702","active":true,"role":"admin","rooms":["office","sanctum"]}
```

What a consumer has to know:

- **A missing `role` is `null`, not `resident`.** The model has no default on purpose, so the
  registry (`database-service`) can tell "not sent" from "make this member a resident": it
  makes a new member a resident and leaves the role of an existing one alone when an update
  does not name it. The registry itself always answers with a role.
- **A missing `rooms` cannot be told from an empty one**: both read as an empty list, and an
  empty list is left out of the JSON on the way out (the model omits empty collections, like
  `devices`). A reader treats a missing `rooms` as "no rooms"; an update that must not touch
  the rooms has to send them again.
- **`permissions` (since 1.6.0) behave like the rooms**: a list of `MemberPermission`, empty
  unless something was granted, left out of the JSON while empty, and not told apart from "not
  sent" - so a registry has to give them an operation of their own instead of honouring them in
  a partial update (`database-service` does from the release that takes 1.6.0; an older one
  ignores the field). Two permissions so far: `heating_switch` - the member may switch the
  heating of the whole house from their own page of the dashboard - and (since 1.26.0)
  `amplifier_unlock` - the member is offered the button that unhangs the amplifier after a loss
  of the grid (media-service). A permission decides what the interface offers; nothing behind
  the gateway checks it.
- **A new value of `MemberPermission` is not additive for a reader.** A consumer whose model
  has the field fails on a value it does not know (below), and `presence-service` reads the
  whole registry in one call: one stored value it cannot read stops its detection. Every
  consumer that deserializes `HouseholdMember` or `HouseholdProfile` moves to the release with
  the new value **before** the registry stores it for anybody. For `amplifier_unlock` (1.26.0)
  these are `database-service`, `presence-service`, `appliance-service`, `gate-service` and the
  dashboard; `notification-service` reads the registry with a model of its own.
- **The model does not check the rooms for repetitions or for `null` items** - it is a plain
  list, which keeps the order. Refusing `["office","office"]` is the registry's job.
- **An unknown role, room or permission does not deserialize**: `MemberRole.fromValue`,
  `RoomName.fromValue` and `MemberPermission.fromValue` throw `IllegalArgumentException("Unexpected value '...'")` inside
  Jackson. Turning that into a 400 with a readable message is up to the consuming service.
- **`HouseholdMember.builder()` applies no defaults** - a member built that way has `null`
  rooms (and a `null` `active`) unless they are set. `new HouseholdMember()` and
  deserialization start with an empty list.

### Household profile: what the dashboard may know

Since 1.5.0 `HouseholdProfile` is a household member as the web dashboard needs them - the
name, the role, the rooms and (since 1.6.0) the permissions, and **nothing else**: no phone number, no devices. It is the body
of a read that every browser in the house makes (`GET /home/household/profiles` of
`database-service`), which is why it is a model of its own and not a `HouseholdMember` with
fields left empty - there is no field to fill by mistake.

| Field | Type | In JSON |
|---|---|---|
| `name` | `String`, 3-50 | always |
| `role` | `MemberRole` | always |
| `rooms` | `List<RoomName>` | left out when empty: a missing `rooms` means none |
| `permissions` | `List<MemberPermission>` | left out when empty: a missing `permissions` means none |

```json
{"name":"Anna","role":"resident","rooms":["sanctum","office"],"permissions":["heating_switch"]}
```

- **There is no `active`.** A profile exists for an active member only; whoever answers with
  profiles leaves the others out. The model cannot say it - it is the producer's rule.
- **The model does not make the role present**: `role` is required in the schema, but a
  producer that leaves it unset writes `"role":null`. The registry never does (the column is
  not null); a client still reads anything but `admin` as the role that reaches the least.
- The builder applies no defaults here either: `HouseholdProfile.builder()` without
  `.rooms(...)` has `null` rooms.

### Device registry: a device of the house

Since 1.7.0 `SmartDevice` is one device as the registry of `database-service` holds it - what
it is, where it is and how it is reached. The domain services (weather, blinds, light, heating)
and the dashboard read it.

| Field | Type | Notes |
|---|---|---|
| `id` | `Long` | given by the registry; left out of the JSON until it has one |
| `name` | `String`, 3-50 | required |
| `room` | `RoomName` | required |
| `kind` | `DeviceKind` | required: `blinds`, `light`, `opening sensor`, `motion sensor`, `presence sensor`, `weather station`, `bthome gateway`, `temperature sensor` (since 1.8.0), `push button` (since 1.9.0), `appliance` (since 1.13.0), `inverter` (since 1.15.0), `water valve` (since 1.16.0), `air conditioner` (since 1.18.0), `air quality sensor` (since 1.20.0), `intercom`, `gate` (since 1.22.0), `smoke detector`, `co detector`, `heat detector` (since 1.24.0) |
| `enabled` | `Boolean` | required, **no default** |
| `vendor` | `SmartVendor` | required: `shelly`, `eaton`, `other`, `gree` (since 1.18.0), `blebox` (since 1.20.0), `hikvision` (since 1.22.0), `xsense` (since 1.24.0) |
| `shelly` | `ShellyBinding` | `address` (IPv4) and `generation` (1-4) required; `deviceId`, `channel` (0-299, since 1.12.0; 0-3 before) optional |
| `eaton` | `EatonBinding` | `gateway` (`EatonGatewayType`) and `point` (1-99) |
| `bthome` | `BthomeBinding` | `address` (Bluetooth MAC, lowercase, colons) - and no gateway, since 1.8.0 |
| `lightKind` | `LightKind` | lights only: `relay`, `dimmer`, `rgbw` |
| `placement` | `BlindsPlacement` | blinds only: `external`, `internal` |
| `positioning` | `Boolean` | blinds only, **no default** |
| `openingSensors` | `List<Long>` | blinds (since 1.11.0): the registry ids of the `opening sensor`s of the window, none when the window has no sensor; a gate (since 1.23.0): the sensors on the gate itself - a gate with them is a gate whose state is known, a garage gate or (since 1.29.0) the driveway gate |
| `appliance` | `ApplianceSettings` | appliances only (since 1.13.0): how a cycle is read from the power draw and how the household is reminded |
| `inverter` | `InverterBinding` | inverters only (since 1.15.0): the brand, the serial number and how the inverter is reached |
| `gree` | `GreeBinding` | Gree air conditioners only (since 1.18.0): the address and the MAC of the unit |
| `blebox` | `BleboxBinding` | BleBox air quality sensors only (since 1.20.0): the address and the id of the sensor |
| `hikvision` | `HikvisionBinding` | Hikvision door stations only (since 1.22.0): the address and the serial number of the station |
| `xsense` | `XsenseBinding` | X-Sense detectors only (since 1.24.0): `stationSerial` - the base station the detector is paired with, `SBS50` and eight upper-case hexadecimal digits - and `deviceId` - the id the base gives it, eight upper-case hexadecimal digits; what the base publishes the detector under on MQTT. The base itself is not a registry device |

```json
{"id":17,"name":"Office window","room":"office","kind":"blinds","enabled":true,"vendor":"shelly",
 "shelly":{"address":"192.0.2.17","generation":2,"deviceId":"shellyplus2pm-a1b2c3d4e5f6","channel":0},
 "placement":"external","positioning":true}
```

What a consumer has to know:

- **The model does not check which binding belongs to a device.** One of `shelly`, `eaton`,
  `bthome`, `inverter` (since 1.15.0), `gree` (since 1.18.0), `blebox` (since 1.20.0) and `hikvision` (since 1.22.0) is expected, by the vendor and the kind; so is `lightKind` for a light only. `@Valid`
  checks each binding that is there and nothing between the fields - the rule is the
  registry's to keep when a device is stored.
- **Nothing has a default**, so a partial update can tell "not sent" from a value. `enabled` is
  required for that reason; the registry enables and disables a device with operations of its
  own.
- **The model reads an `id` that is sent.** There is no setter, but Jackson fills it through
  the constructor - which is how a reader of the registry gets it. Whoever stores a device
  ignores the id of the payload.
- **`generation` is the number the device reports about itself** (`gen`), 1 to 4. A client
  asks one thing of it: `1` is a Gen1 device (HTTP actions and polling), anything from `2`
  on - Plus, Pro, Gen3, Gen4 - speaks the same RPC and reports over MQTT. Compare with
  `>= 2`, never with `== 2`.
- **`deviceId` is the first part of the routing key** of everything the device publishes over
  MQTT (`<deviceId>.status.switch:0`). Letters, digits, `-` and `_` only - a dot or a slash
  would split the key - and the case is the device's own. A Gen1 device has none.
- **`openingSensors` link blinds to the sensors of their own window** (since 1.11.0), not to the
  room: one open window of a room must not change the other blinds there. Two ids for a window
  with two sashes, none for a window without a sensor - which a reader takes as a closed window.
  The list is empty from the constructor, `null` from the builder and left out of the JSON while
  empty: read all three as "none". The registry checks that each id is an opening sensor and that
  only blinds carry the list. **A whole-device write (`PUT`) that leaves the list out removes the
  link**, so a client that writes blinds moves to 1.11.0 before any link is stored; a reader on
  an older release only ignores the field (the mapper of Spring Boot ignores unknown properties;
  a mapper built by hand has to be told to).
- **A gate carries `openingSensors` too** (since 1.23.0, HAS-470): the sensors on the gate itself. A `gate`
  with sensors is a gate whose state (open, closed) is known, and gate-service watches how long it
  stands open; a `gate` without one is opened blind. Since 1.29.0 (HAS-550) the driveway gate carries a sensor
  too: which `gate` is the driveway gate is the rule of gate-service (the room of the registry), not "the gate
  without sensors" - the description of the list changed, not the model. No new field, so a reader changes
  nothing; the rule "only blinds carry the list" becomes "only blinds and gates" in the registry
  (`database-service`, and the copy of its rules in the dashboard) - both move before a gate with sensors is
  stored. What holds for blinds holds here: a whole-device write that leaves the list out removes the link.
- **The fire detectors** (since 1.24.0, HAS-456, epic HAS-455): three new `DeviceKind`s and the fourth new vendor
  since the registry began, `xsense`, reached by `XsenseBinding` alone. The three kinds come at once so that a
  reader of the whole registry moves only once - `database-service` (HAS-457) and the dashboard (HAS-458) take
  1.24.0 before the first detector is stored; safety-service reads by `?kind=`.
- **A relay with four outputs is four devices** of the registry, told apart by `channel`. Since
  1.12.0 a channel may also be a dynamic component of 200 to 299 - the zone of a presence sensor
  (`presencezone:200`); which kind may have which is the registry's rule, so a reader takes the
  channel as it comes and never assumes it is below 4.
- **A Bluetooth sensor is not bound to a gateway** (since 1.8.0; 1.7.0 had a `gatewayDeviceId`
  no release of a service ever used). A sensor broadcasts to whoever hears it: every device
  of the kind `bthome gateway` may deliver its readings, a second gateway in range is a second
  way to the same sensor. The address is the identity of the sensor - the registry holds an
  address once, so a sensor is one device of one kind - and a service that reads a gateway
  finds the device of a reading by it, whichever gateway brought it, expecting the same
  reading from two of them. **Not settled**: how a gateway names a sensor in what it
  publishes (the address, or a number of its own that its configuration maps to the address);
  that mapping belongs to the service that reads the gateway.
- **A kind says nothing of the binding.** `temperature sensor` (since 1.8.0) is today a room
  sensor of the AMX system, on an Eaton binding, and may tomorrow be a Bluetooth one: check
  which binding a device has before reading it.
- **`DeviceKind` is the vocabulary of the registry, `SmartDeviceType` the older one of the
  Eaton configuration** (`EatonDeviceConfiguration`, `EatonConfigurationResponse`), which
  `amx-service` still asks in. They share five names and are not interchangeable: a `dimmer`
  there is a `light` with `lightKind` `dimmer` here. A new reader of devices uses the
  registry models. `push button` and `motion sensor` (in `SmartDeviceType` since 1.9.0) only
  report: an Eaton push button or PIR sensor is never sent anything.
- **Do not build on 1.7.0.** It was published a few hours before 1.8.0 with a
  `BthomeBinding.gatewayDeviceId` that is required there and gone here; no service was ever
  released on it.
- **A new `DeviceKind` is not additive for a reader**: a consumer fails on a value it does not
  know, so a new kind is released and taken by every reader of the registry before a device
  of that kind is stored. The constant names (`OPENING_SENSOR`) are what the registry stores.
  **The same holds for a new `SmartDeviceType`**, whose reader is `amx-service`: it has to run
  a version that knows `push button` and `motion sensor` before `database-service` answers
  either of them for a data point - on an older one every datagram of that point fails its
  lookup.
- **`appliance` (1.13.0) follows the same rule - for the readers that get every kind.** The
  services read the registry by kind (`?kind=` - amx, blinds, heating, light, weather), so an
  appliance never reaches them and they need no bump for it. A read without a kind does get it:
  the dashboard (the devices page, and My room with `?room=` - the plugs stand in rooms) and
  `database-service` itself, whose exhaustive `switch`es over `DeviceKind` stop compiling until
  they name `APPLIANCE`. Release 1.13.0, move the dashboard and `database-service` to it, and
  only then register the plugs.
- **`ApplianceSettings` (since 1.13.0)** - the part of a device of the kind `appliance`, all of it
  required and nothing with a default, since the registry stores all eight or none:

  | Field | Bounds | Meaning |
  |---|---|---|
  | `runningAboveWatts` | 5-3000 | above this draw the appliance runs |
  | `idleBelowWatts` | 0-100 | below this draw it is idle |
  | `minRunMinutes` | 1-180 | the draw has to stay above that long before it is a cycle |
  | `finishedAfterMinutes` | 1-60 | the draw has to stay below that long before the cycle has finished |
  | `reminderEveryMinutes` | 5-180 | the time between two reminders |
  | `maxReminders` | 0-10 | how many reminders follow the first message at most |
  | `quietFrom` / `quietTo` | `HH:mm` | the local time of the house in which no reminder goes; an end before the start runs over midnight, an end equal to the start is no quiet time |

  The quiet times are text, not `LocalTime`: OpenAPI 3.0 has no local time and the library takes
  no databind. That the part is there exactly for `appliance`, and that `idleBelowWatts` is below
  `runningAboveWatts`, are rules of the registry.

  ```json
  {"id":64,"name":"Zmywarka","room":"kitchen","kind":"appliance","enabled":true,"vendor":"shelly",
   "shelly":{"address":"192.0.2.64","generation":1,"channel":0},
   "appliance":{"runningAboveWatts":20,"idleBelowWatts":3,"minRunMinutes":5,"finishedAfterMinutes":10,
                "reminderEveryMinutes":30,"maxReminders":4,"quietFrom":"22:00","quietTo":"07:00"}}
  ```
- **`inverter` (1.15.0) follows the rule of `appliance`**: the services read the registry by kind
  (`?kind=` - amx, appliance, blinds, heating, light, weather) and never get an inverter, so they
  need no bump for it. `database-service` moves to 1.15.0 before the first inverter is stored - its
  exhaustive `switch`es name every kind, and on an older release a stored inverter would not map.
  The dashboard reads every kind without the SDK and shows one it does not know as it comes.
- **`water valve` (1.16.0, HAS-311) follows the same rule**: a Shelly Gen2+ device (the Neo valve of the
  garage) with the `shelly` binding, read by water-service by `?kind=water valve`. `database-service`
  moves to 1.16.0 before the first valve is stored; the readers of the whole registry take it with HAS-312.
- **`air conditioner` and the vendor `gree` (1.18.0, HAS-377) follow the same rule**, for the new
  value of `SmartVendor` too: aircon-service reads the registry by `?kind=air conditioner`, and no
  other service ever gets a Gree device - nor a `DeviceEvent` of one. `database-service` (HAS-378) and
  the dashboard (its copy of the enums and its devices form) move first, before the first unit is stored.
- **`GreeBinding` (since 1.18.0)** - the part of a Gree `air conditioner`, and its only binding: a unit
  has no `shelly`, `eaton`, `bthome`, `inverter` or `blebox`, and its vendor is `gree`.

  | Field | Bounds | Meaning |
  |---|---|---|
  | `address` | IPv4 | required; the address of the unit, reserved for it in DHCP - aircon-service talks to it there over UDP, never by a broadcast |
  | `mac` | 12 hex digits, lower case, no separators | required; as the unit gives it in its answers and as every command names it - not the colon-separated form of `bthome` or of the household devices |

  The key of a unit is not in the model on purpose: aircon-service binds every unit when it starts
  and never stores the key. That the part is there exactly for a Gree `air conditioner` is a rule
  of the registry.

  ```json
  {"id":140,"name":"Air conditioner","room":"office","kind":"air conditioner","enabled":true,
   "vendor":"gree","gree":{"address":"192.0.2.59","mac":"02005e0000a1"}}
  ```
- **`air quality sensor` and the vendor `blebox` (1.20.0, HAS-424) follow the same rule**, for the
  second new value of `SmartVendor` too: weather-service reads the registry by
  `?kind=air quality sensor`, and no other service ever gets a BleBox device. `database-service`
  (HAS-425) and the dashboard (its copy of the enums and its devices form, HAS-426) move first -
  no sensor is stored until both run 1.20.0.
- **`BleboxBinding` (since 1.20.0)** - the part of a BleBox `air quality sensor`, and its only
  binding: a sensor has no `shelly`, `eaton`, `bthome`, `inverter` or `gree`, and its vendor is `blebox`.

  | Field | Bounds | Meaning |
  |---|---|---|
  | `address` | IPv4 | required; the address of the sensor, reserved for it in DHCP - weather-service polls it there over HTTP, the sensor pushes nothing |
  | `deviceId` | 12 hex digits, lower case | required; the id `GET /info` of the device gives - it tells the sensor from another device answering at the same address |

  That the part is there exactly for a BleBox `air quality sensor` is a rule of the registry.

  ```json
  {"id":145,"name":"Air sensor","room":"garden","kind":"air quality sensor","enabled":true,
   "vendor":"blebox","blebox":{"address":"192.0.2.23","deviceId":"0123456789ab"}}
  ```
- **`intercom`, `gate` and the vendor `hikvision` (1.22.0, HAS-445) follow the same rule**, for the
  third new value of `SmartVendor` too: gate-service reads the registry by `?kind=intercom` and
  `?kind=gate`. An `intercom` is the door station at the gate, a Hikvision one with its `hikvision`
  binding only; a `gate` is the Shelly that gives the drive of the gate its pulse, with its `shelly`
  binding and the vendor `shelly`. `database-service` and the dashboard (its copy of the enums and its
  devices form) move first - neither device is stored until both run 1.22.0.
- **`HikvisionBinding` (since 1.22.0)** - the part of a Hikvision `intercom`, and its only binding: a
  station has no `shelly`, `eaton`, `bthome`, `inverter`, `gree` or `blebox`, and its vendor is `hikvision`.

  | Field | Bounds | Meaning |
  |---|---|---|
  | `address` | IPv4 | required; the address of the station, reserved for it in DHCP |
  | `serialNumber` | 9-64, letters, digits, `-`, `(`, `)`, starting with a letter or a digit | required; as `System/deviceInfo` of the station gives it - the model, the date of manufacture and the serial in one word |

  No account of the station is in the model: the bridge of the cluster logs in with a secret. That the
  part is there exactly for a Hikvision `intercom` is a rule of the registry.

  ```json
  {"id":901,"name":"Intercom","room":"garden","kind":"intercom","enabled":true,"vendor":"hikvision",
   "hikvision":{"address":"192.0.2.93","serialNumber":"DS-KV0000-WE1(B)0120200101RRA00000001"}}
  ```
- **`InverterBinding` (since 1.15.0)** - the part of a device of the kind `inverter`, and its only
  binding: an inverter has no `shelly`, `eaton` or `bthome`, and its vendor is `other`.

  | Field | Bounds | Meaning |
  |---|---|---|
  | `brand` | `InverterBrand`: `solax`, `sofar` | required; decides how energy-service talks to it |
  | `serialNumber` | 5-40, capitals and digits | required; as on the plate |
  | `address` | IPv4 | what answers for it on the home network - the dongle of a SOLAX, the logger of a SOFAR; left out for an inverter read from a cloud only |
  | `registrationNumber` | 5-20, capitals and digits | SOLAX only: the registration number of the dongle - the cloud knows the inverter by it, and the local API of the dongle takes it as its password |
  | `loggerSerial` | `Long`, 1-4294967295 | SOFAR only: the serial number of the Solarman logger, four bytes of every frame |
  | `batterySerialNumber` | 5-40, capitals and digits | optional: the battery the inverter charges |

  Which brand needs and refuses which field, and that the part is there exactly for `inverter`,
  are rules of the registry.

  ```json
  {"id":120,"name":"Inverter","room":"boiler","kind":"inverter","enabled":true,"vendor":"other",
   "inverter":{"brand":"solax","serialNumber":"H1234567890ABC","address":"192.0.2.120",
               "registrationNumber":"SABCDEFGHI","batterySerialNumber":"B1234567890ABC"}}
  ```

### Calendar: workdays and days off

Since 1.7.0 `CalendarDay` is one day of the calendar of the house: `date` (a `LocalDate`),
`type` (`DayType`: `workday` or `day off`) and an optional `reason` (up to 100 characters -
the name of the holiday, or what the household wrote).

```json
{"date":"2026-11-11","type":"day off","reason":"Independence Day"}
```

### Waste collections: the schedule of the collection company

Since 1.32.0 (HAS-623, epic HAS-622) the yearly schedule of the collection company is a list of dated collection days,
never a recurrence rule - holidays move collections. `database-service` keeps it, `notification-service` reminds the
recipients of it and the dashboard shows it.

`WasteFraction` - what is collected, JSON as text:

| Constant | JSON | Notes |
|---|---|---|
| `MIXED` | `mixed` | the black bin |
| `SELECTIVE` | `selective` | paper, glass, metals and plastics together - one fraction on the leaflet |
| `BIO` | `bio` | |
| `BULKY` | `bulky` | an unusual collection, announced a weekend ahead |
| `TEXTILES` | `textiles` | an unusual collection, announced a weekend ahead |
| `CHRISTMAS_TREES` | `christmas trees` | rides on a regular day |

`WasteCollectionEntry` - a day as it is written (the body of the write of a whole year):

| Field | Type | Notes |
|---|---|---|
| `date` | `LocalDate` | required; a date of the house |
| `fractions` | `List<WasteFraction>`, 1-6 | required; a list, not a set - database-service refuses a repeated value |

`WasteCollection` - a day as database-service serves it:

| Field | Type | Notes |
|---|---|---|
| `date` | `LocalDate` | required |
| `fractions` | `List<WasteFraction>`, 1-6 | required |
| `putOutAt` | `LocalDateTime` | optional; when a member confirmed the bins were put out, house time - the first confirmation stays |
| `putOutBy` | `String`, 3-50 | optional; who confirmed it, a member of the registry |
| `advanceRemindedAt` | `LocalDateTime` | optional; when the advance reminder was taken by at least one recipient - sent once |
| `eveningRemindedAt` | `LocalDateTime` | optional; when the evening reminder was taken by at least one recipient - sent once |

```json
{"date":"2027-02-08","fractions":["mixed","selective","bio","christmas trees"],"putOutAt":"2027-02-07T19:30:00","putOutBy":"Alice","advanceRemindedAt":"2027-02-06T09:00:00","eveningRemindedAt":"2027-02-07T19:00:00"}
```

- **No mark has a default**: one not set is left out of the JSON, and a reader never takes a missing mark as "not
  done" - it is unknown, as with a server too old to serve it.
- **A written day carries no mark**: confirmations and reminders are the server's and survive a rewrite of the year.
- **New types only** - no reader of a registry moves for them. A new `WasteFraction` later is not additive for the
  readers of the schedule: database-service, notification-service and the dashboard take it before a day is stored
  with it.

### Device event: what a device of the AMX system reported

Since 1.7.0 `DeviceEvent` is the RabbitMQ payload `amx-service` publishes for an Eaton
datagram on the virtual host of the devices.

| Field | Type | Notes |
|---|---|---|
| `at` | `LocalDateTime` | required; a local date-time of the house, no offset - like `TemperatureMessage.date` |
| `vendor` | `SmartVendor` | required |
| `gateway` | `EatonGatewayType` | required |
| `point` | `Integer`, 1-99 | required |
| `event` | `EatonRxEvent` | required: `switch on`, `switch off`, `push button on`, `push button off`, `up pressed`, `up released`, `down pressed`, `down released`, `analog value`, `status` |
| `value` | `Integer` | only for `analog value` and `status` |

```json
{"at":"2026-10-12T18:30:05","vendor":"eaton","gateway":"blinds","point":44,"event":"up pressed"}
```

The event names the device the way the datagram does - gateway and point - not by the
registry: the consumer looks the device up there and drops the event of a point it does not
know.

### Household notification: what the household is told

Since 1.13.0 `HouseholdNotification` is the payload of the `household` category of the
notification exchange - JSON, unlike the plain text of `alert` and `info`. It says what happened
and to which device; `notification-service` words it, in Polish, for the household's Discord
channel, SMS and Web Push. **No text travels in the payload.**

| Field | Type | Notes |
|---|---|---|
| `event` | `HouseholdEvent` | required: `appliance finished`, `appliance reminder`, `appliance acknowledged`, `smog warning` and `smog over` (since 1.21.0 - the start and the end of an episode of bad air outside, published by weather-service; the subject is the air quality sensor), `doorbell ringing` and `gate opened` (since 1.22.0 - a ring at the gate and an opening of the gate, published by gate-service; the subject of a ring is the `intercom`, of an opening the `gate`), `garage gate open cold`, `garage gate open empty house`, `garage gate open long` and `garage gate closed` (since 1.23.0 - a garage gate left open while it is cold outside or while nobody is at home, both alarms, or simply for long, a warning, and the end of any of them; published by gate-service, the subject is the garage `gate`), `fire alarm` and `fire alarm over` (since 1.24.0 - the start and the end of an alarm of a smoke, CO or heat detector, published by safety-service; the subject is the detector), `load shedding started`, `load shedding device running` and `load shedding over` (since 1.27.0 - the loads kept off while the house runs on the battery, published by energy-service; the subject is the inverter that tells the grid), `room opening open cold` and `room opening closed` (since 1.28.0 - a window or a door of a room left open while it is cold outside, an alarm, and its end; published by heating-service, the subject is the opening sensor), `driveway gate open long` and `driveway gate closed` (since 1.29.0 - the driveway gate left open for long, the one alarm of that gate whoever is or is not at home, and its end; published by gate-service, the subject is the driveway `gate`, never a garage gate), `load shedding device cut` (since 1.30.0 - a load told as running during a load shedding and cut once its work finished, the loads cut in one pass named together in `devices`, each once an episode; published by energy-service, the subject is the inverter as for the other load shedding events), `sauna started`, `sauna ready` and `sauna heating stalled` (since 1.31.0 - the sauna lit, the cabin hot enough, and its heating stalled before it got ready; information, none of them an alarm, each told once a session and never repeated; published by sauna-service, the subject is `Sauna` with the id of the probe of the cabin in the registry, `room` is `sauna` and `temperature` the cabin at the event), `rain started`, `rain over` and `room opening open rain` (since 1.33.0 - an episode of rain began, it ended, and an opening found open while it rains; published by weather-service, the subject of the first two is the weather station, of the third the opening sensor; never repeated) |
| `subject` | `String`, 3-50 | required; the name of the device as the registry has it - for a `sauna ...` event (since 1.31.0) `Sauna`, not the name of its probe |
| `deviceId` | `Long`, from 1 | required; the id of the device in the registry |
| `occurredAt` | `LocalDateTime` | required; a local date-time of the house, like `DeviceEvent.at`; for `rain over` (since 1.33.0) the last rise of the rain gauge |
| `reminder` | `Integer`, 0-10 | required; the reminders before this message - 0 for `appliance finished`, and for `appliance acknowledged` the number that had been sent; for a `garage gate open ...` event, `room opening open cold` and `driveway gate open long` 0 is the first message and 1 its first repeat, so its publisher stops repeating at 10; their closing events carry 0 |
| `acknowledgePath` | `String`, up to 200 | optional; the path of the application where the household acknowledges it - segments of letters, digits, `-` and `_` only, so no host, `//`, `..` or query |
| `member` | `String`, 3-50 | optional (since 1.14.0); the household member who did it, by their registry name - for `appliance acknowledged` who acknowledged it in the application. Information for the message, not a proof of the chore |
| `pm10`, `pm25` | `Integer`, from 0 | optional (since 1.21.0); the PM10 and PM2.5 outside in ug/m3 the smog message quotes - the reading that opened the episode for `smog warning`, the one that closed it for `smog over`; left out for every other event |
| `source` | `GateOpenSource` | optional (since 1.22.0); where the gate was opened from - `screen` (the indoor screen of the intercom), `dashboard` (the application, with the `member` who opened it) or `panel` (the entrance panel at the door, since 1.25.0); for `gate opened` only |
| `openSince` | `LocalDateTime` | optional (since 1.23.0); since when the gate or the opening is open, a local date-time of the house - for the `garage gate open ...` events and `garage gate closed`, `room opening open cold` / `room opening closed` (since 1.28.0) and `driveway gate open long` / `driveway gate closed` (since 1.29.0); for `rain over` (since 1.33.0) the start of the rain; left out for every other event |
| `temperature` | `Double`, -60 to 150 | optional (since 1.23.0); in degrees Celsius - outside, the reading that made `garage gate open cold` and `room opening open cold` an alarm; the cabin of the sauna at the moment of a `sauna ...` event (since 1.31.0, which raised the upper bound from 60 to 150); left out for every other event |
| `room` | `RoomName` | optional (since 1.24.0); the room of the detector of a `fire alarm` / `fire alarm over`, so that notification-service words it without reading the registry; also the room of the opening sensor of a `room opening ...` event (since 1.28.0) and `sauna` for a `sauna ...` event (since 1.31.0); left out for every other event |
| `devices` | `List<String>`, up to 20 of 1-50 | optional (since 1.27.0); the loads of a `load shedding ...` event by the names the household calls them; the open watched openings of `rain started` (since 1.33.0). An empty list is left out of the JSON, so it reads the same as a missing one |
| `rainfall` | `Double`, 0 to 1000 | optional (since 1.33.0); the rain of the whole episode in mm, for `rain over`; left out for every other event and when it is not known |
| `openingsKnown` | `Boolean` | optional (since 1.33.0), **no default**; for `rain started`: `true` - the watched openings were read, `devices` names the open ones, and without `devices` all are closed (one whose own state is unknown is named too, marked by the publisher); `false` - they could not be read; missing - nothing is said about them |

```json
{"event":"appliance reminder","subject":"Zmywarka","deviceId":64,"occurredAt":"2026-10-23T19:40:00",
 "reminder":1,"acknowledgePath":"/room"}
```

A new `HouseholdEvent` is read by `notification-service` before anybody publishes it: the two of the smog
(1.21.0, HAS-429) are worded by notification-service in HAS-430, and weather-service publishes them only
once that runs - an event it does not know fails its read of the message. The same holds for the ring and the
opening of the gate (1.22.0, HAS-445) and for a new `GateOpenSource`: notification-service (HAS-451) reads them
before gate-service publishes them (HAS-452). And for the four events of a garage gate (1.23.0, HAS-470):
notification-service (HAS-472) words them before gate-service publishes them (HAS-475). And for the fire alarm
(1.24.0, HAS-456): notification-service (HAS-462) words it before safety-service publishes it (HAS-461). And for
the source `panel` (1.25.0, HAS-480): notification-service (HAS-481) reads it before gate-service publishes it (HAS-483) -
`GateOpenSource.fromValue` throws on a value it does not know, so an older reader refuses the whole `gate opened`. And for the two events of the driveway gate (1.29.0, HAS-550):
notification-service (HAS-551) words them before gate-service publishes them (HAS-552..554). And for the load cut
after its work (1.30.0, HAS-565): notification-service (HAS-566) words it before energy-service publishes it (HAS-567).
And for the three events of the sauna (1.31.0, HAS-589): notification-service (HAS-590) words them before sauna-service
publishes them. **A new event is not additive for a reader with an exhaustive `switch` over `HouseholdEvent`** - it
fails to compile, or meets the value it does not know, until it adds the cases (notification-service). The other
publishers are not affected - heating-service and gate-service switch over no `HouseholdEvent`, the one `switch` of
energy-service has a `default` - and take 1.31.0 with their next task. 1.31.0 also raises the upper bound of `temperature` to 150: a reader on an older version that
validates the payload refuses a hotter reading, so the same order holds. And for the three events of the rain
(1.33.0, HAS-635): notification-service (HAS-636) words them before weather-service publishes them (HAS-638, HAS-639).

```json
{"event":"smog warning","subject":"Air quality sensor","deviceId":145,"occurredAt":"2026-11-12T18:20:00",
 "reminder":0,"pm10":112,"pm25":78}
```

```json
{"event":"gate opened","subject":"Gate","deviceId":902,"occurredAt":"2026-11-17T16:29:06",
 "reminder":0,"source":"dashboard","member":"Anna"}
```

```json
{"event":"garage gate open cold","subject":"Garage gate left","deviceId":903,"occurredAt":"2026-11-18T18:45:00",
 "reminder":0,"openSince":"2026-11-18T18:30:00","temperature":7.5}
```

```json
{"event":"sauna ready","subject":"Sauna","deviceId":904,"occurredAt":"2026-12-12T19:05:00",
 "reminder":0,"room":"sauna","temperature":65.4}
```

```json
{"event":"rain started","subject":"Weather station","deviceId":905,"occurredAt":"2026-12-27T13:05:00",
 "reminder":0,"devices":["Window left"],"openingsKnown":true}
```

```json
{"event":"rain over","subject":"Weather station","deviceId":905,"occurredAt":"2026-12-27T14:15:00",
 "reminder":0,"openSince":"2026-12-27T13:05:00","rainfall":2.3}
```

```json
{"event":"driveway gate open long","subject":"Gate","deviceId":902,"occurredAt":"2026-12-02T08:40:00",
 "reminder":0,"openSince":"2026-12-02T08:30:00"}
```

### Push subscription: a browser of a household member

Since 1.13.0 `PushSubscription` is one browser that takes Web Push messages - what it answers
to `PushManager.subscribe`, as the installed application hands it over.

| Field | Type | Notes |
|---|---|---|
| `endpoint` | `String`, 1-2000 | required; `https://` only; what tells two subscriptions apart |
| `keys` | `PushSubscriptionKeys` | required: `p256dh` (87-88) and `auth` (22-24), base64url |
| `userAgent` | `String`, up to 500 | optional; for the household to tell its browsers apart |
| `createdAt` | `LocalDateTime` | given by the registry, which ignores one that is sent |

- **A model of its own, never a field of `HouseholdMember`.** `database-service` keeps the
  subscriptions on endpoints of their own: a whole write of a member cannot drop them, and no
  read of the household hands the keys out.
- **`endpoint` is text, not `java.net.URI`**: Bean Validation has no `@Pattern` or `@Size` for a
  `URI`, and a validated body would fail with `UnexpectedTypeException`. Whom a sender may post
  to beyond `https://` (the hosts of the push services) is for the sender to decide - the
  model takes any https address, so a sender that does not check the host can be made to
  call one inside the network.
- **Never log a subscription whole.** The generated `toString` prints `p256dh` and `auth` in
  clear; log the endpoint.

### Member request: an errand for a household member

Since 1.17.0 `MemberRequest` is an errand one member writes for another - "buy bread" - which
`database-service` keeps and `notification-service` texts to its recipient once, the next morning
(epic HAS-407).

| Field | Type | Who sets it | Notes |
|---|---|---|---|
| `id` | `Long` | the server | read only - a constructor argument, no setter |
| `member` | `String`, 3-50 | the server | the recipient, from the address of the request |
| `text` | `String`, 1-100 | **the client** | required; one line - no line break, tab or other control character, not only spaces |
| `author` | `String`, 3-50 | **the client** | required; the member of the profile of the dashboard, checked by the server |
| `createdAt` | `LocalDateTime` | the server | when it was stored, house time |
| `sentAt` | `LocalDateTime` | the server | when the SMS that carried it was accepted; left out until then |
| `doneAt` | `LocalDateTime` | the server | when it was ticked off; left out while pending |
| `doneBy` | `String`, 3-50 | the server | who ticked it off; left out while pending |
| `remindedAt` | `LocalDateTime` | the server | since 1.19.0: when the last evening reminder that carried it was accepted; left out until the first |
| `doneAnnouncedAt` | `LocalDateTime` | the server | since 1.19.0: when its author was told it was ticked off; set at once when the author ticked it |
| `staleAnnouncedAt` | `LocalDateTime` | the server | since 1.19.0: when its author was told it is still open some days after its SMS (how many is notification-service's); told once |

- **A client sends `text` and `author` only.** A body that carries the other fields is accepted
  and they are ignored - the server owns them; the model cannot tell them apart from what a
  client sends (`readOnly` keeps a setter away from `id`, not a value).
- **A model of its own, never a field of `HouseholdMember`**, like `PushSubscription`: a whole
  write of a member cannot drop the requests, and the read of the registry stays as it is.
- **The bounds of `text` are those of a Java `String`**: `@Size` counts UTF-16 code units, so an
  emoji outside the basic plane takes two of the 100 - the same count as `length` of a JavaScript
  string. The pattern uses Unicode classes (`\p{Cc}`, `\p{Zl}`, `\p{Zp}`): a JavaScript copy of the
  rule needs the `u` flag, without it `\p` is the letter `p`.
- **Spaces around the text pass the model**: trimming is the server's (`database-service`), the model
  only refuses a text of spaces alone.
- No new enum value: the readers of the registries need no move.
- **The three marks of 1.19.0 (HAS-414) are optional and the server's**: `notification-service`
  reminds the recipient at 20:00 and tells the author, `database-service` stores when. A consumer
  still on 1.18.0 ignores them (Jackson leaves unknown properties alone), so the services move in
  their own order: `database-service` first, then `notification-service`.

To add or change a model, edit the relevant schema in `swagger/` and reference it from
`swagger/smart-home.yaml`; `mvn verify` regenerates the sources in
`src/main/java/cloud/cholewa/home/model`.
