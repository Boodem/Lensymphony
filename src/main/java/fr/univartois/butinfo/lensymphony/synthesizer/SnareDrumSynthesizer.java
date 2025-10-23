package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

import java.util.Random;

/**
 * {@code SnareDrumSynthesizer} - Synthesizes the sound of a snare drum (with snare).
 * <p>
 * The snare drum sound is generated using random white noise modulated by an exponential
 * envelope over time, following the formula:
 * <pre>
 * s(t) = V · e(t) · random(-b, b)
 * </pre>
 * Where:
 * <ul>
 *   <li>V is the volume</li>
 *   <li>e(t) is the amplitude envelope:
 *       <ul>
 *         <li>If t &lt; a, then e(t) = t / a</li>
 *         <li>If t ≥ a, then e(t) = exp(15 × (a − t))</li>
 *       </ul>
 *   </li>
 *   <li>random(-b, b) is the random noise between -b and +b</li>
 * </ul>
 *
 * This class follows the Singleton design pattern.
 *
 * @author Romain
 * @version 0.3.0
 */
public class SnareDrumSynthesizer implements NoteSynthesizer {
	/**
     * Attack duration (in seconds). 
     */
    private static final double ATTACK_TIME = 0.02;

    /**
     * Maximum noise amplitude range.
     */
    private static final double NOISE_RANGE = 1.0;
    /**
     * The unique instance of this synthesizer (Singleton pattern).
     */
    private static SnareDrumSynthesizer instance;

    /**
     * Random generator used to create the white noise.
     */
    private final Random random = new Random();

    

    /**
     * Private constructor (Singleton pattern).
     */
    private SnareDrumSynthesizer() {
        // Prevent external instantiation
    }

    /**
     * Returns the unique instance of the {@code SnareDrumSynthesizer}.
     *
     * @return The single instance of this synthesizer.
     */
    public static SnareDrumSynthesizer getInstance() {
        if (instance == null) {
            instance = new SnareDrumSynthesizer();
        } 
        return instance;
    }

    /**
     * Synthesizes the sound of a snare drum according to the formula.
     *
     * @param note   The note to synthesize (ignored for percussive sounds).
     * @param tempo  The tempo in BPM.
     * @param volume The volume factor.
     * @return The generated sound samples.
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
    	if (note.getFrequency()==0) { 
    		return new double[0];
    	}
        int durationMs = note.getDuration(tempo);
        int length = (int) ((durationMs / 1000.0) * SAMPLE_RATE);
        double[] samples = new double[length];
        if (note.getFrequency()==0) {
    		return samples;
    	}
        for (int i = 0; i < length; i++) {
            double time = i / (double) SAMPLE_RATE;

            // Envelope function e(t)
            double envelope;

            if (time < ATTACK_TIME) {
                envelope = time / ATTACK_TIME;  // phase d'attaque
            } else {
                envelope = Math.exp(15 * (ATTACK_TIME - time));  // phase de décroissance
            }


            // White noise between -NOISE_RANGE and +NOISE_RANGE
            samples[i] = volume * envelope * random.nextDouble(-NOISE_RANGE, NOISE_RANGE);
        }

        return samples;
    }
}
