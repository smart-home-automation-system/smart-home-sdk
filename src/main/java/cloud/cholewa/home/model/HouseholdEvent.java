package cloud.cholewa.home.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum HouseholdEvent {

    APPLIANCE_FINISHED("appliance finished"),
    APPLIANCE_REMINDER("appliance reminder"),
    APPLIANCE_ACKNOWLEDGED("appliance acknowledged"),
    SMOG_WARNING("smog warning"),
    SMOG_OVER("smog over"),
    DOORBELL_RINGING("doorbell ringing"),
    GATE_OPENED("gate opened"),
    GARAGE_GATE_OPEN_COLD("garage gate open cold"),
    GARAGE_GATE_OPEN_EMPTY_HOUSE("garage gate open empty house"),
    GARAGE_GATE_OPEN_LONG("garage gate open long"),
    GARAGE_GATE_CLOSED("garage gate closed"),
    FIRE_ALARM("fire alarm"),
    FIRE_ALARM_OVER("fire alarm over"),
    LOAD_SHEDDING_STARTED("load shedding started"),
    LOAD_SHEDDING_DEVICE_RUNNING("load shedding device running"),
    LOAD_SHEDDING_OVER("load shedding over"),
    ROOM_OPENING_OPEN_COLD("room opening open cold"),
    ROOM_OPENING_CLOSED("room opening closed"),
    DRIVEWAY_GATE_OPEN_LONG("driveway gate open long"),
    DRIVEWAY_GATE_CLOSED("driveway gate closed"),
    LOAD_SHEDDING_DEVICE_CUT("load shedding device cut"),
    SAUNA_STARTED("sauna started"),
    SAUNA_READY("sauna ready"),
    SAUNA_HEATING_STALLED("sauna heating stalled"),
    RAIN_STARTED("rain started"),
    RAIN_OVER("rain over"),
    ROOM_OPENING_OPEN_RAIN("room opening open rain");

    private String value;

    HouseholdEvent(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    @JsonCreator
    public static HouseholdEvent fromValue(String value) {
        for (HouseholdEvent b : HouseholdEvent.values()) {
            if (b.value.equalsIgnoreCase(value)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
}
