package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

import java.util.function.BiFunction;
import java.util.function.IntUnaryOperator;

/**
 * ComplexHarmonicNote - A decorator that generates a waveform with customizable harmonics and amplitudes.
 * <p>
 * Implements the formula:
 * s(t) = (V / n) * Σ a(i, t) * sin(2π * h(i) * f * t)
 * </p>
 *
 * @author Romain
 * @version 0.2.0
 */
public class ComplexHarmonicNote extends AbstractSynthesizerDecorator {

    private final int numHarmonics;
    private final IntUnaryOperator harmonicFunction;
    private final BiFunction<Integer, Double, Double> amplitudeFunction;

    public ComplexHarmonicNote(NoteSynthesizer baseSynth,
                               int numHarmonics,
                               IntUnaryOperator harmonicFunction,
                               BiFunction<Integer, Double, Double> amplitudeFunction) {
        super(baseSynth);
        if (numHarmonics < 1) {
            throw new IllegalArgumentException("Number of harmonics must be at least 1.");
        }
        if (harmonicFunction == null || amplitudeFunction == null) {
            throw new NullPointerException("Harmonic and amplitude functions cannot be null.");
        }

        this.numHarmonics = numHarmonics;
        this.harmonicFunction = harmonicFunction;
        this.amplitudeFunction = amplitudeFunction;
    }

    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double[] baseSamples = baseSynth.synthesize(note, tempo, volume);
        int length = baseSamples.length;
        double[] samples = new double[length];

        double frequency = note.getFrequency();

        for (int t = 0; t < length; t++) {
            double time = t / (double) SAMPLE_RATE;
            double harmonicSum = 0.0;

            for (int i = 1; i <= numHarmonics; i++) {
                int h = harmonicFunction.applyAsInt(i);
                double a = amplitudeFunction.apply(i, time);
                harmonicSum += a * Math.sin(2 * Math.PI * h * frequency * time);
            }

            samples[t] = (volume / numHarmonics) * harmonicSum;
        }

        return samples;
    }
}
