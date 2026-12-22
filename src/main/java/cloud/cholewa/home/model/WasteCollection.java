package cloud.cholewa.home.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@JsonPropertyOrder({WasteCollection.JSON_PROPERTY_DATE, WasteCollection.JSON_PROPERTY_FRACTIONS,
        WasteCollection.JSON_PROPERTY_PUT_OUT_AT, WasteCollection.JSON_PROPERTY_PUT_OUT_BY,
        WasteCollection.JSON_PROPERTY_ADVANCE_REMINDED_AT, WasteCollection.JSON_PROPERTY_EVENING_REMINDED_AT})
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@NoArgsConstructor
@SuperBuilder
public class WasteCollection {

    public static final String JSON_PROPERTY_DATE = "date";
    private LocalDate date;
    public static final String JSON_PROPERTY_FRACTIONS = "fractions";
    private List<WasteFraction> fractions = new ArrayList<>();
    public static final String JSON_PROPERTY_PUT_OUT_AT = "putOutAt";
    private LocalDateTime putOutAt;
    public static final String JSON_PROPERTY_PUT_OUT_BY = "putOutBy";
    private String putOutBy;
    public static final String JSON_PROPERTY_ADVANCE_REMINDED_AT = "advanceRemindedAt";
    private LocalDateTime advanceRemindedAt;
    public static final String JSON_PROPERTY_EVENING_REMINDED_AT = "eveningRemindedAt";
    private LocalDateTime eveningRemindedAt;

    public WasteCollection date(LocalDate date) {
        this.date = date;
        return this;
    }

    @Nonnull
    @NotNull
    @Valid
    @JsonProperty(JSON_PROPERTY_DATE)
    @JsonInclude(value = JsonInclude.Include.ALWAYS)
    public LocalDate getDate() {
        return date;
    }

    @JsonProperty(JSON_PROPERTY_DATE)
    @JsonInclude(value = JsonInclude.Include.ALWAYS)
    public void setDate(LocalDate date) {
        this.date = date;
    }

    public WasteCollection fractions(List<WasteFraction> fractions) {
        this.fractions = fractions;
        return this;
    }

    public WasteCollection addFractionsItem(WasteFraction fractionsItem) {
        if (this.fractions == null) {
            this.fractions = new ArrayList<>();
        }
        this.fractions.add(fractionsItem);
        return this;
    }

    @Nonnull
    @NotNull
    @Valid
    @Size(min = 1, max = 6)
    @JsonProperty(JSON_PROPERTY_FRACTIONS)
    @JsonInclude(value = JsonInclude.Include.ALWAYS)
    public List<WasteFraction> getFractions() {
        return fractions;
    }

    @JsonProperty(JSON_PROPERTY_FRACTIONS)
    @JsonInclude(value = JsonInclude.Include.ALWAYS)
    public void setFractions(List<WasteFraction> fractions) {
        this.fractions = fractions;
    }

    public WasteCollection putOutAt(LocalDateTime putOutAt) {
        this.putOutAt = putOutAt;
        return this;
    }

    @Nullable
    @Valid
    @JsonProperty(JSON_PROPERTY_PUT_OUT_AT)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public LocalDateTime getPutOutAt() {
        return putOutAt;
    }

    @JsonProperty(JSON_PROPERTY_PUT_OUT_AT)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setPutOutAt(LocalDateTime putOutAt) {
        this.putOutAt = putOutAt;
    }

    public WasteCollection putOutBy(String putOutBy) {
        this.putOutBy = putOutBy;
        return this;
    }

    @Nullable
    @Size(min = 3, max = 50)
    @JsonProperty(JSON_PROPERTY_PUT_OUT_BY)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public String getPutOutBy() {
        return putOutBy;
    }

    @JsonProperty(JSON_PROPERTY_PUT_OUT_BY)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setPutOutBy(String putOutBy) {
        this.putOutBy = putOutBy;
    }

    public WasteCollection advanceRemindedAt(LocalDateTime advanceRemindedAt) {
        this.advanceRemindedAt = advanceRemindedAt;
        return this;
    }

    @Nullable
    @Valid
    @JsonProperty(JSON_PROPERTY_ADVANCE_REMINDED_AT)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public LocalDateTime getAdvanceRemindedAt() {
        return advanceRemindedAt;
    }

    @JsonProperty(JSON_PROPERTY_ADVANCE_REMINDED_AT)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setAdvanceRemindedAt(LocalDateTime advanceRemindedAt) {
        this.advanceRemindedAt = advanceRemindedAt;
    }

    public WasteCollection eveningRemindedAt(LocalDateTime eveningRemindedAt) {
        this.eveningRemindedAt = eveningRemindedAt;
        return this;
    }

    @Nullable
    @Valid
    @JsonProperty(JSON_PROPERTY_EVENING_REMINDED_AT)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public LocalDateTime getEveningRemindedAt() {
        return eveningRemindedAt;
    }

    @JsonProperty(JSON_PROPERTY_EVENING_REMINDED_AT)
    @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
    public void setEveningRemindedAt(LocalDateTime eveningRemindedAt) {
        this.eveningRemindedAt = eveningRemindedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        WasteCollection wasteCollection = (WasteCollection) o;
        return Objects.equals(this.date, wasteCollection.date)
                && Objects.equals(this.fractions, wasteCollection.fractions)
                && Objects.equals(this.putOutAt, wasteCollection.putOutAt)
                && Objects.equals(this.putOutBy, wasteCollection.putOutBy)
                && Objects.equals(this.advanceRemindedAt, wasteCollection.advanceRemindedAt)
                && Objects.equals(this.eveningRemindedAt, wasteCollection.eveningRemindedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, fractions, putOutAt, putOutBy, advanceRemindedAt, eveningRemindedAt);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class WasteCollection {\n");
        sb.append("    date: ").append(toIndentedString(date)).append("\n");
        sb.append("    fractions: ").append(toIndentedString(fractions)).append("\n");
        sb.append("    putOutAt: ").append(toIndentedString(putOutAt)).append("\n");
        sb.append("    putOutBy: ").append(toIndentedString(putOutBy)).append("\n");
        sb.append("    advanceRemindedAt: ").append(toIndentedString(advanceRemindedAt)).append("\n");
        sb.append("    eveningRemindedAt: ").append(toIndentedString(eveningRemindedAt)).append("\n");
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
