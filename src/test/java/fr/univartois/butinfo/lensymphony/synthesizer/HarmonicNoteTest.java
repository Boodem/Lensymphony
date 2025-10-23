package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.HarmonicNote;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;

/**
 * Unit tests for {@link HarmonicNote}.
 *
 * @author Romain
 */
class HarmonicNoteTest {

    private NoteSynthesizer baseSynth;
    private Note testNote;

    @BeforeEach
    void setUp() {
        baseSynth = (note, tempo, volume) -> {
            int length = 100;
            double[] samples = new double[length];
            for (int i = 0; i < length; i++) {
                samples[i] = volume;
            }
            return samples;
        };

        testNote = new Note() {
            @Override
            public double getFrequency() {
                return 440.0;
            }

            @Override
            public int getDuration(int tempo) {
                return 1000;
            }
        };
    }

    @Test
    void testSynthesizeProducesSamples() {
        HarmonicNote harmonic = new HarmonicNote(baseSynth, 3);
        double[] samples = harmonic.synthesize(testNote, 120, 1.0);

        assertNotNull(samples, "Samples array should not be null");
        assertEquals(100, samples.length, "Should produce same number of samples as base synth");
    }

    @Test
    void testValuesAreNotAllZero() {
        HarmonicNote harmonic = new HarmonicNote(baseSynth, 5);
        double[] samples = harmonic.synthesize(testNote, 120, 1.0);

        double sum = 0.0;
        for (double s : samples) {
            sum += Math.abs(s);
        }
        assertTrue(sum > 0.0, "Generated samples should contain non-zero values");
    }

    @Test
    void testIllegalNumHarmonics() {
        assertThrows(IllegalArgumentException.class,
                () -> new HarmonicNote(baseSynth, 0),
                "Should throw when numHarmonics < 1");
    }
}
