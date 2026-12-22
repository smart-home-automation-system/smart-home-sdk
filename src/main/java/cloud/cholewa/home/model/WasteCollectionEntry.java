package cloud.cholewa.home.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.annotation.Nonnull;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@JsonPropertyOrder({WasteCollectionEntry.JSON_PROPERTY_DATE, WasteCollectionEntry.JSON_PROPERTY_FRACTIONS})
@JsonInclude(JsonInclude.Include.NON_EMPTY)
@NoArgsConstructor
@SuperBuilder
public class WasteCollectionEntry {

    public static final String JSON_PROPERTY_DATE = "date";
    private LocalDate date;
    public static final String JSON_PROPERTY_FRACTIONS = "fractions";
    private List<WasteFraction> fractions = new ArrayList<>();

    public WasteCollectionEntry date(LocalDate date) {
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

    public WasteCollectionEntry fractions(List<WasteFraction> fractions) {
        this.fractions = fractions;
        return this;
    }

    public WasteCollectionEntry addFractionsItem(WasteFraction fractionsItem) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        WasteCollectionEntry wasteCollectionEntry = (WasteCollectionEntry) o;
        return Objects.equals(this.date, wasteCollectionEntry.date)
                && Objects.equals(this.fractions, wasteCollectionEntry.fractions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, fractions);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class WasteCollectionEntry {\n");
        sb.append("    date: ").append(toIndentedString(date)).append("\n");
        sb.append("    fractions: ").append(toIndentedString(fractions)).append("\n");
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
