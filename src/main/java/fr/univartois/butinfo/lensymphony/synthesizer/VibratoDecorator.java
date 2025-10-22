/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 lefeb
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * type VibratoDecorator
 *
 * @author Ninon Lefebvre
 *
 * @version 0.1.0
 */
public class VibratoDecorator extends AbstractSynthesizerDecorator {

    /**
     * The vibrato depth (p in the formula).
     */
    private final double p;

    /**
     * The vibrato speed in Hertz (v in the formula).
     */
    private final double v;

    /**
     * Creates a new VibratoDecorator.
     *
     * @param baseSynth The base NoteSynthesizer to decorate.
     * @param p The vibrato depth.
     * @param v The vibrato speed in Hertz.
     * @throws NullPointerException if baseSynth is null.
     */
    public VibratoDecorator(NoteSynthesizer baseSynth, double p, double v) {
        super(baseSynth);
        this.p = p;
        this.v = v;
    }

    
    /**
     * Synthesizes the note with the vibrato effect applied.
     *
     * @param note The note to synthesize.
     * @param tempo The tempo in BPM.
     * @param volume The volume level.
     * @return The audio samples with vibrato applied.
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        // Generate the base sound from the decorated synthesizer
        double[] samples = super.synthesize(note, tempo, volume);

        // Apply vibrato to each sample
        for (int i = 0; i < samples.length; i++) {
            double t = i / (double) NoteSynthesizer.SAMPLE_RATE;
            double delta = p * Math.sin(2 * Math.PI * v * t);
            samples[i] += delta;
        }

        return samples;
    }
    

}

