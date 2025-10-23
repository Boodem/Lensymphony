/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 lefeb
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.ImplementNote;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.PureToneSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.VibratoDecorator;

/**
 * Le type VibratoDecoratorTest
 *
 * @author lefeb
 *
 * @version 0.1.0
 */
public class VibratoDecoratorTest {
    @Test
    void testVibratoDecoratorProducesDifferentSamples() {
        // Use ImplementNote with pitch A4 and quarter note duration
        Note baseNote = new ImplementNote(NotePitch.of(PitchClass.A, 4), NoteValue.QUARTER);

        // Base synthesizer producing constant samples
        NoteSynthesizer baseSynth = new NoteSynthesizer() {
            @Override
            public double[] synthesize(Note note, int tempo, double volume) {
                int totalSamples = NoteSynthesizer.SAMPLE_RATE; // 1 second
                double[] samples = new double[totalSamples];
                for (int i = 0; i < totalSamples; i++) {
                    samples[i] = 0.5; // constant value
                }
                return samples;
            }
        };

        double depth = 0.1;
        double speed = 5.0;

        VibratoDecorator vibrato = new VibratoDecorator(baseSynth, depth, speed);
        double[] samplesWithoutVibrato = baseSynth.synthesize(baseNote, 120, 0.5);
        double[] samplesWithVibrato = vibrato.synthesize(baseNote, 120, 0.5);

        // The lengths should be the same
        assertEquals(samplesWithoutVibrato.length, samplesWithVibrato.length);

        // At least one sample should be different due to vibrato
        boolean differentFound = false;
        for (int i = 0; i < samplesWithVibrato.length; i++) {
            if (samplesWithVibrato[i] != samplesWithoutVibrato[i]) {
                differentFound = true;
                break;
            }
        }
        assertTrue(differentFound, "Vibrato should modify at least one sample");
    }

    @Test
    void testNullBaseSynthThrows() {
        assertThrows(NullPointerException.class, () -> {
            new VibratoDecorator(null, 0.1, 5.0);
        });
    }

}

