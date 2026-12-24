package cloud.cholewa.home.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@JsonPropertyOrder({HouseholdNotification.JSON_PROPERTY_EVENT, HouseholdNotification.JSON_PROPERTY_SUBJECT,
        HouseholdNotification.JSON_PROPERTY_DEVICE_ID, HouseholdNotification.JSON_PROPERTY_OCCURRED_AT,
        HouseholdNotification.JSON_PROPERTY_REMINDER, HouseholdNotification.JSON_PROPERTY_ACKNOWLEDGE_PATH,
        HouseholdNotification.JSON_PROPERTY_MEMBER, HouseholdNotification.JSON_PROPERTY_PM10,
        HouseholdNotification.JSON_PROPERTY_PM25, HouseholdNotification.JSON_PROPERTY_SOURCE,
        HouseholdNotification.JSON_PROPERTY_OPEN_SINCE, HouseholdNotification.JSON_PROPERTY_TEMPERATURE,
        HouseholdNotification.JSON_PROPERTY_ROOM, HouseholdNotification.JSON_PROPERTY_DEVICES,
        HouseholdNotification.JSON_PROPERTY_RAINFALL, HouseholdNotification.JSON_PROPERTY_OPENINGS_KNOWN})
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@NoArgsConstructor
@SuperBuilder
public class HouseholdNotification {

    public static final String JSON_PROPERTY_EVENT = "event";
    private HouseholdEvent event;
    public static final String JSON_PROPERTY_SUBJECT = "subject";
    private String subject;
    public static final String JSON_PROPERTY_DEVICE_ID = "deviceId";
    private Long deviceId;
    public static final String JSON_PROPERTY_OCCURRED_AT = "occurredAt";
    private LocalDateTime occurredAt;
    public static final String JSON_PROPERTY_REMINDER = "reminder";
    private Integer reminder;
    public static final String JSON_PROPERTY_ACKNOWLEDGE_PATH = "acknowledgePath";
    private String acknowledgePath;
    public static final String JSON_PROPERTY_MEMBER = "member";
    private String member;
    public static final String JSON_PROPERTY_PM10 = "pm10";
    private Integer pm10;
    public static final String JSON_PROPERTY_PM25 = "pm25";
    private Integer pm25;
    public static final String JSON_PROPERTY_SOURCE = "source";
    private GateOpenSource source;
    public static final String JSON_PROPERTY_OPEN_SINCE = "openSince";
    private LocalDateTime openSince;
    public static final String JSON_PROPERTY_TEMPERATURE = "temperature";
    private Double temperature;
    public static final String JSON_PROPERTY_ROOM = "room";
    private RoomName room;
    public static final String JSON_PROPERTY_DEVICES = "devices";
    private List<@Size(min = 1, max = 50) String> devices = new ArrayList<>();
    public static final String JSON_PROPERTY_RAINFALL = "rainfall";
    private Double rainfall;
    public static final String JSON_PROPERTY_OPENINGS_KNOWN = "openingsKnown";
    private Boolean openingsKnown;

    public HouseholdNotification event(HouseholdEvent event) {
        this.event = event;
        return this;
    }

    @Nonnull
    @NotNull
    @Valid
    @JsonProperty(JSON_PROPERTY_EVENT)
    @JsonInclude(value = JsonInclude.Include.ALWAYS)
    public HouseholdEvent getEvent() {
        return event;
    }

    @JsonProperty(JSON_PROPERTY_EVENT)
    @JsonInclude(value = JsonInclude.Include.ALWAYS)
    public void setEvent(HouseholdEvent event) {
        this.event = event;
    }

    public HouseholdNotification subject(String subject) {
        this.subject = subject;
        return this;
    }

    @Nonnull
    @NotNull
    @Size(min = 3, max = 50)
    @JsonProperty(JSON_PROPERTY_SUBJECT)
    @JsonInclude(value = JsonInclude.Include.ALWAYS)
    public String getSubject() {
        return subject;
    }

    @JsonProperty(JSON_PROPERTY_SUBJECT)
    @JsonInclude(value = JsonInclude.Include.ALWAYS)
    public void setSubject(String subject) {
        this.subject = subject;
    }

    public HouseholdNotification deviceId(Long deviceId) {
        this.deviceId = deviceId;
        return this;
    }

    @Nonnull
    @NotNull
    @Min(1L)
    @JsonProperty(JSON_PROPERTY_DEVICE_ID)
    @JsonInclude(value = JsonInclude.Include.ALWAYS)
    public Long getDeviceId() {
        return deviceId;
    }

