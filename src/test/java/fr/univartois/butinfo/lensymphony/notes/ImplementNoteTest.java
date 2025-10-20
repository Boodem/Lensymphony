package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class ImplementNoteTest {

    @Test
    void testFrequencyAndDuration() {
        NotePitch pitch = NotePitch.of(PitchClass.A, 4); // 440 Hz
        NoteValue value = NoteValue.QUARTER;
        ImplementNote note = new ImplementNote(pitch, value);

        assertEquals(440.0, note.getFrequency(), 0.01);
        assertEquals(value.duration(120), note.getDuration(120));
    }

    @Test
    void testGetDuration() {
        NotePitch pitch = NotePitch.of(PitchClass.C, 4);
        NoteValue value = NoteValue.QUARTER;
        ImplementNote note = new ImplementNote(pitch, value);
        int tempo = 120; // BPM

        assertEquals(value.duration(tempo), note.getDuration(tempo));
    }

}
