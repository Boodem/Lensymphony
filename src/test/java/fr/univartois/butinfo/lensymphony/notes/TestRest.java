package fr.univartois.butinfo.lensymphony.notes;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Rest} class.
 */
class RestTest {

    @Test
    void testFrequencyIsZero() {
        Rest rest = new Rest(NoteValue.QUARTER);
        assertEquals(0.0, rest.getFrequency(), 1e-9,
            "A rest must have a frequency of 0.0");
    }

    @Test
    void testDurationDependsOnTempo() {
        Rest rest = new Rest(NoteValue.QUARTER);
        int duration120 = rest.getDuration(120);
        int duration60 = rest.getDuration(60);

        assertTrue(duration60 > duration120,
            "A slower tempo should produce a longer duration");
    }

    @Test
    void testValueIsStoredCorrectly() {
        Rest rest = new Rest(NoteValue.HALF);
        assertEquals(NoteValue.HALF, rest.getValue(),
            "The note value should be stored and returned correctly");
    }

    @Test
    void testToStringFormat() {
        Rest rest = new Rest(NoteValue.EIGHTH);
        String str = rest.toString();
        assertTrue(str.contains("Rest") && str.contains("EIGHTH"),
            "toString() should contain class name and note value");
    }
}
