package fr.univartois.butinfo.lensymphony.notes;

/**
 * Represents a rest (silence) in a musical score.
 * A rest has no frequency but still has a specific duration.
 */
public class Rest implements Note {

    /**
     * The rhythmic value of the rest (whole, half, quarter, etc.).
     */
    private final NoteValue value;

    /**
     * Creates a new rest with the specified note value.
     *
     * @param value The rhythmic value of this rest.
     */
    public Rest(NoteValue value) {
        this.value = value;
    }

    /**
     * Returns the frequency of this rest.
     * Always 0.0 since a rest produces no sound.
     *
     * @return 0.0
     */
    @Override
    public double getFrequency() {
        return 0.0;
    }

    /**
     * Returns the duration of this rest in milliseconds, according to the tempo.
     *
     * @param tempo The tempo in beats per minute (BPM).
     * @return The duration of this rest in milliseconds.
     */
    @Override
    public int getDuration(int tempo) {
        return value.duration(tempo);
    }

    /**
     * Returns the rhythmic value of this rest.
     *
     * @return The note value of this rest.
     */
    public NoteValue getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "Rest(" + value + ")";
    }
}
