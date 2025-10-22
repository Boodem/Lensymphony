/**
 * 
 */
package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
/**

	The {@code ADSRDecorator} class applies an ADSR (Attack, Decay, Sustain, Release) envelope
	
	to the sound produced by a {@link NoteSynthesizer}. This decorator modifies the amplitude 
	of the generated waveform over time to simulate the natural dynamics of an instrument.
	their volume envelope according to the ADSR model.
	
	@author Mathys
	
	@version 1.0
*/
public class ADSRDecorator extends AbstractSynthesizerDecorator {
	
	/**
		The duration (in seconds) of the attack phase, during which the amplitude rises to its maximum.
	*/
	private double attack;
	
	/**
		The duration (in seconds) of the decay phase, during which the amplitude falls from maximum to the sustain level.
	*/
	private double decay;
	
	/**
		The sustain level (a value between 0 and 1) maintained after the decay phase until the release starts.
	*/
	private double sustain;
	
	/**
		The duration (in seconds) of the release phase, during which the amplitude fades to zero.
	*/
	private double release;
	
	
	/**

		Creates a new {@code ADSRDecorator} with the specified envelope parameters.
		@param baseSynth The base {@link NoteSynthesizer} to which this decorator will be applied.
		@param attackTime The duration of the attack phase, in seconds.
		@param decayTime The duration of the decay phase, in seconds.
		@param sustainLevel The sustain amplitude level (between 0 and 1).
		@param releaseTime The duration of the release phase, in seconds.
	*/
	public ADSRDecorator(NoteSynthesizer baseSynth, double attackTime, double decayTime, double sustainLevel,
			double releaseTime) {
		super(baseSynth);
		this.attack = attackTime;
		this.decay = decayTime;
		this.sustain = sustainLevel;
		this.release = releaseTime;
	}


	/**

		Synthesizes a sound for the given note using the base synthesizer,
		and applies the ADSR envelope to shape the amplitude of the waveform.
		@param note The {@link Note} to synthesize.
		@param tempo The tempo in beats per minute, used to determine the note duration.
		@param volume The initial volume of the note (before applying the envelope).
		@return A double array containing the synthesized audio samples with the ADSR envelope applied.
	*/
	
	
	@Override
	public double[] synthesize(Note note, int tempo, double volume) {
		double[] sound = super.synthesize(note, tempo, volume);
		double duration = note.getDuration(tempo);
		for (int i = 0 ; i<sound.length;i++) {
			double time = i / (double) SAMPLE_RATE;
			double value;
			
			if (time < attack) {
				value = time / attack;
			} else if (time < attack + decay) {
				value = 1 - ((time - attack)/decay) * (1 - sustain); 
			} else if (time < duration - release) {
				value = sustain;
			} else if (time < duration) {
				value = sustain * (1 - (time - (duration - release)) / release);
			}
			else {
				value = 0;
			}
			sound[i] *= value;
		}
		return sound;
	}

}
