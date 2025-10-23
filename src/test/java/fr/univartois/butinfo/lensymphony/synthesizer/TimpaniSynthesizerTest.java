package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for TimpaniSynthesizer.
 * @author Ailyas
 * @version 0.1.0
 */
class TimpaniSynthesizerTest {

    /**
     * Dummy note providing frequency and duration for testing.
     */
    static class DummyNote implements Note {
        @Override
        public double getFrequency() {
            return 440.0;
        }
        @Override
        public int getDuration(int tempo) {
            return 1000;
        }
    }

    /**
     * Tests that synthesized samples are the correct length.
     */
    @Test
    void testSynthesizeReturnsCorrectLength() {
        TimpaniSynthesizer timpani = (TimpaniSynthesizer) TimpaniSynthesizer.getInstance();
        Note note = new DummyNote();

        double[] samples = timpani.synthesize(note, 120, 0.8);

        int expected = (int) (NoteSynthesizer.SAMPLE_RATE * (note.getDuration(120) / 1000.0));
        assertNotNull(samples);
        assertEquals(expected, samples.length);
    }

    /**
     * Tests that synthesized samples contain non-zero sound data.
     */
    @Test
    void testSamplesContainSound() {
        TimpaniSynthesizer timpani = (TimpaniSynthesizer) TimpaniSynthesizer.getInstance();
        Note note = new DummyNote();

        double[] samples = timpani.synthesize(note, 120, 1.0);

        assertTrue(java.util.Arrays.stream(samples).anyMatch(s -> s != 0.0));
    }
}
