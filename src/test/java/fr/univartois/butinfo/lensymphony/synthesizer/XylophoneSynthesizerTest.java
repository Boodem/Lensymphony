package fr.univartois.butinfo.lensymphony.synthesizer;


import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.XylophoneSynthesizer;

/**
 * Unit tests for XylophoneSynthesizer.
 */
class XylophoneSynthesizerTest {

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
        assertSame(XylophoneSynthesizer.getInstance(), XylophoneSynthesizer.getInstance());
    }

    @Test
    void testSynthesizeProducesValidSamples() {
        Note note = new DummyNote(523.25, 500); // C5, 500 ms
        double[] samples = XylophoneSynthesizer.getInstance().synthesize(note, 100, 1.0);

        assertNotNull(samples);
        assertTrue(samples.length > 0, "Samples should have positive length");

        boolean nonZero = false;
        for (double s : samples) {
            if (Math.abs(s) > 1e-9) {
                nonZero = true;
                break;
            }
            assertTrue(Double.isFinite(s), "Sample must be finite");
        }
        assertTrue(nonZero, "Generated samples should contain non-zero values");
    }
}
