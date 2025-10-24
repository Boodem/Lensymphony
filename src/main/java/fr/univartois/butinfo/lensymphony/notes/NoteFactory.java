/**
 * 
 */
package fr.univartois.butinfo.lensymphony.notes;

import java.util.List;

/**
 * 
 */
public class NoteFactory implements AbstractNoteFactory{
    
    private NoteFactory() {}
    
    private static final NoteFactory INSTANCE=new NoteFactory();


    public static NoteFactory getInstance() {
        
        return INSTANCE; 
    }
	
	/**

	Creates a rest (silence) of the given value.
	@param value The rhythmic value of the rest (e.g., quarter, half, whole).
	@return A new {@link Rest} object with the given duration.
	*/
	@Override
	public Note createRest(NoteValue value) {
		return new Rest(value);
	}

	/**
	Creates a musical note with the specified pitch and value.
	@param pitch The pitch of the note (e.g., C, D, E, etc.).
	@param value The rhythmic value of the note (e.g., quarter, eighth, whole).
	@return A new {@link ImplementNote} representing the given note.
	*/ 
	@Override
	public Note createNote(NotePitch pitch, NoteValue value) {
		return new ImplementNote(pitch,value);
	}

	/**
	Creates a dotted version of the given note.
	@param note The base note to transform into a dotted note.
	@return {@code null} until implemented.
	*/
	@Override
	public Note createDottedNote(Note note) {
		return new DottedNote(note);
	}

	/**
	Creates a note with a fermata (a held note).
	@param note The base note to add a fermata to.
	@return {@code null} until implemented.
	*/
	@Override
	public Note createFermataOn(Note note) {
		return new FermataOn(note);
	}

	/**
	Creates a note representing the tie of several notes.
	@param notes The list of notes to tie together.
	@return {@code null} until implemented.
	*/
    @Override
    public Note createTiedNotes(List<Note> notes) {
        return new TiedNote(notes);
    }

}
