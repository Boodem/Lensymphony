package fr.univartois.butinfo.lensymphony.notes;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.synthesizer.HarmonicNote;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;

/**
 * Unit tests for {@link HarmonicNote}.
 */
class HarmonicNoteTest {

    private Note testNote;
    private NoteSynthesizer baseSynth;

    /**
     * A simple test implementation of the Note interface.
     */
    private static class TestNote implements Note {
        private final double frequency;
        private final int durationMs;

        TestNote(double frequency, int durationMs) {
            this.frequency = frequency;
            this.durationMs = durationMs;
        }

        @Override
        public double getFrequency() {
            return frequency;
        }

        @Override
        public int getDuration(int tempo) {
            // On ignore le tempo ici pour simplifier (durée fixe)
            return durationMs;
        }
    }

    @BeforeEach
    void setUp() {
        // Crée une fausse note : 440 Hz (La4), durée 1s
        testNote = new TestNote(440.0, 1000);

        // Synthétiseur de base : onde sinusoïdale pure
        baseSynth = new NoteSynthesizer() {
            @Override
            public double[] synthesize(Note note, int tempo, double volume) {
                int sampleCount = (int) (SAMPLE_RATE * (note.getDuration(tempo) / 1000.0));
                double[] samples = new double[sampleCount];
                for (int t = 0; t < sampleCount; t++) {
                    double time = t / (double) SAMPLE_RATE;
                    samples[t] = volume * Math.sin(2 * Math.PI * note.getFrequency() * time);
                }
                return samples;
            }
        };
    }

    @Test
    void testSynthesize_ReturnsNonNullArray() {
        HarmonicNote harmonic = new HarmonicNote(baseSynth, 5);
        double[] samples = harmonic.synthesize(testNote, 120, 0.8);

        assertNotNull(samples, "The synthesize method should return a non-null array.");
        assertTrue(samples.length > 0, "The generated array should contain samples.");
    }

    @Test
    void testSynthesize_LengthMatchesBaseSynth() {
        HarmonicNote harmonic = new HarmonicNote(baseSynth, 5);
        double[] samples = harmonic.synthesize(testNote, 120, 0.8);

        int expectedLength = (int) (NoteSynthesizer.SAMPLE_RATE * (testNote.getDuration(120) / 1000.0));
        assertEquals(expectedLength, samples.length, "Sample array length should match expected duration.");
    }

    @Test
    void testSynthesize_AmplitudeReasonable() {
        HarmonicNote harmonic = new HarmonicNote(baseSynth, 10);
        double[] samples = harmonic.synthesize(testNote, 120, 1.0);

        // L'amplitude doit rester dans une plage réaliste [-2, 2]
        for (double s : samples) {
            assertTrue(s >= -2.0 && s <= 2.0,
                    "Samples should remain within a reasonable amplitude range.");
        }
    }

    @Test
    void testSynthesize_MoreHarmonicsChangesSignal() {
        HarmonicNote fewHarmonics = new HarmonicNote(baseSynth, 2);
        HarmonicNote manyHarmonics = new HarmonicNote(baseSynth, 15);

        double[] few = fewHarmonics.synthesize(testNote, 120, 0.8);
        double[] many = manyHarmonics.synthesize(testNote, 120, 0.8);

        double rmsFew = rms(few);
        double rmsMany = rms(many);

        assertTrue(rmsMany > rmsFew,
                "Adding more harmonics should increase the overall signal energy.");
    }

    @Test
    void testSynthesize_VolumeScaling() {
        HarmonicNote harmonic = new HarmonicNote(baseSynth, 5);

        double[] quiet = harmonic.synthesize(testNote, 120, 0.5);
        double[] loud = harmonic.synthesize(testNote, 120, 1.0);

        double rmsQuiet = rms(quiet);
        double rmsLoud = rms(loud);

        assertTrue(rmsLoud > rmsQuiet, "Higher volume should produce higher amplitude.");
    }

    /**
     * Utility function to calculate RMS (root mean square) of a waveform.
     */
    private double rms(double[] samples) {
        double sum = 0.0;
        for (double s : samples) {
            sum += s * s;
        }
        return Math.sqrt(sum / samples.length);
    }
}


