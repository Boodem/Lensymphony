/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 lefeb
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.ImplementNote;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NoteFactory;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;


/**
 *type TriangleTest
 *
 * @author Ninon Lefebvre
 *
 * @version 0.1.0
 */
public class TriangleTest {
    
    private static final int TEMPO = 120;

    private final NoteSynthesizer triangle = Triangle.getInstance();

   

    @Test
    void testSynthesizedArrayHasExpectedLength() {
        Note baseNote = new ImplementNote(NotePitch.of(PitchClass.A, 4), NoteValue.QUARTER);
        double[] result = triangle.synthesize(baseNote, TEMPO, 1.0);

        int expectedLength = (int) (NoteSynthesizer.SAMPLE_RATE * baseNote.getDuration(TEMPO) / 1000.0);
        assertEquals(expectedLength, result.length, 
            "The synthesized waveform should have the correct number of samples");
    }

    @Test
    void testSamplesRemainInRange() {
        Note baseNote = new ImplementNote(NotePitch.of(PitchClass.C, 5), NoteValue.QUARTER);
        double[] samples = triangle.synthesize(baseNote, TEMPO, 1.0);

        for (double s : samples) {
            assertTrue(s >= -1.0 && s <= 1.0, "Each sample should remain in the range [-1, 1]");
        }
    }

    @Test
    void testVolumeAffectsAmplitude() {
        Note baseNote = new ImplementNote(NotePitch.of(PitchClass.E, 4), NoteValue.QUARTER);

        double[] fullVolume = triangle.synthesize(baseNote, TEMPO, 1.0);
        double[] halfVolume = triangle.synthesize(baseNote, TEMPO, 0.5);

        double avgFull = averageAmplitude(fullVolume);
        double avgHalf = averageAmplitude(halfVolume);

        // Average amplitude should decrease when volume is reduced
        assertTrue(avgHalf < avgFull,
            "Average amplitude should decrease when volume is reduced");
        
        // A stricter assertion for proportion (with tolerance) could also be added:
        // assertTrue(Math.abs(avgFull / 2.0 - avgHalf) < 0.01, "Half volume should be about half amplitude.");
    }

    // --- Helper method to compute average amplitude ---
    /**
     * Computes the average absolute amplitude of an array of samples.
     * * @param samples The array of samples.
     * @return The average absolute amplitude.
     */
    private double averageAmplitude(double[] samples) {
        if (samples.length == 0) return 0;
        double sum = 0;
        for (double s : samples) sum += Math.abs(s);
        return sum / samples.length;
    }
    


}

