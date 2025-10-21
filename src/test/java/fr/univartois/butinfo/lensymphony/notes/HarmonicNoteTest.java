package fr.univartois.butinfo.lensymphony.notes;


import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.synthesizer.HarmonicNote;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;

/**
 * Unit tests for HarmonicNote decorator.
 */
class HarmonicNoteTest {

    /**
     * A simple Note implementation for testing.
     */
    private static class TestNote implements Note {
        private final double frequency;
        private final int duration;

        public TestNote(double frequency, int duration) {
            this.frequency = frequency;
            this.duration = duration;
        }

        @Override
        public double getFrequency() {
            return frequency;
        }

        @Override
        public int getDuration(int tempo) {
            return duration;
        }
    }

    /**
     * A simple NoteSynthesizer stub that generates a sine wave for testing.
     */
    private static class StubSynth implements NoteSynthesizer {
        @Override
        public double[] synthesize(Note note, int tempo, double volume) {
            int length = 100; // small test array
            double[] samples = new double[length];
            double freq = note.getFrequency();
            for (int t = 0; t < length; t++) {
                samples[t] = Math.sin(2 * Math.PI * freq * t / SAMPLE_RATE);
            }
            return samples;
        }
    }

    @Test
    void testHarmonicNoteAddsHarmonics() {
        Note testNote = new TestNote(440.0, 500);
        NoteSynthesizer base = new StubSynth();
        HarmonicNote harmonic = new HarmonicNote(base, 5);

        double[] baseSamples = base.synthesize(testNote, 120, 1.0);
        double[] harmonicSamples = harmonic.synthesize(testNote, 120, 1.0);

        assertEquals(baseSamples.length, harmonicSamples.length, "Sample arrays must have same length");

        // Check that at least one sample differs
        boolean differs = false;
        for (int i = 0; i < baseSamples.length; i++) {
            if (baseSamples[i] != harmonicSamples[i]) {
                differs = true;
                break;
            }
        }
        assertTrue(differs, "HarmonicNote should modify the base signal by adding harmonics");
    }

    @Test
    void testHarmonicNoteWithZeroHarmonics() {
        Note testNote = new TestNote(440.0, 500);
        NoteSynthesizer base = new StubSynth();
        HarmonicNote harmonic = new HarmonicNote(base, 0);

        double[] baseSamples = base.synthesize(testNote, 120, 1.0);
        double[] harmonicSamples = harmonic.synthesize(testNote, 120, 1.0);

        // With 0 harmonics, output should equal base
        assertArrayEquals(baseSamples, harmonicSamples, "With 0 harmonics, output must equal base signal");
    }

    @Test
    void testHarmonicNoteWithOneHarmonic() {
        Note testNote = new TestNote(440.0, 500);
        NoteSynthesizer base = new StubSynth();
        HarmonicNote harmonic = new HarmonicNote(base, 1);

        double[] baseSamples = base.synthesize(testNote, 120, 1.0);
        double[] harmonicSamples = harmonic.synthesize(testNote, 120, 1.0);

        // 1 harmonic means no extra added (starts at i=2)
        assertArrayEquals(baseSamples, harmonicSamples, "1 harmonic should not change the base signal");
    }
}
