package fr.univartois.butinfo.lensymphony.notes;

import fr.univartois.butinfo.lensymphony.synthesizer.Instrument;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Staff} class.
 *
 * @author Ninon
 * @version 0.1.0
 */
public class StaffTest {

    private Staff staff;

    @BeforeEach
    void setUp() {
        staff = new Staff(Instrument.PURE_TONE, new ArrayList<>());
    }

    @Test
    void testInstrumentIsSetCorrectly() {
        assertEquals(Instrument.PURE_TONE, staff.getInstrument(),
                "The instrument associated with the staff should be PURE_TONE");
    }

    @Test
    void testAddNote() {
        Note note = new ImplementNote(NotePitch.of(PitchClass.C, 4), NoteValue.QUARTER);
        staff.addNote(note);

        Iterator<Note> it = staff.iterator();
        assertTrue(it.hasNext(), "Iterator should contain at least one note");
        assertEquals(note, it.next(), "The added note should be found in the iterator");
    }

    @Test
    void testIteratorOrder() {
        Note n1 = new ImplementNote(NotePitch.of(PitchClass.C, 4), NoteValue.QUARTER);
        Note n2 = new ImplementNote(NotePitch.of(PitchClass.D, 4), NoteValue.QUARTER);
        Note n3 = new ImplementNote(NotePitch.of(PitchClass.E, 4), NoteValue.HALF);

        staff.addNote(n1);
        staff.addNote(n2);
        staff.addNote(n3);

        Iterator<Note> it = staff.iterator();

        assertEquals(n1, it.next(), "First note should be C4");
        assertEquals(n2, it.next(), "Second note should be D4");
        assertEquals(n3, it.next(), "Third note should be E4");
        assertFalse(it.hasNext(), "Iterator should be exhausted after all notes are read");
    }

    @Test
    void testEmptyStaffIterator() {
        Iterator<Note> it = staff.iterator();
        assertFalse(it.hasNext(), "Empty staff should not contain any notes");
    }
}
