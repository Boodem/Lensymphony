/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 lefeb
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;
import fr.univartois.butinfo.lensymphony.synthesizer.PureToneSynthesizer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;



/**
 * Le type PureToneSynthesizerTest
 *
 * @author lefeb
 *
 * @version 0.1.0
 */
public class PureToneSynthesizerTest {
    
    @Test
    void testSynthesizeLength() {
        PureToneSynthesizer synth = new PureToneSynthesizer();

        // Note suffisamment longue pour générer des échantillons
        Note note = new ImplementNote(NotePitch.of(PitchClass.A, 4), NoteValue.WHOLE); // Whole note

        double[] samples = synth.synthesize(note, 120, 1.0);

        int expectedSamples = (int) (PureToneSynthesizer.SAMPLE_RATE * (note.getDuration(120) / 1000.0));
        assertEquals(expectedSamples, samples.length, "Le nombre d'échantillons est incorrect");
    }

    @Test
    void testSynthesizeVolume() {
        PureToneSynthesizer synth = new PureToneSynthesizer();

        Note note = new ImplementNote(NotePitch.of(PitchClass.C, 4), NoteValue.HALF); // Half note
        double volume = 0.5;
        double[] samples = synth.synthesize(note, 120, volume);

        for (double sample : samples) {
            assertTrue(Math.abs(sample) <= volume, "Amplitude dépasse le volume demandé");
        }
    }

    @Test
    void testSynthesizeZeroVolume() {
        PureToneSynthesizer synth = new PureToneSynthesizer();

        Note note = new ImplementNote(NotePitch.of(PitchClass.E, 4), NoteValue.QUARTER); // Quarter note
        double[] samples = synth.synthesize(note, 120, 0.0);

        for (double sample : samples) {
            assertEquals(0.0, sample, 1e-9, "Tous les échantillons doivent être nuls pour volume=0");
        }
    }

    @Test
    void testFirstSampleIsZero() {
        PureToneSynthesizer synth = new PureToneSynthesizer();

        Note note = new ImplementNote(NotePitch.of(PitchClass.A, 4), NoteValue.WHOLE);
        double[] samples = synth.synthesize(note, 120, 1.0);

        assertEquals(0.0, samples[0], 1e-9, "Le premier échantillon doit être zéro");
    }

}

