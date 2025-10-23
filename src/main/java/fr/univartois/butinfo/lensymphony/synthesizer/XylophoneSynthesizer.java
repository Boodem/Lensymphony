package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import java.util.Random;

/**
 * {@code XylophoneSynthesizer} - Synthesizes the sound of a xylophone using exponential harmonic decay.
 * <p>
 * Formula:
 * s(t) = V · (exp(-3t) / n) · Σ [ sin(2π · 2^i · f · t) · exp(-2i + 1) ]
 * </p>
 *
 * Singleton pattern used for unique instance.
 *
 * @author Romain
 * @version 0.3.0
 */
public class XylophoneSynthesizer implements NoteSynthesizer {

    private static XylophoneSynthesizer instance;
    private final Random random = new Random();
    private static final int NUM_HARMONICS = 6;

    private XylophoneSynthesizer() {}

    public static XylophoneSynthesizer getInstance() {
        if (instance == null) {
            instance = new XylophoneSynthesizer();
        }
        return instance;
    }

    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
    	if (note.getFrequency()==0) {
    		return new double[0];
    	}
        int durationMs = note.getDuration(tempo);
        int length = (int) ((durationMs / 1000.0) * SAMPLE_RATE);
        double[] samples = new double[length];

        double frequency = note.getFrequency();

        for (int i = 0; i < length; i++) {
            double t = i / (double) SAMPLE_RATE; 
            double envelope = Math.exp(-3 * t);
            double sum = 0.0;

            double harmonicFreq = frequency; // start frequency
            double pow2 = 1.0; // we’ll double it each iteration instead of using Math.pow

            for (int h = 0; h < NUM_HARMONICS; h++) {
                // incremental doubling
                if (h > 0) pow2 *= 2;
                harmonicFreq = frequency * pow2;

                double harmonicDecay = Math.exp(-2 * h + 1);
                sum += Math.sin(2 * Math.PI * harmonicFreq * t + random.nextDouble(-0.05, 0.05)) * harmonicDecay;
            }

            samples[i] = volume * envelope * (sum / NUM_HARMONICS);
        }

        return samples;
    }
}
