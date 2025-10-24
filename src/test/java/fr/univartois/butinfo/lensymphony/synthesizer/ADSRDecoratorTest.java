package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.ImplementNote;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;

/**
 * Unit tests for {@link ADSRDecorator}.
 * Verifies the correctness of each ADSR phase (Attack, Decay, Sustain, Release)
 * and ensures amplitude shaping behaves as expected.
 * Adjusted to handle note duration in milliseconds.
 * 
 * @author Romain
 * @version 1.2.0
 */
class ADSRDecoratorTest {

    private static final int SAMPLE_RATE = 44100;

    /**
     * A fake synthesizer that returns constant samples for easier testing.
     */
    static class FakeSynth implements NoteSynthesizer {
        private final double[] samples;
        FakeSynth(double[] samples) { this.samples = samples; }
        @Override
        public double[] synthesize(Note note, int tempo, double volume) {
            return samples.clone();
        }
    }

    /**
     * Fake note for testing purposes.
     */
    static class FakeNote implements Note {
        private final int duration; // in ms
        private final double frequency;
        FakeNote(int durationMs, double frequency) {
            this.duration = durationMs;
            this.frequency = frequency;
        }
        @Override public double getFrequency() { return frequency; }
        @Override public int getDuration(int tempo) { return duration; }
    }

    private static double avgAbs(double[] arr, int start, int end) {
        start = Math.max(0, start);
        end = Math.min(arr.length, end);
        double sum = 0;
        int count = 0;
        for (int i = start; i < end; i++) {
            sum += Math.abs(arr[i]);
            count++;
        }
        return count > 0 ? sum / count : 0; 
    }

    @Test
    @DisplayName("Attack phase should increase amplitude")
    void testAttackPhaseIncreasesVolume() {
        double[] samples = new double[SAMPLE_RATE];
        for (int i = 0; i < samples.length; i++) samples[i] = 1.0;

        ADSRDecorator adsr = new ADSRDecorator(new FakeSynth(samples), 0.2, 0.1, 0.7, 0.1);
        Note note = new FakeNote(1000, 440);

        double[] result = adsr.synthesize(note, 120, 1.0);
        int attackEnd = (int) (0.2 * SAMPLE_RATE);

        assertTrue(result[0] < result[attackEnd / 2], "Amplitude must increase during attack phase");
        assertTrue(result[attackEnd / 2] < result[attackEnd - 1], "Amplitude must continue rising");
    }

    @Test
    @DisplayName("Decay phase should lower amplitude to sustain level")
    void testDecayPhaseDecreasesToSustain() {
        double[] samples = new double[SAMPLE_RATE];
        for (int i = 0; i < samples.length; i++) samples[i] = 1.0;

        double sustainLevel = 0.5;
        ADSRDecorator adsr = new ADSRDecorator(new FakeSynth(samples), 0.1, 0.2, sustainLevel, 0.1);
        Note note = new FakeNote(1000, 440);

        double[] result = adsr.synthesize(note, 120, 1.0);
        int decayStart = (int) (0.1 * SAMPLE_RATE);
        int decayEnd = (int) (0.3 * SAMPLE_RATE);

        assertTrue(Math.abs(result[decayStart]) > Math.abs(result[decayEnd]),
                "Amplitude must decrease during decay phase");
    }

    @Test
    @DisplayName("Sustain phase should keep amplitude stable")
    void testSustainPhaseIsConstant() {
        double[] samples = new double[SAMPLE_RATE];
        for (int i = 0; i < samples.length; i++) samples[i] = 1.0;

        double sustainLevel = 0.6;
        ADSRDecorator adsr = new ADSRDecorator(new FakeSynth(samples), 0.1, 0.1, sustainLevel, 0.1);
        Note note = new FakeNote(1000, 440);

        double[] result = adsr.synthesize(note, 120, 1.0);

        int sustainStart = (int) (0.25 * SAMPLE_RATE);
        int sustainMid = (int) (0.5 * SAMPLE_RATE);
        int sustainEnd = (int) (0.85 * SAMPLE_RATE);

        assertEquals(result[sustainStart], result[sustainMid], 0.02, "Amplitude should remain stable during sustain");
        assertEquals(result[sustainMid], result[sustainEnd], 0.02, "Amplitude must remain constant through sustain");
    }

   

    @Test
    @DisplayName("Output must have same length as input")
    void testADSRReturnsSameLength() {
        double[] samples = new double[100];
        ADSRDecorator adsr = new ADSRDecorator(new FakeSynth(samples), 0.1, 0.1, 0.7, 0.1);

        Note note = new ImplementNote(NotePitch.of(PitchClass.C, 4), NoteValue.WHOLE);
        double[] result = adsr.synthesize(note, 120, 1.0);

        assertEquals(samples.length, result.length, "Output sample length must match input length");
    }

   
}
