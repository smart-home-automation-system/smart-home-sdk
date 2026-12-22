package cloud.cholewa.home.model;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.lang.reflect.ParameterizedType;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * The waste collections of the house (HAS-623, epic HAS-622). Generated from {@code swagger/waste.yaml}; these tests
 * pin the text of every fraction (the JSON carries the text, database-service stores the constant name and the
 * dashboard copies both), the JSON names of a written day and of a served one, what is required, and that no mark
 * of a served day has a default.
 */
class WasteCollectionTest {

    @Test
    void shouldHaveTheseFractionsInThisOrder() {
        assertArrayEquals(
            new WasteFraction[] {WasteFraction.MIXED, WasteFraction.SELECTIVE, WasteFraction.BIO, WasteFraction.BULKY,
                WasteFraction.TEXTILES, WasteFraction.CHRISTMAS_TREES},
            WasteFraction.values());
    }

    // The value is what the JSON carries (@JsonValue / @JsonCreator), the constant name what
    // database-service stores.
    @ParameterizedTest
    @CsvSource({
        "MIXED, mixed",
        "SELECTIVE, selective",
        "BIO, bio",
        "BULKY, bulky",
        "TEXTILES, textiles",
        "CHRISTMAS_TREES, christmas trees"
    })
    void shouldWriteAndReadEveryFractionAsItsText(WasteFraction fraction, String text) {
        assertEquals(text, fraction.getValue());
        assertEquals(text, fraction.toString());
        assertEquals(fraction, WasteFraction.fromValue(text));
        assertEquals(fraction, WasteFraction.fromValue(text.toUpperCase(Locale.ROOT)));
    }

    @ParameterizedTest
    @ValueSource(strings = {"christmas_trees", "paper", "glass", "", " mixed"})
    void shouldRefuseAFractionItDoesNotKnow(String text) {
        assertThrows(IllegalArgumentException.class, () -> WasteFraction.fromValue(text));
    }

    @Test
    void shouldPublishTheseJsonPropertiesOfAWrittenDayAndNoOther() {
        assertEquals(Set.of("date", "fractions"), JsonProperties.of(WasteCollectionEntry.class));
    }

    @Test
    void shouldPublishTheseJsonPropertiesOfAServedDayAndNoOther() {
        assertEquals(Set.of("date", "fractions", "putOutAt", "putOutBy", "advanceRemindedAt", "eveningRemindedAt"),
            JsonProperties.of(WasteCollection.class));
    }

    // A day is a date of the house with 1 to 6 fractions - a list, never a set: the order is
    // kept and database-service refuses a repetition.
    @Test
    void shouldRequireTheDateAndOneToSixFractionsOfBothModels() throws NoSuchMethodException {
        for (Class<?> model : List.of(WasteCollectionEntry.class, WasteCollection.class)) {
            assertEquals(LocalDate.class, model.getMethod("getDate").getReturnType(), model.getSimpleName());
            assertNotNull(model.getMethod("getDate").getAnnotation(NotNull.class), model.getSimpleName());

            assertEquals(List.class, model.getMethod("getFractions").getReturnType(), model.getSimpleName());
            ParameterizedType type = (ParameterizedType) model.getMethod("getFractions").getGenericReturnType();
            assertEquals(WasteFraction.class, type.getActualTypeArguments()[0], model.getSimpleName());
            assertNotNull(model.getMethod("getFractions").getAnnotation(NotNull.class), model.getSimpleName());
            Size size = model.getMethod("getFractions").getAnnotation(Size.class);
            assertEquals(1, size.min(), model.getSimpleName());
            assertEquals(6, size.max(), model.getSimpleName());
        }
    }

    // The marks are the server's: optional, times of the house, and no default - a mark not set
    // is left out of the JSON, never read as "not done".
    @Test
    void shouldLeaveEveryMarkOfAServedDayOptionalAndUnset() throws NoSuchMethodException {
        for (String getter : new String[] {"getPutOutAt", "getAdvanceRemindedAt", "getEveningRemindedAt"}) {
            assertEquals(LocalDateTime.class, WasteCollection.class.getMethod(getter).getReturnType(), getter);
        }
        for (String getter : new String[] {"getPutOutAt", "getPutOutBy", "getAdvanceRemindedAt",
            "getEveningRemindedAt"}) {
            assertNull(WasteCollection.class.getMethod(getter).getAnnotation(NotNull.class), getter);
        }

        WasteCollection day = new WasteCollection();
        assertNull(day.getPutOutAt());
        assertNull(day.getPutOutBy());
        assertNull(day.getAdvanceRemindedAt());
        assertNull(day.getEveningRemindedAt());
    }

    // Who confirmed is a name of the registry: 3-50, as HouseholdMember.name.
    @Test
    void shouldBoundWhoPutTheBinsOutAsTheRegistry() throws NoSuchMethodException {
        Size size = WasteCollection.class.getMethod("getPutOutBy").getAnnotation(Size.class);
        assertEquals(3, size.min());
        assertEquals(50, size.max());
        assertEquals(String.class, WasteCollection.class.getMethod("getPutOutBy").getReturnType());
    }

    // A written day carries no mark: confirmations and reminders survive a rewrite of the year.
    @Test
    void shouldKeepTheMarksOffAWrittenDay() {
        assertTrue(JsonProperties.of(WasteCollectionEntry.class).stream()
            .noneMatch(name -> name.startsWith("putOut") || name.endsWith("RemindedAt")));
    }

    @Test
    void shouldCarryADayWithItsFractionsInTheirOrder() {
        LocalDate monday = LocalDate.of(2027, 2, 8);
        LocalDateTime evening = LocalDateTime.of(2027, 2, 7, 19, 0);
        WasteCollection day = new WasteCollection()
            .date(monday)
            .fractions(List.of(WasteFraction.MIXED, WasteFraction.SELECTIVE, WasteFraction.BIO,
                WasteFraction.CHRISTMAS_TREES))
            .putOutAt(evening.plusMinutes(30))
            .putOutBy("Alice")
            .advanceRemindedAt(evening.minusDays(1).minusHours(10))
            .eveningRemindedAt(evening);

        assertEquals(monday, day.getDate());
        assertEquals(List.of(WasteFraction.MIXED, WasteFraction.SELECTIVE, WasteFraction.BIO,
            WasteFraction.CHRISTMAS_TREES), day.getFractions());
        assertEquals(evening.plusMinutes(30), day.getPutOutAt());
        assertEquals("Alice", day.getPutOutBy());
        assertEquals(evening.minusDays(1).minusHours(10), day.getAdvanceRemindedAt());
        assertEquals(evening, day.getEveningRemindedAt());

        WasteCollectionEntry entry = new WasteCollectionEntry().date(monday).addFractionsItem(WasteFraction.BULKY);
        assertEquals(List.of(WasteFraction.BULKY), entry.getFractions());
    }
}
