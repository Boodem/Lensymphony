package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

public class TiedNoteTest {

    @Test
    void testGetFrequencyReturnsFirstNoteFrequency() {
        Note note1 = new ImplementNote(NotePitch.of(PitchClass.C, 4), NoteValue.QUARTER);
        Note note2 = new ImplementNote(NotePitch.of(PitchClass.C, 4), NoteValue.EIGHTH);
        TiedNote tied = new TiedNote(List.of(note1, note2));

        assertEquals(note1.getFrequency(), tied.getFrequency());
    }

    @Test
    void testGetDurationSumsDurations() {
        Note note1 = new ImplementNote(NotePitch.of(PitchClass.C, 4), NoteValue.QUARTER);
        Note note2 = new ImplementNote(NotePitch.of(PitchClass.C, 4), NoteValue.EIGHTH);
        TiedNote tied = new TiedNote(List.of(note1, note2));

        int tempo = 120;
        int expectedDuration = note1.getDuration(tempo) + note2.getDuration(tempo);
        assertEquals(expectedDuration, tied.getDuration(tempo));
    }

    @Test
    void testGetFrequencyThrowsWhenEmpty() {
        TiedNote tied = new TiedNote(List.of());
        assertThrows(IllegalStateException.class, tied::getFrequency);
    }

    @Test
    void testCreateTiedNotesFactory() {
        NoteFactory factory = NoteFactory.getInstance();
        Note note1 = factory.createNote(NotePitch.of(PitchClass.D, 4), NoteValue.HALF);
        Note note2 = factory.createNote(NotePitch.of(PitchClass.D, 4), NoteValue.HALF);

        Note tied = factory.createTiedNotes(List.of(note1, note2));
        assertTrue(tied instanceof TiedNote);
        assertEquals(note1.getFrequency(), tied.getFrequency());

        int tempo = 100;
        assertEquals(note1.getDuration(tempo) + note2.getDuration(tempo), tied.getDuration(tempo));
    }
}
