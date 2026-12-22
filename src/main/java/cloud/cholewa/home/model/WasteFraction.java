package cloud.cholewa.home.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum WasteFraction {

    MIXED("mixed"),
    SELECTIVE("selective"),
    BIO("bio"),
    BULKY("bulky"),
    TEXTILES("textiles"),
    CHRISTMAS_TREES("christmas trees");

    private String value;

    WasteFraction(String value) {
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
    public static WasteFraction fromValue(String value) {
        for (WasteFraction b : WasteFraction.values()) {
            if (b.value.equalsIgnoreCase(value)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
}