    @JsonProperty(JSON_PROPERTY_DEVICE_ID)
    @JsonInclude(value = JsonInclude.Include.ALWAYS)
    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    public HouseholdNotification occurredAt(LocalDateTime occurredAt) {
        this.occurredAt = occurredAt;
        return this;
    }

    @Nonnull
    @NotNull
    @Valid
    @JsonProperty(JSON_PROPERTY_OCCURRED_AT)
    @JsonInclude(value = JsonInclude.Include.ALWAYS)
    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }

    @JsonProperty(JSON_PROPERTY_OCCURRED_AT)
    @JsonInclude(value = JsonInclude.Include.ALWAYS)
    public void setOccurredAt(LocalDateTime occurredAt) {
        this.occurredAt = occurredAt;
    }

    public HouseholdNotification reminder(Integer reminder) {
        this.reminder = reminder;
        return this;
    }

    @Nonnull
    @NotNull
    @Min(0)
    @Max(10)
    @JsonProperty(JSON_PROPERTY_REMINDER)
    @JsonInclude(value = JsonInclude.Include.ALWAYS)
    public Integer getReminder() {
        return reminder;
    }

    @JsonProperty(JSON_PROPERTY_REMINDER)
    @JsonInclude(value = JsonInclude.Include.ALWAYS)
    public void setReminder(Integer reminder) {
        this.reminder = reminder;
    }

    public HouseholdNotification acknowledgePath(String acknowledgePath) {
        this.acknowledgePath = acknowledgePath;
        return this;
    }

    @Nullable
    @Pattern(regexp = "^(/[A-Za-z0-9_-]+)+$")
    @Size(max = 200)
    @JsonProperty(JSON_PROPERTY_ACKNOWLEDGE_PATH)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public String getAcknowledgePath() {
        return acknowledgePath;
    }

    @JsonProperty(JSON_PROPERTY_ACKNOWLEDGE_PATH)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setAcknowledgePath(String acknowledgePath) {
        this.acknowledgePath = acknowledgePath;
    }

    public HouseholdNotification member(String member) {
        this.member = member;
        return this;
    }

    @Nullable
    @Size(min = 3, max = 50)
    @JsonProperty(JSON_PROPERTY_MEMBER)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public String getMember() {
        return member;
    }

    @JsonProperty(JSON_PROPERTY_MEMBER)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setMember(String member) {
        this.member = member;
    }

    public HouseholdNotification pm10(Integer pm10) {
        this.pm10 = pm10;
        return this;
    }

    @Nullable
    @Min(0)
    @JsonProperty(JSON_PROPERTY_PM10)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public Integer getPm10() {
        return pm10;
    }

    @JsonProperty(JSON_PROPERTY_PM10)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setPm10(Integer pm10) {
        this.pm10 = pm10;
    }

    public HouseholdNotification pm25(Integer pm25) {
        this.pm25 = pm25;
        return this;
    }

    @Nullable
    @Min(0)
    @JsonProperty(JSON_PROPERTY_PM25)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public Integer getPm25() {
        return pm25;
    }

    @JsonProperty(JSON_PROPERTY_PM25)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setPm25(Integer pm25) {
        this.pm25 = pm25;
    }

    public HouseholdNotification source(GateOpenSource source) {
        this.source = source;
        return this;
    }

    @Nullable
    @Valid
    @JsonProperty(JSON_PROPERTY_SOURCE)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public GateOpenSource getSource() {
        return source;
    }

    @JsonProperty(JSON_PROPERTY_SOURCE)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setSource(GateOpenSource source) {
        this.source = source;
    }

    public HouseholdNotification openSince(LocalDateTime openSince) {
        this.openSince = openSince;
        return this;
    }

    @Nullable
    @Valid
    @JsonProperty(JSON_PROPERTY_OPEN_SINCE)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public LocalDateTime getOpenSince() {
        return openSince;
    }

    @JsonProperty(JSON_PROPERTY_OPEN_SINCE)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setOpenSince(LocalDateTime openSince) {
        this.openSince = openSince;
    }

    public HouseholdNotification temperature(Double temperature) {
        this.temperature = temperature;
        return this;
    }

    @Nullable
    @DecimalMin("-60")
    @DecimalMax("150")
    @JsonProperty(JSON_PROPERTY_TEMPERATURE)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public Double getTemperature() {
        return temperature;
    }

    @JsonProperty(JSON_PROPERTY_TEMPERATURE)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public HouseholdNotification room(RoomName room) {
        this.room = room;
        return this;
    }

    @Nullable
    @Valid
    @JsonProperty(JSON_PROPERTY_ROOM)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public RoomName getRoom() {
        return room;
    }

    @JsonProperty(JSON_PROPERTY_ROOM)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setRoom(RoomName room) {
        this.room = room;
    }

    public HouseholdNotification devices(List<@Size(min = 1, max = 50) String> devices) {
        this.devices = devices;
        return this;
    }

    public HouseholdNotification addDevicesItem(String devicesItem) {
        if (this.devices == null) {
            this.devices = new ArrayList<>();
        }
        this.devices.add(devicesItem);
        return this;
    }

    @Nullable
    @Size(max = 20)
    @JsonProperty(JSON_PROPERTY_DEVICES)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public List<@Size(min = 1, max = 50) String> getDevices() {
        return devices;
    }

    @JsonProperty(JSON_PROPERTY_DEVICES)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setDevices(List<@Size(min = 1, max = 50) String> devices) {
        this.devices = devices;
    }

    public HouseholdNotification rainfall(Double rainfall) {
        this.rainfall = rainfall;
        return this;
    }

    @Nullable
    @DecimalMin("0")
    @DecimalMax("1000")
    @JsonProperty(JSON_PROPERTY_RAINFALL)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public Double getRainfall() {
        return rainfall;
    }

    @JsonProperty(JSON_PROPERTY_RAINFALL)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setRainfall(Double rainfall) {
        this.rainfall = rainfall;
    }

    public HouseholdNotification openingsKnown(Boolean openingsKnown) {
        this.openingsKnown = openingsKnown;
        return this;
    }

    @Nullable
    @JsonProperty(JSON_PROPERTY_OPENINGS_KNOWN)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public Boolean getOpeningsKnown() {
        return openingsKnown;
    }

    @JsonProperty(JSON_PROPERTY_OPENINGS_KNOWN)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setOpeningsKnown(Boolean openingsKnown) {
        this.openingsKnown = openingsKnown;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        HouseholdNotification householdNotification = (HouseholdNotification) o;
        return Objects.equals(this.event, householdNotification.event)
                && Objects.equals(this.subject, householdNotification.subject)
                && Objects.equals(this.deviceId, householdNotification.deviceId)
                && Objects.equals(this.occurredAt, householdNotification.occurredAt)
                && Objects.equals(this.reminder, householdNotification.reminder)
                && Objects.equals(this.acknowledgePath, householdNotification.acknowledgePath)
                && Objects.equals(this.member, householdNotification.member)
                && Objects.equals(this.pm10, householdNotification.pm10)
                && Objects.equals(this.pm25, householdNotification.pm25)
                && Objects.equals(this.source, householdNotification.source)
                && Objects.equals(this.openSince, householdNotification.openSince)
                && Objects.equals(this.temperature, householdNotification.temperature)
                && Objects.equals(this.room, householdNotification.room)
                && Objects.equals(this.devices, householdNotification.devices)
                && Objects.equals(this.rainfall, householdNotification.rainfall)
                && Objects.equals(this.openingsKnown, householdNotification.openingsKnown);
    }

    @Override
    public int hashCode() {
        return Objects.hash(event, subject, deviceId, occurredAt, reminder, acknowledgePath, member, pm10, pm25, source,
                openSince, temperature, room, devices, rainfall, openingsKnown);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class HouseholdNotification {\n");
        sb.append("    event: ").append(toIndentedString(event)).append("\n");
        sb.append("    subject: ").append(toIndentedString(subject)).append("\n");
        sb.append("    deviceId: ").append(toIndentedString(deviceId)).append("\n");
        sb.append("    occurredAt: ").append(toIndentedString(occurredAt)).append("\n");
        sb.append("    reminder: ").append(toIndentedString(reminder)).append("\n");
        sb.append("    acknowledgePath: ").append(toIndentedString(acknowledgePath)).append("\n");
        sb.append("    member: ").append(toIndentedString(member)).append("\n");
        sb.append("    pm10: ").append(toIndentedString(pm10)).append("\n");
        sb.append("    pm25: ").append(toIndentedString(pm25)).append("\n");
        sb.append("    source: ").append(toIndentedString(source)).append("\n");
        sb.append("    openSince: ").append(toIndentedString(openSince)).append("\n");
        sb.append("    temperature: ").append(toIndentedString(temperature)).append("\n");
        sb.append("    room: ").append(toIndentedString(room)).append("\n");
        sb.append("    devices: ").append(toIndentedString(devices)).append("\n");
        sb.append("    rainfall: ").append(toIndentedString(rainfall)).append("\n");
        sb.append("    openingsKnown: ").append(toIndentedString(openingsKnown)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
