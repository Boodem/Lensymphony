/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 lefeb
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;

/**
 * Le type PureToneSynthesizer
 *
 * @author lefeb
 *
 * @version 0.1.0
 */
public class PureToneSynthesizer implements NoteSynthesizer {

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer#synthesize(fr.univartois.butinfo.lensymphony.notes.Note, int, double)
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double frequency = note.getFrequency();
        double durationSeconds = note.getDuration(tempo) * 60.0 / tempo;
        int sampleCount = (int) (SAMPLE_RATE * durationSeconds);
        double[] samples = new double[sampleCount];
        
        int i = 0;
        while (i < sampleCount) {
            double t = i / (double) SAMPLE_RATE;
            samples[i] = volume * Math.sin(2 * Math.PI * frequency * t);
            i++;
        }

        
        return samples;


        
    }

}

