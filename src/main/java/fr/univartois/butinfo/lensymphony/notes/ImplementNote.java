package fr.univartois.butinfo.lensymphony.notes;

public class ImplementNote implements  Note{

    private final NotePitch notePitch;
    private final NoteValue noteValue;

    /**
     * Creates a new {@code ImplementNote} with the specified pitch and note value.
     *
     * @param notePitch The pitch of this note.
     * @param noteValue The rhythmic value of this note.
     */

    public ImplementNote(NotePitch notePitch, NoteValue noteValue){
        this.notePitch = notePitch;
        this.noteValue = noteValue;
    }

    /**
     * Returns the frequency of this note (in Hz) by delegating to its {@link NotePitch}.
     *
     * @return The frequency of this note, in Hertz (Hz).
     */

    @Override
    public double getFrequency() {
        return notePitch.frequency();
    }

    /**
     * Computes the duration of this note (in milliseconds) given a specific tempo.
     * The computation is delegated to the associated {@link NoteValue}.
     *
     * @param tempo The tempo in beats per minute (BPM).
     * @return The duration of this note, in milliseconds.
     */

    @Override
    public int getDuration(int tempo) {
        return noteValue.duration(tempo);
    }
}
