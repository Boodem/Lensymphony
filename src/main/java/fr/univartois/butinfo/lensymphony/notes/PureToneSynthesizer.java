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
     * Computes the audio samples for a given note.
     *
     * @param note The note to synthesize.
     * @param tempo The tempo in beats per minute (BPM).
     * @param volume The volume level for the note (0.0 to 1.0).
     *
     * @return An array of audio sample representing the synthesized note.
     *
     * @see fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer#synthesize(fr.univartois.butinfo.lensymphony.notes.Note, int, double)
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double frequency = note.getFrequency(); //frequency (Hz)
        double durationSeconds = note.getDuration(tempo)/1000; //duration (seconds)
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

