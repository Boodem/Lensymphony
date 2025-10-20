/**
 * This file is part of the Lensymphony project.
 *
 * (c) 2025 lefeb
 * All rights reserved.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 *type PureToneSynthesizer
 *
 * @author lefeb
 *
 * @version 0.1.0
 */
public class PureToneSynthesizer implements NoteSynthesizer {
    
    // unique instance of the synthesizer
    private static PureToneSynthesizer instance;

    // private constructor to prevent external instantiation
    private PureToneSynthesizer() {}

    // returns the unique instance
    public static PureToneSynthesizer getInstance() {
        if (instance == null) {
            instance = new PureToneSynthesizer();
        }
        return instance;
    }

    /*
     * Computes the audio samples for a given note.
     *
     * @see fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer#synthesize(fr.univartois.butinfo.lensymphony.notes.Note, int, double)
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double frequency = note.getFrequency(); //frequency (Hz)
        double durationSeconds = note.getDuration(tempo)/1000.; //duration (seconds)
        int sampleCount = (int) (SAMPLE_RATE * durationSeconds); // Number of samples to generate
        
        double[] samples = new double[sampleCount];
        
        int i = 0;
        while (i < sampleCount) {
            // Time in seconds
            double t = i / (double) SAMPLE_RATE;
            samples[i] = volume * Math.sin(2 * Math.PI * frequency * t);
            i++;
        }

        
        return samples;


        
    }

}

