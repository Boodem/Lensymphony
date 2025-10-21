/**
 * 
 */
package fr.univartois.butinfo.lensymphony.notes;

/**
 * The AbstractNoteFactory interface defines a factory for creating musical notes.
 *
 * @author Mathys Gaspard
 *
 * @version 0.1.0
 */
public class FermataOn implements Note {

	/**

	The base note to which the dotted effect is applied.
	*/
	private final Note note;
	
	private final double FERMATA_MULTIPLIER = 1.8;

	/**

	Creates a new dotted note from a given base note.
	@param baseNote The note on which the dotted duration is based.
	*/
	public FermataOn(Note note) {
		this.note = note;
	}

	/**

	Returns the frequency of the dotted note.
	Since the frequency of a dotted note is the same as its base note, this method simply returns the base note's frequency.
	@return The frequency of the base note.
	@see fr.univartois.butinfo.lensymphony.notes.Note#getFrequency()
	*/
	@Override
	public double getFrequency() {
		return note.getFrequency();
	}

	/**

	Returns the duration of the dotted note in milliseconds.
	The duration is calculated as 1.8 times the base note's duration, reflecting the increase of 50% for dotted notes.
	@param tempo The tempo of the piece, in beats per minute.
	@return The duration of the dotted note at the given tempo.
	@see fr.univartois.butinfo.lensymphony.notes.Note#getDuration(int)
	*/
	@Override
	public int getDuration(int tempo) {
		return (int) (note.getDuration(tempo) * FERMATA_MULTIPLIER);
	}

}
