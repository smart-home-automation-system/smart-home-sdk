package cloud.cholewa.home.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import org.junit.jupiter.api.Test;

/**
 * The enums of the device registry, of the calendar and of the device events. They are
 * generated from {@code swagger/device-registry.yaml}, {@code calendar.yaml} and
 * {@code device-events.yaml}; these tests pin what the consumers rely on: the constant names,
 * which the registry stores, and the values as they travel in JSON.
 */
class DeviceRegistryEnumsTest {

    // The names are what database-service stores and the values what the dashboard and the
    // services read: renaming either needs a migration there, and a release of every reader.
    @Test
    void shouldKnowExactlyTheseDeviceKinds() {
        assertEquals(
            ordered(
                "BLINDS", "blinds",
                "LIGHT", "light",
                "OPENING_SENSOR", "opening sensor",
                "MOTION_SENSOR", "motion sensor",
                "PRESENCE_SENSOR", "presence sensor",
                "WEATHER_STATION", "weather station",
                "BTHOME_GATEWAY", "bthome gateway",
                "TEMPERATURE_SENSOR", "temperature sensor",
                "PUSH_BUTTON", "push button",
                "APPLIANCE", "appliance",
                "INVERTER", "inverter",
                "WATER_VALVE", "water valve",
                "AIR_CONDITIONER", "air conditioner",
                "AIR_QUALITY_SENSOR", "air quality sensor",
                "INTERCOM", "intercom",
                "GATE", "gate",
                "SMOKE_DETECTOR", "smoke detector",
                "CO_DETECTOR", "co detector",
                "HEAT_DETECTOR", "heat detector"
            ),
            namesAndValues(DeviceKind.values(), DeviceKind::getValue)
        );
    }

    // The brand decides how energy-service talks to an inverter (HAS-326); the registry stores
    // the name, as for the kinds.
    @Test
    void shouldKnowExactlyTheseInverterBrands() {
        assertEquals(
            ordered("SOLAX", "solax", "SOFAR", "sofar"),
            namesAndValues(InverterBrand.values(), InverterBrand::getValue)
        );
    }

    // The vendor decides which binding a device has (HAS-377: `gree` for the air conditioners,
    // HAS-424: `blebox` for the air quality sensor, HAS-445: `hikvision` for the door station at the
    // gate, HAS-456: `xsense` for the fire detectors); the registry stores the name, and every
    // reader of the whole registry has to know it first.
    @Test
    void shouldKnowExactlyTheseVendors() {
        assertEquals(
            ordered("SHELLY", "shelly", "EATON", "eaton", "OTHER", "other", "GREE", "gree", "BLEBOX", "blebox",
                "HIKVISION", "hikvision", "XSENSE", "xsense"),
            namesAndValues(SmartVendor.values(), SmartVendor::getValue)
        );
    }

    // What appliance-service publishes and notification-service words (HAS-271): the two share
    // the names, and notification-service has to know a value before anybody publishes it.
    // The smog of weather-service since 1.21.0 (HAS-429), the ring and the opening of the gate of
    // gate-service since 1.22.0 (HAS-445), a garage gate left open since 1.23.0 (HAS-470), a fire alarm of
    // safety-service since 1.24.0 (HAS-456), the rain of weather-service since 1.33.0 (HAS-635).
    @Test
    void shouldKnowExactlyTheseHouseholdEvents() {
        assertEquals(
            ordered(
                "APPLIANCE_FINISHED", "appliance finished",
                "APPLIANCE_REMINDER", "appliance reminder",
                "APPLIANCE_ACKNOWLEDGED", "appliance acknowledged",
                "SMOG_WARNING", "smog warning",
                "SMOG_OVER", "smog over",
                "DOORBELL_RINGING", "doorbell ringing",
                "GATE_OPENED", "gate opened",
                "GARAGE_GATE_OPEN_COLD", "garage gate open cold",
                "GARAGE_GATE_OPEN_EMPTY_HOUSE", "garage gate open empty house",
                "GARAGE_GATE_OPEN_LONG", "garage gate open long",
                "GARAGE_GATE_CLOSED", "garage gate closed",
                "FIRE_ALARM", "fire alarm",
                "FIRE_ALARM_OVER", "fire alarm over",
                "LOAD_SHEDDING_STARTED", "load shedding started",
                "LOAD_SHEDDING_DEVICE_RUNNING", "load shedding device running",
                "LOAD_SHEDDING_OVER", "load shedding over",
                "ROOM_OPENING_OPEN_COLD", "room opening open cold",
                "ROOM_OPENING_CLOSED", "room opening closed",
                "DRIVEWAY_GATE_OPEN_LONG", "driveway gate open long",
                "DRIVEWAY_GATE_CLOSED", "driveway gate closed",
                "LOAD_SHEDDING_DEVICE_CUT", "load shedding device cut",
                "SAUNA_STARTED", "sauna started",
                "SAUNA_READY", "sauna ready",
                "SAUNA_HEATING_STALLED", "sauna heating stalled",
                "RAIN_STARTED", "rain started",
                "RAIN_OVER", "rain over",
                "ROOM_OPENING_OPEN_RAIN", "room opening open rain"
            ),
            namesAndValues(HouseholdEvent.values(), HouseholdEvent::getValue)
        );
        assertEquals(HouseholdEvent.APPLIANCE_FINISHED, HouseholdEvent.fromValue("Appliance Finished"));
    }

