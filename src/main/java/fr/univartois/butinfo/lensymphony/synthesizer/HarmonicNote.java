package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * HarmonicNote - A decorator that adds harmonics to the sound produced by a base note synthesizer.
 * <p>
 * This class wraps an existing {@link NoteSynthesizer} and adds additional harmonics to its output,
 * resulting in a richer and more complex sound. The amplitude of each harmonic decreases
 * proportionally to the square root of its order.
 * </p>
 * <p>
 * Formula used for the harmonics addition:
 * <pre>
 * s(t) = base + sum_{i=2}^{n} (volume / sqrt(i)) * sin(2 * PI * i * f * t)
 * </pre>
 * where {@code i} is the harmonic index, {@code n} is the number of harmonics,
 * {@code f} is the frequency of the note, and {@code volume} is the note's volume.
 * </p>
 * <p>
 * Example usage:
 * <pre>
 * NoteSynthesizer pianoHarmonic = new HarmonicNote(new PianoSynth(), 20);
 * </pre>
 * </p>
 * 
 * @author Romain Delelis
 * @version 0.1.0
 */
public class HarmonicNote implements NoteSynthesizer {

    private final NoteSynthesizer baseSynth;
    private final int numHarmonics;

    /**
     * Constructs a HarmonicNote decorator.
     *
     * @param baseSynth    the base note synthesizer to decorate
     * @param numHarmonics the number of harmonics to add
     */
    public HarmonicNote(NoteSynthesizer baseSynth, int numHarmonics) {
        this.baseSynth = baseSynth;
        this.numHarmonics = numHarmonics;
    }

    /**
     * Synthesizes the audio samples for the given note, including the added harmonics.
     *
     * @param note   the note to synthesize
     * @param tempo  the tempo in beats per minute (BPM)
     * @param volume the volume of the note (0.0 to 1.0)
     * @return an array of audio samples representing the synthesized note with harmonics
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        // Base signal
        double[] baseSamples = baseSynth.synthesize(note, tempo, volume);

        int length = baseSamples.length;
        double[] samples = new double[length];

        // Copy base samples
        for (int t = 0; t < length; t++) {
            samples[t] = baseSamples[t];
        }

        double frequency = note.getFrequency(); // Note must provide frequency in Hz

        // Add harmonics
        for (int i = 2; i <= numHarmonics; i++) {
            for (int t = 0; t < length; t++) {
                double time = t / (double) SAMPLE_RATE;
                samples[t] += (volume / Math.sqrt(i)) * Math.sin(2 * Math.PI * i * frequency * time);
            }
        }

        return samples;
    }
}
