package fr.univartois.butinfo.lensymphony.notes;

import fr.univartois.butinfo.lensymphony.synthesizer.MusicSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.SimultaneousVoice;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for the SimultaneousVoice composite synthesizer.
 */
class SimultaneousVoiceTest {

    // Dummy MusicSynthesizer for testing: returns a fixed array of samples.
    static class DummySynth implements MusicSynthesizer {
        private final double[] samples;
        DummySynth(double... samples) { this.samples = samples; }
        @Override public void synthesize() { /* no-op */ }
        @Override public double[] getSamples() { return samples; }
    }

    @Test
    void testLongAndShortVoice() {
        SimultaneousVoice composite = new SimultaneousVoice();
        composite.addVoice(new DummySynth(10.0, 20.0, 30.0, 40.0, 50.0));
        composite.addVoice(new DummySynth(1.0));

        composite.synthesize();
        double[] result = composite.getSamples();

        // [ (10+1)/2, (20+0)/2, (30+0)/2, (40+0)/2, (50+0)/2 ] = [5.5, 10.0, 15.0, 20.0, 25.0]
        assertEquals(5, result.length);
        assertEquals(5.5, result[0]);
        assertEquals(10.0, result[1]);
        assertEquals(15.0, result[2]);
        assertEquals(20.0, result[3]);
        assertEquals(25.0, result[4]);
    }



}
