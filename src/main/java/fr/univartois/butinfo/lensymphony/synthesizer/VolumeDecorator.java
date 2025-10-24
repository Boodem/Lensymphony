/**
 * 
 */
package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * VolumeDecorator is a decorator for {@link NoteSynthesizer} that allows
 * adjusting the output volume of a synthesizer by a multiplier.
 * 
 * It multiplies each audio sample of the synthesized note by a specified
 * volume factor. 
 * 
 * @author Mathys Gaspard
 * @version 0.1.0
 */
public class VolumeDecorator extends AbstractSynthesizerDecorator{
	
	 /**
     * Multiplier applied to the synthesized samples to adjust the volume.
     */
	private double volumeMultiplier;

	
	/**
     * Constructs a VolumeDecorator that wraps a {@link NoteSynthesizer}
     * and applies a volume multiplier to its output.
     * 
     * @param decoratedSynthesizer The synthesizer to decorate.
     * @param volumeMultiplier The multiplier to apply to the audio samples.
     */
	public VolumeDecorator(NoteSynthesizer decoratedSynthesizer, double volumeMultiplier) {
		super(decoratedSynthesizer);
		this.volumeMultiplier = volumeMultiplier;
	}

	
	
	/**
     * Synthesizes the given note with the decorated synthesizer and
     * applies the volume multiplier to the resulting audio samples.
     * 
     * @param note The musical note to synthesize.
     * @param tempo The tempo in beats per minute (BPM).
     * @param volume The base volume of the note (before applying the multiplier).
     * @return An array of audio samples with the adjusted volume.
     */
	@Override
	public double[] synthesize(Note note, int tempo, double volume) {
		double[] samples = super.synthesize(note, tempo, volume);
		for (int i = 0; i < samples.length; i++) {
			samples[i] *= volumeMultiplier;
		}

		return samples;
	}

}
