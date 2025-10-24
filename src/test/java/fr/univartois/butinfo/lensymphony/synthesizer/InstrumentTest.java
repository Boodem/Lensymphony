package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Instrument enum.
 *
 * @author Romain
 * @version 0.1.0
 */
class InstrumentTest {

    /**
     * Dummy implementation of Note to test synthesizers.
     */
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

    /**
     * Tests that all instruments have a non-null synthesizer.
     */
    @Test
    void testAllInstrumentsHaveSynthesizer() {
        for (Instrument instrument : Instrument.values()) {
            assertNotNull(instrument.getSynthesizer(),
                    () -> "Synthesizer should not be null for " + instrument.name());
        }
    }

    /**
     * Tests that singleton synthesizers return the same instance.
     */
    @Test
    void testSingletonInstruments() {
        assertSame(Cymbal.getInstance(), Cymbal.getInstance());
        assertSame(SnareDrumSynthesizer.getInstance(), SnareDrumSynthesizer.getInstance());
        assertSame(XylophoneSynthesizer.getInstance(), XylophoneSynthesizer.getInstance());
        assertSame(BassDrum.getInstance(), BassDrum.getInstance());
        assertSame(Triangle.getInstance(), Triangle.getInstance());
        assertSame(TimpaniSynthesizer.getInstance(), TimpaniSynthesizer.getInstance());
    }

    /**
     * Tests that each instrument can synthesize valid audio samples.
     */
    @Test
    void testSynthesizeGeneratesSamples() {
        Note note = new DummyNote(440.0, 500); // A4, 500 ms
        int tempo = 120;
        double volume = 0.8;

        for (Instrument instrument : Instrument.values()) {
            NoteSynthesizer synth = instrument.getSynthesizer();
            double[] samples = synth.synthesize(note, tempo, volume);

            assertNotNull(samples, () -> "Samples should not be null for " + instrument.name());
            assertTrue(samples.length > 0, () -> "Samples should not be empty for " + instrument.name());

            // Check that at least one value is non-zero
            boolean nonZero = false;
            for (double s : samples) {
                if (Math.abs(s) > 1e-9) {
                    nonZero = true;
                    break;
                }
            }
            assertTrue(nonZero, () -> "Samples should contain non-zero values for " + instrument.name());
        }
    }

    /**
     * Tests that the enum contains expected instrument names.
     */
    @Test
    void testEnumContainsExpectedValues() {
        assertNotNull(Instrument.valueOf("PURE_TONE"));
        assertNotNull(Instrument.valueOf("SNARE_DRUM"));
        assertNotNull(Instrument.valueOf("XYLOPHONE"));
        assertNotNull(Instrument.valueOf("PIANO"));
        assertNotNull(Instrument.valueOf("GUITAR"));
        assertNotNull(Instrument.valueOf("VIOLIN"));
    }
}
