package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.ImplementNote;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;

/**
 * Tests unitaires pour VolumeDecorator.
 */
public class VolumeDecoratorTest {

    private NoteSynthesizer mockSynth;
    private VolumeDecorator volumeDecorator;

    @BeforeEach
    void setUp() {
        // Création d'un "mock" simple de NoteSynthesizer
        mockSynth = new NoteSynthesizer() {
            @Override
            public double[] synthesize(Note note, int tempo, double volume) {
                // Retourne un tableau fixe pour tester le décorateur
                return new double[] {0.5, 1.0, -0.5, -1.0};
            }
        };

        // Décorateur avec un multiplicateur de volume
        volumeDecorator = new VolumeDecorator(mockSynth, 2.0);
    }

    @Test
    void testVolumeMultiplierApplied() {
        Note note = new ImplementNote(NotePitch.of(PitchClass.A, 4), NoteValue.QUARTER);
        double[] result = volumeDecorator.synthesize(note, 120, 1.0);

        // Vérifie que chaque échantillon a été multiplié par 2.0
        assertArrayEquals(new double[] {1.0, 2.0, -1.0, -2.0}, result);
    }

    @Test
    void testVolumeMultiplierZero() {
        volumeDecorator = new VolumeDecorator(mockSynth, 0.0);
        Note note = new ImplementNote(NotePitch.of(PitchClass.A, 4), NoteValue.QUARTER);
        double[] result = volumeDecorator.synthesize(note, 120, 1.0);

        // Multiplication par 0 doit donner un tableau nul
        assertArrayEquals(new double[] {0.0, 0.0, 0.0, 0.0}, result);
    }

    @Test
    void testNegativeVolumeMultiplier() {
        volumeDecorator = new VolumeDecorator(mockSynth, -1.0);
        Note note = new ImplementNote(NotePitch.of(PitchClass.A, 4), NoteValue.QUARTER);
        double[] result = volumeDecorator.synthesize(note, 120, 1.0);

        // Multiplication par un négatif inverse le signal
        assertArrayEquals(new double[] {-0.5, -1.0, 0.5, 1.0}, result);
    }
}
