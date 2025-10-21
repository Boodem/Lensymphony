package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class FermataOnTest {

    // Une petite classe mock pour simuler une note de base
    static class MockNote implements Note {
        private final double frequency;
        private final int duration; // durée pour un tempo donné

        MockNote(double frequency, int duration) {
            this.frequency = frequency;
            this.duration = duration;
        }

        @Override
        public double getFrequency() {
            return frequency;
        }

        @Override
        public int getDuration(int tempo) {
            // ignore tempo pour simplifier le test
            return duration;
        }
    }

    @Test
    void testGetFrequency() {
        Note baseNote = new MockNote(440.0, 500);
        FermataOn fermata = new FermataOn(baseNote);

        assertEquals(440.0, fermata.getFrequency(), 0.001, "La fréquence doit être celle de la note de base");
    }

    @Test
    void testGetDuration() {
        int baseDuration = 500;
        Note baseNote = new MockNote(440.0, baseDuration);
        FermataOn fermata = new FermataOn(baseNote);

        int expectedDuration = (int) (baseDuration * 1.8);
        assertEquals(expectedDuration, fermata.getDuration(120), "La durée doit être multipliée par 1.8");
    }

    @Test
    void testMultipleDurations() {
        int[] durations = {100, 250, 500, 1000};
        for (int d : durations) {
            Note baseNote = new MockNote(440.0, d);
            FermataOn fermata = new FermataOn(baseNote);
            assertEquals((int)(d * 1.8), fermata.getDuration(90), "Durée calculée incorrecte pour base " + d);
        }
    }
}
