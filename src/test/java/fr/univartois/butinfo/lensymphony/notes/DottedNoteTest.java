package fr.univartois.butinfo.lensymphony.notes;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**

* Test class for {@link DottedNote}.
* This class checks that the dotted note behaves correctly
* regarding frequency and duration calculations.
  */
  public class DottedNoteTest {

  private Note baseNote;
  private DottedNote dottedNote;

  @BeforeEach
  void setUp() {
  // Mock note for testing — using an anonymous class
  baseNote = new Note() {
  @Override
  public double getFrequency() {
  return 440.0; // A4
  }

  
       @Override
       public int getDuration(int tempo) {
           return 400; // base duration
       }
   };

   dottedNote = new DottedNote(baseNote);
  

  }

  @Test
  void testGetFrequency_ShouldReturnBaseNoteFrequency() {
  assertEquals(baseNote.getFrequency(), dottedNote.getFrequency(),
  "The frequency of a dotted note should be equal to the base note's frequency.");
  }

  @Test
  void testGetDuration_ShouldBeOneAndHalfTimesBaseDuration() {
  int tempo = 120;
  int expected = (int) (baseNote.getDuration(tempo) * 1.5);
  assertEquals(expected, dottedNote.getDuration(tempo),
  "The duration of a dotted note should be 1.5 times the base note's duration.");
  }
  }
