/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 lefeb
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * type Triangle
 *
 * @author Ninon Lefebvre
 *
 * @version 0.1.0
 */
public final class Triangle implements NoteSynthesizer {
    
    
    
    /**
     * The unique instance of the {@link Triangle} synthesizer.
     */
    private static final  NoteSynthesizer INSTANCE=new Triangle();
    
    /**
     * Private constructor to prevent external instantiation.
     */
    private Triangle() {}
    

    /**
     * Returns the unique instance of the {@link Triangle} synthesizer.
     *
     * @return The single instance of {@link Triangle}.
     */
    public static NoteSynthesizer getInstance() {
        return INSTANCE;
    }

    /*
     * (non-Javadoc)
     *
     * @see fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer#synthesize(fr.univartois.butinfo.lensymphony.notes.Note, int, double)
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        int duration = note.getDuration(tempo);
        int sampleCount = (int) (SAMPLE_RATE * duration / 1000.0);
        double[] samples = new double[sampleCount];
        
        // If it’s a rest, return an empty array
        if (note.getFrequency() == 0) {
            return samples;
        }

        int n = 8; // Number of partial frequencies 

        for (int i = 0; i < sampleCount; i++) {
            double t = (double) i / SAMPLE_RATE;
            double sampleValue = 0.0;

            // Compute sum of inharmonic frequencies
            for (int k = 1; k <= n; k++) {
                double amplitude = Math.exp(-5 * (0.5 + 0.3 * k));
                double freq = 2000 + 800 * k;
                sampleValue += amplitude * Math.sin(4 * Math.PI * freq * t);
            }

            
            samples[i] = volume*sampleValue*Math.exp(-3*t);
        }
        

        return samples;
    }
    

}

