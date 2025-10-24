package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

class NoteFactoryTest {

    private final NoteFactory factory = NoteFactory.getInstance();

    @Test
    @DisplayName("Singleton instance should not be null")
    void testSingletonInstance() {
        assertNotNull(factory, "NoteFactory instance should not be null");
        assertSame(factory, NoteFactory.getInstance(), "getInstance should always return the same object");
    }

    @Test
    @DisplayName("Create Rest")
    void testCreateRest() {
        Note rest = factory.createRest(NoteValue.QUARTER);
        assertNotNull(rest, "Rest should not be null");
        assertTrue(rest instanceof Rest, "Returned object should be of type Rest");
    }

    @Test
    @DisplayName("Create Note")
    void testCreateNote() {
        Note note = factory.createNote(NotePitch.of(PitchClass.C, 4), NoteValue.HALF);
        assertNotNull(note, "Note should not be null");
        assertTrue(note instanceof ImplementNote, "Returned object should be of type ImplementNote");
    }

    @Test
    @DisplayName("Create Dotted Note")
    void testCreateDottedNote() {
        Note baseNote = factory.createNote(NotePitch.of(PitchClass.D, 4), NoteValue.QUARTER);
        Note dotted = factory.createDottedNote(baseNote);
        assertNotNull(dotted, "DottedNote should not be null");
        assertTrue(dotted instanceof DottedNote, "Returned object should be DottedNote");
    }

    @Test
    @DisplayName("Create Fermata On")
    void testCreateFermataOn() {
        Note baseNote = factory.createNote(NotePitch.of(PitchClass.E, 4), NoteValue.EIGHTH);
        Note fermata = factory.createFermataOn(baseNote);
        assertNotNull(fermata, "FermataOn should not be null");
        assertTrue(fermata instanceof FermataOn, "Returned object should be FermataOn");
    }

}
