/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 lefeb
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.notes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import fr.univartois.butinfo.lensymphony.synthesizer.Instrument;

/**
 * type Staff
 *
 * @author Ninon Lefebvre
 *
 * @version 0.1.0
 */
public class Staff implements Iterable<Note>{
    
    /**
     * The instrument used to play the notes on this staff
     */
    private final Instrument instrument;
    
    /**
     * The list of notes contained in this staff
     */
    private final List<Note> notes;

    /**
     * Creates a new {@code Staff} instance with the specified instrument and list of notes.
     *
     * @param instrument The instrument associated with this staff.
     * @param notes The list of notes to initialize the staff with.
     */
    public Staff(Instrument instrument,ArrayList<Note> notes) {
        this.instrument = instrument;
        this.notes=notes;
    }
    

    /**
     * Returns the instrument associated with this staff.
     *
     * @return The {@link Instrument} of this staff.
     */
    public Instrument getInstrument() {
        return instrument;
    }

    /**
     * Adds a note to the staff.
     *
     * @param note The {@link Note} to be added.
     */
    public void addNote(Note note) {
        notes.add(note);
    }


    /**
     * Returns an iterator over the notes in this staff.
     *
     * @return an {@link Iterator} of {@link Note}
     */
    @Override
    public Iterator<Note> iterator() {
        return notes.iterator();
    }

}

