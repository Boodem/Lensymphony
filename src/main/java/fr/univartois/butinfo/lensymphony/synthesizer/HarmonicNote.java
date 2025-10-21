package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * HarmonicNote - A decorator that generates a waveform composed of the base frequency and its harmonics.
 * <p>
 * Implements the mathematical model:
 * <pre>
 * s(t) = (V / n) * sum_{i=1}^{n} (sin(2π * i * f * t) / sqrt(i))
 * </pre>
 * </p>
 *
 * @author Romain
 * @version 0.2.0
 */
public class HarmonicNote implements NoteSynthesizer {

    private final NoteSynthesizer baseSynth;
    private final int numHarmonics;

    public HarmonicNote(NoteSynthesizer baseSynth, int numHarmonics) {
        this.baseSynth = baseSynth;
        this.numHarmonics = numHarmonics;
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
                harmonicSum += Math.sin(2 * Math.PI * i * frequency * time) / Math.sqrt(i);
            }

            // Apply volume and normalization by n
            samples[t] = (volume / numHarmonics) * harmonicSum;
        }

        return samples;
    }
}
