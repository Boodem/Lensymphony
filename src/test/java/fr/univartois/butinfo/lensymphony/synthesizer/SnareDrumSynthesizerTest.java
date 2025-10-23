package fr.univartois.butinfo.lensymphony.synthesizer;


import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.SnareDrumSynthesizer;

/**
 * Unit tests for SnareDrumSynthesizer.
 */ 
class SnareDrumSynthesizerTest { 

    private static final class DummyNote implements Note {
        private final double frequency;
        private final int durationMs;

        DummyNote(double frequency, int durationMs) {
            this.frequency = frequency;
            this.durationMs = durationMs;
        }

        @Override
        public double getFrequency() {
            return frequency;
        }

        @Override
        public int getDuration(int tempo) {
            return durationMs;
        }
    }

    @Test
    void testSingleton() {
        assertSame(SnareDrumSynthesizer.getInstance(), SnareDrumSynthesizer.getInstance());
    }

    @Test
    void testSynthesizeGeneratesSamples() {
        Note note = new DummyNote(440.0, 200); // frequency ignored by snare, duration 200 ms
        double[] samples = SnareDrumSynthesizer.getInstance().synthesize(note, 120, 0.8);

        assertNotNull(samples);
        assertTrue(samples.length > 0, "Samples should have positive length");

        boolean nonZero = false;
        for (double s : samples) {
            if (Math.abs(s) > 1e-9) {
                nonZero = true;
                break;
            }
        }
        assertTrue(nonZero, "Generated samples should not be all zero (noise expected)");
    }
}
