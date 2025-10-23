package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.synthesizer.ComplexHarmonicNote;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.function.BiFunction;
import java.util.function.IntUnaryOperator;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link ComplexHarmonicNote}.
 *
 * author Romain
 */
class ComplexHarmonicNoteTest { 

    private NoteSynthesizer baseSynth;
    private Note testNote;
    private IntUnaryOperator h;
    private BiFunction<Integer, Double, Double> a;

    @BeforeEach
    void setUp() {
        baseSynth = (note, tempo, volume) -> {
            int length = 200;
            double[] samples = new double[length];
            for (int i = 0; i < length; i++) {
                samples[i] = 0.0;
            }
            return samples;
        };

        testNote = new Note() {
            @Override
            public double getFrequency() {
                return 440.0;
            }

            @Override
            public int getDuration(int tempo) {
                return 1000;
            }
        };

        h = (i) -> i;
        a = (i, t) -> 1.0 / Math.sqrt(i);
    }

    @Test
    void testSynthesizeGeneratesExpectedLength() {
        ComplexHarmonicNote complex = new ComplexHarmonicNote(baseSynth, 5, h, a);
        double[] result = complex.synthesize(testNote, 120, 1.0);

        assertNotNull(result, "Result should not be null");
        assertEquals(200, result.length, "Result should have same length as base synth");
    }

    @Test
    void testValuesAreVaried() {
        ComplexHarmonicNote complex = new ComplexHarmonicNote(baseSynth, 4, h, a);
        double[] result = complex.synthesize(testNote, 100, 1.0);

        boolean allZero = true;
        for (double v : result) {
            if (Math.abs(v) > 1e-10) {
                allZero = false;
                break;
            }
        }

        assertFalse(allZero, "Resulting samples should contain non-zero values");
    }

    @Test
    void testInvalidNumHarmonics() {
        assertThrows(IllegalArgumentException.class,
                () -> new ComplexHarmonicNote(baseSynth, 0, h, a),
                "Should throw when numHarmonics < 1");
    }

    @Test
    void testNullFunctionsThrow() {
        assertThrows(NullPointerException.class,
                () -> new ComplexHarmonicNote(baseSynth, 3, null, a));

        assertThrows(NullPointerException.class,
                () -> new ComplexHarmonicNote(baseSynth, 3, h, null));
    }
}
