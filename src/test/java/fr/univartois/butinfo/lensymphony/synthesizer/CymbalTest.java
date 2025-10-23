package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.Note;

class CymbalTest {

    @Test
    void testSingletonInstance() {
        NoteSynthesizer instance1 = Cymbal.getInstance();
        NoteSynthesizer instance2 = Cymbal.getInstance();
        assertSame(instance1, instance2, "Cymbal should be a singleton");
    }

    @Test
    void testSynthesizeReturnsCorrectLength() {
        Note note = new Note() {
            @Override
            public double getFrequency() { return 440; } // La fréquence d'un La
            @Override
            public int getDuration(int tempo) { return 500; } // 500 ms
        };

        Cymbal cymbal = (Cymbal) Cymbal.getInstance();
        double[] samples = cymbal.synthesize(note, 120, 0.5);

        int expectedLength = (int) (Cymbal.SAMPLE_RATE * (note.getDuration(120) / 1000.0));
        assertEquals(expectedLength, samples.length, "The sample array should have the correct length");
    }

    @Test
    void testSynthesizeFrequencyZeroReturnsSilence() {
        Note note = new Note() {
            @Override
            public double getFrequency() { return 0; }
            @Override
            public int getDuration(int tempo) { return 500; }
        };

        Cymbal cymbal = (Cymbal) Cymbal.getInstance();
        double[] samples = cymbal.synthesize(note, 120, 1.0);

        for (double sample : samples) {
            assertEquals(0.0, sample, "Samples should be zero for a note with frequency 0");
        }
    }
}
