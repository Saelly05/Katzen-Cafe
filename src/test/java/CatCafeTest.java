package catcafe;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CatCafeTest {

    private CatCafe cafe;
    private FelineOverLord lightCat;
    private FelineOverLord heavyCat;

    @BeforeEach
    void setUp() {
        // GIVEN: Ein frisches Café und Test-Katzen
        cafe = new CatCafe();
        lightCat = new FelineOverLord("Luna", 3);
        heavyCat = new FelineOverLord("Garfield", 8);
    }

    @Test
    void shouldIncreaseCount_WhenCatIsAdded() {
        // WHEN
        cafe.addCat(lightCat);

        // THEN
        assertEquals(1, cafe.getCatCount(), "Die Anzahl sollte nach dem Hinzufügen 1 sein.");
    }

    @Test
    void shouldThrowException_WhenAddingNullCat() {
        // WHEN & THEN
        assertThrows(NullPointerException.class, () -> cafe.addCat(null),
            "Das Café sollte keine 'Null-Katzen' akzeptieren.");
    }

    @Test
    void shouldFindCat_ByExactName() {
        // GIVEN
        cafe.addCat(heavyCat);

        // WHEN
        FelineOverLord result = cafe.getCatByName("Garfield");

        // THEN
        assertNotNull(result);
        assertEquals("Garfield", result.name());
    }

    @Test
    void shouldReturnNull_WhenNameDoesNotExist() {
        // GIVEN
        cafe.addCat(lightCat);

        // WHEN
        FelineOverLord result = cafe.getCatByName("Felix");

        // THEN
        assertNull(result, "Sollte null liefern, wenn der Name unbekannt ist.");
    }

    @Test
    void shouldReturnNull_WhenSearchingForNullName() {
        // WHEN
        FelineOverLord result = cafe.getCatByName(null);

        // THEN
        assertNull(result, "Die Namenssuche mit null sollte sicher abgefangen werden.");
    }

    @Test
    void shouldFindCat_WithinWeightLimits() {
        // GIVEN
        cafe.addCat(lightCat);  // 3kg
        cafe.addCat(heavyCat);  // 8kg

        // WHEN: Bereich von 5 bis 10kg
        FelineOverLord result = cafe.getCatByWeight(5, 10);

        // THEN
        assertNotNull(result);
        assertEquals("Garfield", result.name());
    }

    @Test
    void shouldBeInclusiveOnLowerWeightBound() {
        // GIVEN
        cafe.addCat(lightCat); // 3kg

        // WHEN: Untergrenze ist exakt das Gewicht der Katze
        FelineOverLord result = cafe.getCatByWeight(3, 5);

        // THEN
        assertNotNull(result, "Die Untergrenze (minWeight) sollte inklusiv sein.");
    }

    @Test
    void shouldBeExclusiveOnUpperWeightBound() {
        // GIVEN
        cafe.addCat(lightCat); // 3kg

        // WHEN: Obergrenze ist exakt das Gewicht der Katze
        FelineOverLord result = cafe.getCatByWeight(0, 3);

        // THEN
        assertNull(result, "Die Obergrenze (maxWeight) sollte exklusiv sein.");
    }

    @Test
    void shouldReturnNull_WhenWeightRangeIsInvalid() {
        // GIVEN
        cafe.addCat(lightCat);

        // WHEN: minWeight ist größer als maxWeight
        FelineOverLord result = cafe.getCatByWeight(10, 5);

        // THEN
        assertNull(result, "Bei ungültiger Range (min > max) sollte null zurückgegeben werden.");
    }

    @Test
    void shouldHandleNegativeMinWeightGracefully() {
        // WHEN
        FelineOverLord result = cafe.getCatByWeight(-5, 10);

        // THEN
        assertNull(result, "Negative Gewichtsangaben sollten sofort zu null führen.");
    }
}
