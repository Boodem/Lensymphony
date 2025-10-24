/**
 * 
 */
package fr.univartois.butinfo.lensymphony.synthesizer;

import java.util.Random;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * 
 */
public final class Cymbal implements NoteSynthesizer {

	
    
    // unique instance of the synthesizer
    private static final  NoteSynthesizer INSTANCE=new Cymbal(); 
    
    /**
     * Random number generator used to produce white noise components.
     */
    private final Random random = new Random();
    
    // private constructor to prevent external instantiation
    private Cymbal() {}
    
    
    

    // returns the unique instance
    public static NoteSynthesizer getInstance() {
        return INSTANCE;
    }
    
    
    

    /**
     * Synthesizes the sound of a cymbal for a given {@link Note}, tempo, and volume.
     * 
     * @param note The musical note to synthesize.
     * @param tempo The tempo in beats per minute (BPM), used to calculate note duration.
     * @param volume The output volume (a multiplier between 0.0 and 1.0).
     * 
     * @return An array of audio samples representing the synthesized sound.
     * 
     * @see fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer#synthesize(fr.univartois.butinfo.lensymphony.notes.Note, int, double)
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double a = 0.01; 
        double d = 0.06;  

        double durationSeconds = note.getDuration(tempo) / 1000.0;
        int sampleCount = (int) (SAMPLE_RATE * durationSeconds);

        double[] samples = new double[sampleCount];
        
        if (note.getFrequency() == 0) {
    		return samples;
    	}
        
        
        for (int i = 0; i < sampleCount; i++) {
            double t = i / (double) SAMPLE_RATE;

            double e;
            if (t < a) {
                e = t / a;
            } else {
                e = Math.exp((a - t) / d);
            }

            double bruit = random.nextInt(-1,1); 
            samples[i] = volume * e * bruit * Math.sin(4000 * Math.PI * t);
        }

        return samples;
    }



}
