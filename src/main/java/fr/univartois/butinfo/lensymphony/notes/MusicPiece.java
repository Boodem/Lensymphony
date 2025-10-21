package fr.univartois.butinfo.lensymphony.notes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * The {@code MusicPiece} class represents a complete musical piece,
 * composed of one or more {@link Staff} objects and a global tempo.
 *
 * It implements the {@link Iterable} interface to allow easy traversal
 * of its staffs.
 *
 * @author Romain Delelis
 */
public class MusicPiece implements Iterable<Staff> {

    /**
     * The tempo of this piece, in beats per minute (BPM).
     */
    private final int tempo;

    /**
     * The list of staffs (one per instrument) that make up this piece.
     */
    private final List<Staff> staffs = new ArrayList<>();

    /**
     * Creates a new {@code MusicPiece} with the specified tempo.
     *
     * @param tempo The tempo of this piece, in BPM. Must be positive.
     */
    public MusicPiece(int tempo) {
        if (tempo <= 0) {
            throw new IllegalArgumentException("Tempo must be positive.");
        }
        this.tempo = tempo;
    }

    /**
     * Adds a staff (instrument track) to this musical piece.
     *
     * @param staff The {@link Staff} to add. Must not be {@code null}.
     */
    public void addStaff(Staff staff) {
        if (staff == null) {
            throw new IllegalArgumentException("Staff cannot be null.");
        }
        staffs.add(staff);
    }

    /**
     * Returns the tempo of this piece, in beats per minute (BPM).
     *
     * @return The tempo of this musical piece.
     */
    public int getTempo() {
        return tempo;
    }

    /**
     * Returns an iterator over the staffs of this piece.
     *
     * @return An {@link Iterator} to traverse the staffs.
     */
    @Override
    public Iterator<Staff> iterator() {
        return staffs.iterator();
    }
}