    // Where the gate was opened from (HAS-445; the entrance panel since HAS-480): gate-service publishes it with
    // `gate opened`, notification-service words it, so it has to know a value before anybody publishes it.
    @Test
    void shouldKnowExactlyTheseSourcesOfAnOpening() {
        assertEquals(
            ordered("SCREEN", "screen", "DASHBOARD", "dashboard", "PANEL", "panel"),
            namesAndValues(GateOpenSource.values(), GateOpenSource::getValue)
        );
        assertEquals(GateOpenSource.SCREEN, GateOpenSource.fromValue("Screen"));
    }

    // The vocabulary of the Eaton configuration, which amx-service reads a datagram by and
    // database-service maps onto the kinds above; the names are matched by both of them.
    @Test
    void shouldKnowExactlyTheseEatonConfigurationTypes() {
        assertEquals(
            ordered(
                "TEMPERATURE_SENSOR", "temperature sensor",
                "BLINDS", "blinds",
                "LIGHT", "light",
                "DIMMER", "dimmer",
                "OTHER", "other",
                "PUSH_BUTTON", "push button",
                "MOTION_SENSOR", "motion sensor"
            ),
            namesAndValues(SmartDeviceType.values(), SmartDeviceType::getValue)
        );
    }

    @Test
    void shouldKnowExactlyTheseLightKinds() {
        assertEquals(
            ordered("RELAY", "relay", "DIMMER", "dimmer", "RGBW", "rgbw"),
            namesAndValues(LightKind.values(), LightKind::getValue)
        );
    }

    @Test
    void shouldKnowExactlyThesePlacementsOfBlinds() {
        assertEquals(
            ordered("EXTERNAL", "external", "INTERNAL", "internal"),
            namesAndValues(BlindsPlacement.values(), BlindsPlacement::getValue)
        );
    }

    @Test
    void shouldKnowExactlyTheseDayTypes() {
        assertEquals(
            ordered("WORKDAY", "workday", "DAY_OFF", "day off"),
            namesAndValues(DayType.values(), DayType::getValue)
        );
    }

    // The same ten names as RxEventType of amx-service, which reads the event from the
    // datagram - so that service maps one enum to the other by name. Never by position: the
    // order here is the one of the task, not the one of that enum.
    @Test
    void shouldKnowExactlyTheseEatonEvents() {
        assertEquals(
            ordered(
                "SWITCH_ON", "switch on",
                "SWITCH_OFF", "switch off",
                "PUSH_BUTTON_ON", "push button on",
                "PUSH_BUTTON_OFF", "push button off",
                "UP_PRESSED", "up pressed",
                "UP_RELEASED", "up released",
                "DOWN_PRESSED", "down pressed",
                "DOWN_RELEASED", "down released",
                "ANALOG_VALUE", "analog value",
                "STATUS", "status"
            ),
            namesAndValues(EatonRxEvent.values(), EatonRxEvent::getValue)
        );
    }

    // A value with a space in it is read back by that value, in any case - and not by the name
    // of its constant: "OPENING_SENSOR" is not something a client may send.
    @Test
    void shouldReadAValueWithASpaceAndRefuseTheConstantName() {
        assertEquals(DeviceKind.OPENING_SENSOR, DeviceKind.fromValue("opening sensor"));
        assertEquals(DeviceKind.OPENING_SENSOR, DeviceKind.fromValue("Opening Sensor"));
        assertEquals(DayType.DAY_OFF, DayType.fromValue("day off"));
        assertEquals(EatonRxEvent.PUSH_BUTTON_ON, EatonRxEvent.fromValue("push button on"));

        IllegalArgumentException refused =
            assertThrows(IllegalArgumentException.class, () -> DeviceKind.fromValue("OPENING_SENSOR"));
        assertEquals("Unexpected value 'OPENING_SENSOR'", refused.getMessage());
    }

    // Inside Jackson this is a payload that does not deserialize; turning it into a 400 with a
    // readable message is up to the consuming service, as for a role or a room.
    @Test
    void shouldRefuseAValueItDoesNotKnow() {
        assertThrows(IllegalArgumentException.class, () -> DeviceKind.fromValue("thermostat"));
        assertThrows(IllegalArgumentException.class, () -> LightKind.fromValue("neon"));
        assertThrows(IllegalArgumentException.class, () -> BlindsPlacement.fromValue("roof"));
        assertThrows(IllegalArgumentException.class, () -> InverterBrand.fromValue("fronius"));
        assertThrows(IllegalArgumentException.class, () -> SmartVendor.fromValue("daikin"));
        assertThrows(IllegalArgumentException.class, () -> DayType.fromValue("holiday"));
        assertThrows(IllegalArgumentException.class, () -> EatonRxEvent.fromValue("long press"));
        assertThrows(IllegalArgumentException.class, () -> HouseholdEvent.fromValue("APPLIANCE_FINISHED"));
    }

    private static <E extends Enum<E>> Map<String, String> namesAndValues(E[] constants, Function<E, String> value) {
        Map<String, String> result = new LinkedHashMap<>();
        Arrays.stream(constants).forEach(constant -> result.put(constant.name(), value.apply(constant)));
        return result;
    }

    private static Map<String, String> ordered(String... namesAndValues) {
        Map<String, String> result = new LinkedHashMap<>();
        for (int i = 0; i < namesAndValues.length; i += 2) {
            result.put(namesAndValues[i], namesAndValues[i + 1]);
        }
        return result;
    }
}
