package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.ImplementNote;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.synthesizer.PureToneSynthesizer;

/**
 * Unit tests for the PureToneSynthesizer singleton.
 */
public class PureToneSynthesizerTest {

    @Test
    void testSynthesizeLength() {
        PureToneSynthesizer synth = PureToneSynthesizer.getInstance();

        // Whole note, 4 beats
        Note note = new ImplementNote(NotePitch.of(PitchClass.A, 4), NoteValue.WHOLE);

        double[] samples = synth.synthesize(note, 120, 1.0);

        int expectedSamples = (int) (PureToneSynthesizer.SAMPLE_RATE * (note.getDuration(120) / 1000.0));
        assertEquals(expectedSamples, samples.length, "Sample count is incorrect");
    }

    @Test
    void testSynthesizeVolume() {
        PureToneSynthesizer synth = PureToneSynthesizer.getInstance();

        Note note = new ImplementNote(NotePitch.of(PitchClass.C, 4), NoteValue.HALF);
        double volume = 0.5;
        double[] samples = synth.synthesize(note, 120, volume);

        for (double sample : samples) {
            assertTrue(Math.abs(sample) <= volume, "Sample exceeds given volume");
        }
    }

    @Test
    void testSynthesizeZeroVolume() {
        PureToneSynthesizer synth = PureToneSynthesizer.getInstance();

        Note note = new ImplementNote(NotePitch.of(PitchClass.E, 4), NoteValue.QUARTER);
        double[] samples = synth.synthesize(note, 120, 0.0);

        for (double sample : samples) {
            assertEquals(0.0, sample, 1e-9, "All samples must be zero for zero volume");
        }
    }

    @Test
    void testFirstSampleIsZero() {
        PureToneSynthesizer synth = PureToneSynthesizer.getInstance();

        Note note = new ImplementNote(NotePitch.of(PitchClass.A, 4), NoteValue.WHOLE);
        double[] samples = synth.synthesize(note, 120, 1.0);

        assertEquals(0.0, samples[0], 1e-9, "First sample should be zero");
    }

}
