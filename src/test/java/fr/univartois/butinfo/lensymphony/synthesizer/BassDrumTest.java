/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 lefeb
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Tests for the {@link BassDrum} synthesizer.
 *
 * @author Romain
 * @version 0.2.0
 */
class BassDrumTest {

    @Test
    @DisplayName("BassDrum should be a singleton")
    void testSingletonInstance() {
        NoteSynthesizer instance1 = BassDrum.getInstance();
        NoteSynthesizer instance2 = BassDrum.getInstance();
        assertSame(instance1, instance2, "BassDrum should be a singleton");
    }

    @Test
    @DisplayName("Synthesized sample array should have correct length")
    void testSynthesizeReturnsCorrectLength() {
        Note note = new Note() {
            @Override
            public double getFrequency() {
                return 440;
            }

            @Override
            public int getDuration(int tempo) {
                return 500; // 500 ms
            }
        };

        BassDrum bassDrum = (BassDrum) BassDrum.getInstance();
        double[] samples = bassDrum.synthesize(note, 120, 0.8);

        int expectedLength = (int) (BassDrum.SAMPLE_RATE * (note.getDuration(120) / 1000.0));
        assertEquals(expectedLength, samples.length, "The sample array should have the correct length");
    }

    @Test
    @DisplayName("Synthesize should return silence when frequency is 0")
    void testSynthesizeFrequencyZeroReturnsSilence() {
        Note note = new Note() {
            @Override
            public double getFrequency() {
                return 0;
            }

            @Override
            public int getDuration(int tempo) {
                return 500;
            }
        };

        BassDrum bassDrum = (BassDrum) BassDrum.getInstance();
        double[] samples = bassDrum.synthesize(note, 120, 1.0);

        for (double sample : samples) {
            assertEquals(0.0, sample, "Samples should be zero for a note with frequency 0");
        }
    }

    @Test
    @DisplayName("Waveform should decay exponentially over time")
    void testSynthesizeExponentialDecay() {
        Note note = new Note() {
            @Override
            public double getFrequency() {
                return 100;
            }

            @Override
            public int getDuration(int tempo) {
                return 1000; // 1 seconde
            }
        };

        NoteSynthesizer bassDrum = BassDrum.getInstance();
        double[] samples = bassDrum.synthesize(note, 120, 1.0);

        assertNotNull(samples, "Samples should not be null");
        assertTrue(samples.length > 0, "Samples array should not be empty");

        // --- measure average amplitude at different times ---
        int segment = samples.length / 10;

        double avgStart = averageAbs(samples, 0, segment);
        double avgMid = averageAbs(samples, samples.length / 2, samples.length / 2 + segment);
        double avgEnd = averageAbs(samples, samples.length - segment, samples.length);

        assertTrue(avgMid < avgStart, "Amplitude should decay: mid segment smaller than start");
        assertTrue(avgEnd < avgStart, "Amplitude should decay: end segment smaller than start");
    }

    /**
     * Computes the average absolute amplitude between indices.
     */
    private static double averageAbs(double[] samples, int start, int end) {
        start = Math.max(0, start);
        end = Math.min(samples.length, end);
        double sum = 0.0;
        for (int i = start; i < end; i++) {
            sum += Math.abs(samples[i]);
        }
        return sum / (end - start);
    }
}
