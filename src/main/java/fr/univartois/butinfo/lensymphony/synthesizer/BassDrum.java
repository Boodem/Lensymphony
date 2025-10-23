/**
 * 
 */
package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * 
 */
public final class BassDrum implements NoteSynthesizer {

	

	// unique instance of the synthesizer
	private static final NoteSynthesizer INSTANCE = new BassDrum();
	
	// private constructor to prevent external instantiation
	private BassDrum() {
	}

	// returns the unique instance
	public static NoteSynthesizer getInstance() {
		return INSTANCE;
	}

	

	/*
	 * Synthesizes the sound of a bass drum for a given
	 *
	 *
	 * @param note The musical note to synthesize.
     * @param tempo The tempo in beats per minute (BPM), used to calculate note duration.
     * @param volume The output volume (a multiplier between 0.0 and 1.0).
     * 
     * @return An array of audio samples representing the synthesized bass drum sound.
	 * @see
	 * fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer#synthesize(fr.
	 * univartois.butinfo.lensymphony.notes.Note, int, double)
	 */
	 @Override
	 public double[] synthesize(Note note, int tempo, double volume) {	
		volume = 2;
		double durationSeconds = note.getDuration(tempo) / 1000.0;
		int sampleCount = (int) (SAMPLE_RATE * durationSeconds);
			
		double fStart = 60.0; // Hz
	    double fEnd = 40.0;   // Hz

		double[] samples = new double[sampleCount];
		
		if (note.getFrequency() == 0) {
    		return samples;
    	}

		for (int i = 0; i < sampleCount; i++) {
			double t = i / (double) SAMPLE_RATE;
				
			double frequency = fStart + (t*(fEnd - fStart)/durationSeconds);


			samples[i] = volume * Math.exp((-5)*t) * Math.sin(2*Math.PI*frequency*t);
		}

		return samples;
	 }

}
