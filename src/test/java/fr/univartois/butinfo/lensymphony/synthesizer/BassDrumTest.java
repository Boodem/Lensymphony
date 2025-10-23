package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.Note;

class BassDrumTest {

    @Test
    void testSingletonInstance() {
        NoteSynthesizer instance1 = BassDrum.getInstance();
        NoteSynthesizer instance2 = BassDrum.getInstance();
        assertSame(instance1, instance2, "BassDrum should be a singleton");
    }

    @Test
    void testSynthesizeReturnsCorrectLength() {
        Note note = new Note() {
            @Override
            public double getFrequency() { return 440; } // La fréquence d'un La
            @Override
            public int getDuration(int tempo) { return 500; } // 500 ms
        };

        BassDrum bassDrum = (BassDrum) BassDrum.getInstance();
        double[] samples = bassDrum.synthesize(note, 120, 0.8);

        int expectedLength = (int) (BassDrum.SAMPLE_RATE * (note.getDuration(120) / 1000.0));
        assertEquals(expectedLength, samples.length, "The sample array should have the correct length");
    }

    @Test
    void testSynthesizeFrequencyZeroReturnsSilence() {
        Note note = new Note() {
            @Override
            public double getFrequency() { return 0; }
            @Override
            public int getDuration(int tempo) { return 500; }
        };

        BassDrum bassDrum = (BassDrum) BassDrum.getInstance();
        double[] samples = bassDrum.synthesize(note, 120, 1.0);

        for (double sample : samples) {
            assertEquals(0.0, sample, "Samples should be zero for a note with frequency 0");
        }
    }

    @Test
    void testSynthesizeExponentialDecay() {
        // Vérifie que le signal décroît avec le temps
        Note note = new Note() {
            @Override
            public double getFrequency() { return 100; }
            @Override
            public int getDuration(int tempo) { return 1000; } // 1 seconde
        };

        BassDrum bassDrum = (BassDrum) BassDrum.getInstance();
        double[] samples = bassDrum.synthesize(note, 120, 1.0);

        assertTrue(samples[0] <= 1.0, "First sample should be <= volume");
        assertTrue(Math.abs(samples[samples.length - 1]) < Math.abs(samples[0]), 
                   "Last sample should be smaller in magnitude due to exponential decay");
    }
}
