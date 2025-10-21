package fr.univartois.butinfo.lensymphony.notes;

import java.util.List;

/**
 * A composite note joining several tied notes of the same pitch.
 */
public class TiedNote implements Note {

    /**
     * List of notes to be tied together.
     */
    private final List<Note> tiedNotes;

    /**
     * Constructs a TiedNote from a list of notes.
     * @param tiedNotes Notes of the same pitch to tie together.
     */
    public TiedNote(List<Note> tiedNotes) {
        this.tiedNotes = tiedNotes;
    }

    /**
     * Gets the frequency for the tied note (all notes must have same pitch).
     * @return Frequency in Hertz.
     */
    @Override
    public double getFrequency() {
        if (tiedNotes.isEmpty()) {
            throw new IllegalStateException("No notes in composite.");
        }
        return tiedNotes.getFirst().getFrequency();
    }

    /**
     * Adds up durations of all tied notes for the given tempo.
     * @param tempo Beats per minute.
     * @return Total duration in milliseconds.
     */
    @Override
    public int getDuration(int tempo) {
        int total = 0;
        for (Note note : tiedNotes) {
            total += note.getDuration(tempo);
        }
        return total;
    }
}
