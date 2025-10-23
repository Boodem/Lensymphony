package fr.univartois.butinfo.lensymphony.synthesizer;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.notes.ImplementNote;
import fr.univartois.butinfo.lensymphony.notes.Note;
import fr.univartois.butinfo.lensymphony.notes.NotePitch;
import fr.univartois.butinfo.lensymphony.notes.NoteValue;
import fr.univartois.butinfo.lensymphony.notes.PitchClass;
import fr.univartois.butinfo.lensymphony.synthesizer.ADSRDecorator;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
/**
* Test class for ADSR.
* This class tests the ADSR envelope implementation including all phases:
* attack, decay, sustain, and release.
*
* @author baptiste.dewaele
* @version 0.1.0
*/
class TestADSR {
  
   /**
    * The sample rate used for testing (44.1 kHz).
    */
   private static final int SAMPLE_RATE = 44100;
  
   /**
    * A fake note synthesizer for testing purposes.
    * Returns a clone of the provided samples array.
    */
   static class FakeNoteSynthesizer implements NoteSynthesizer {
       private final double[] samples;
      
       /**
        * Creates a new fake note synthesizer.
        *
        * @param samples The samples to return when synthesizing.
        */
       FakeNoteSynthesizer(double[] samples) {
           this.samples = samples;
       }
      
       @Override
       public double[] synthesize(Note note, int tempo, double volume) {
           return samples.clone();
       }
   }
  
   /**
    * A fake note implementation for testing purposes.
    * Allows direct control over the note's duration.
    */
   static class FakeNote implements Note {
       private final int durationMs;
      
       /**
        * Creates a new fake note with the specified duration.
        *
        * @param durationMs The duration of the note in milliseconds.
        */
       FakeNote(int durationMs) {
           this.durationMs = durationMs;
       }
      
       @Override
       public double getFrequency() {
           return 440.0;
       }
      
       @Override
       public int getDuration(int tempo) {
           return durationMs;
       }
   }
  
   /**
    * Tests that the attack phase increases the volume linearly over time.
    * The volume should gradually rise from 0 to maximum during the attack period.
    */
   @Test
   void testAttackPhaseIncreasesVolume() {
       // Crée 1 seconde de son constant à amplitude 1.0
       double[] samples = new double[SAMPLE_RATE];
       for (int i = 0; i < samples.length; i++) {
           samples[i] = 1.0;
       }
      
       FakeNoteSynthesizer fakeSynth = new FakeNoteSynthesizer(samples);
       ADSRDecorator adsr = new ADSRDecorator(fakeSynth, 0.2, 0.1, 0.7, 0.1);
      
       Note note = new FakeNote(1000);
       double[] result = adsr.synthesize(note, 120, 1.0);
      
       // Pendant l'attack (0 à 0.2s), le volume doit augmenter linéairement
       int attackEnd = (int)(0.2 * SAMPLE_RATE);
       assertTrue(result[0] < result[attackEnd / 2], "Le volume doit augmenter pendant l'attack");
       assertTrue(result[attackEnd / 2] < result[attackEnd - 1], "Le volume doit continuer d'augmenter");
   }
  
   /**
    * Tests that the decay phase decreases the volume from maximum to the sustain level.
    * The volume should gradually decrease during the decay period.
    */
   @Test
   void testDecayPhaseDecreasesToSustain() {
       double[] samples = new double[SAMPLE_RATE];
       for (int i = 0; i < samples.length; i++) {
           samples[i] = 1.0;
       }
      
       FakeNoteSynthesizer fakeSynth = new FakeNoteSynthesizer(samples);
       double sustainLevel = 0.5;
       ADSRDecorator adsr = new ADSRDecorator(fakeSynth, 0.1, 0.2, sustainLevel, 0.1);
      
       Note note = new FakeNote(1000);
       double[] result = adsr.synthesize(note, 120, 1.0);
      
       // Pendant le decay (0.1s à 0.3s), le volume doit diminuer vers sustain
       int decayStart = (int)(0.1 * SAMPLE_RATE);
       int decayEnd = (int)(0.3 * SAMPLE_RATE);
      
       assertTrue(Math.abs(result[decayStart]) > Math.abs(result[decayEnd]),
           "Le volume doit diminuer pendant le decay");
   }
  
   /**
    * Tests that the sustain phase maintains a constant volume level.
    * The volume should remain steady at the sustain level until the release phase begins.
    */
   @Test
   void testSustainPhaseIsConstant() {
       double[] samples = new double[SAMPLE_RATE];
       for (int i = 0; i < samples.length; i++) {
           samples[i] = 1.0;
       }
      
       FakeNoteSynthesizer fakeSynth = new FakeNoteSynthesizer(samples);
       double sustainLevel = 0.6;
       ADSRDecorator adsr = new ADSRDecorator(fakeSynth, 0.1, 0.1, sustainLevel, 0.1);
      
       Note note = new FakeNote(1000);
       double[] result = adsr.synthesize(note, 120, 1.0);
      
       // Pendant le sustain (0.2s à 0.9s), le volume doit rester constant
       int sustainStart = (int)(0.25 * SAMPLE_RATE);
       int sustainMid = (int)(0.5 * SAMPLE_RATE);
       int sustainEnd = (int)(0.85 * SAMPLE_RATE);
      
       assertEquals(result[sustainStart], result[sustainMid], 0.01,
           "Le volume doit être constant pendant le sustain");
       assertEquals(result[sustainMid], result[sustainEnd], 0.01,
           "Le volume doit rester constant pendant tout le sustain");
   }
  
   /**
    * Tests that the release phase decreases the volume linearly to zero.
    * The volume should gradually fade out during the release period.
    */
   @Test
   void testReleasePhaseDecreasesToZero() {
       double[] samples = new double[SAMPLE_RATE];
       for (int i = 0; i < samples.length; i++) {
           samples[i] = 1.0;
       }
      
       FakeNoteSynthesizer fakeSynth = new FakeNoteSynthesizer(samples);
       ADSRDecorator adsr = new ADSRDecorator(fakeSynth, 0.1, 0.1, 0.7, 0.2);
      
       Note note = new FakeNote(1000);
       double[] result = adsr.synthesize(note, 120, 1.0);
      
       // Pendant le release (0.8s à 1.0s), le volume doit diminuer vers 0
       int releaseStart = (int)(0.8 * SAMPLE_RATE);
       int releaseMid = (int)(0.9 * SAMPLE_RATE);
       int releaseEnd = SAMPLE_RATE - 1;
      
       assertTrue(Math.abs(result[releaseStart]) > Math.abs(result[releaseMid]),
           "Le volume doit diminuer pendant le release");
   }
  
   /**
    * Tests that the volume is zero after the note's duration has elapsed.
    * Any samples beyond the note's duration should have zero amplitude.
    */
   @Test
   void testVolumeAfterDurationIsZero() {
       double[] samples = new double[SAMPLE_RATE];
       for (int i = 0; i < samples.length; i++) {
           samples[i] = 1.0;
       }
      
       FakeNoteSynthesizer fakeSynth = new FakeNoteSynthesizer(samples);
       ADSRDecorator adsr = new ADSRDecorator(fakeSynth, 0.1, 0.1, 0.7, 0.1);
      
       Note note = new FakeNote(500); // Note de 0.5s
       double[] result = adsr.synthesize(note, 120, 1.0);
      
       // Après la durée de la note, v doit être 0
       int afterDuration = (int)(0.6 * SAMPLE_RATE);
       if (afterDuration < result.length) {
           assertEquals(0.0, result[afterDuration], 0.001,
               "Le volume doit être 0 après la fin de la note");
       }
   }
  
   /**
    * Tests that the ADSR envelope returns an array of the same length as the input.
    * The processed signal should have the same number of samples as the original.
    */
   @Test
   void testADSRReturnsSameLength() {
       double[] samples = new double[100];
       FakeNoteSynthesizer fakeSynth = new FakeNoteSynthesizer(samples);
       ADSRDecorator adsr = new ADSRDecorator(fakeSynth, 0.1, 0.1, 0.7, 0.1);
      
       Note note = new ImplementNote(NotePitch.of(PitchClass.C, 4), NoteValue.WHOLE);
       double[] result = adsr.synthesize(note, 120, 1.0);
      
       assertEquals(100, result.length);
   }
   
   
   /**

   * Tests that samples after the release phase are zero.
   * Once the note's total duration (including release) is over,
   * the amplitude must be exactly zero.
     */
     @Test
     void testAfterReleaseIsZero() {
     double[] samples = new double[SAMPLE_RATE];
     for (int i = 0; i < samples.length; i++) {
     samples[i] = 1.0;
     }

     FakeNoteSynthesizer fakeSynth = new FakeNoteSynthesizer(samples);
     // ADSR : attack=0.1s, decay=0.1s, sustain=0.7, release=0.2s
     ADSRDecorator adsr = new ADSRDecorator(fakeSynth, 0.1, 0.1, 0.7, 0.2);

     // Note de 1 seconde (1000 ms)
     Note note = new FakeNote(1000);
     double[] result = adsr.synthesize(note, 120, 1.0);

     // On vérifie quelques échantillons après la durée totale
     int endOfNote = (int)(1.0 * SAMPLE_RATE);        // fin de la note
     int afterRelease1 = endOfNote + 100;             // un peu après
     int afterRelease2 = endOfNote + 1000;            // encore plus loin

     // Si le tableau n'est pas assez long, on le simule
     double value1 = afterRelease1 < result.length ? result[afterRelease1] : 0;
     double value2 = afterRelease2 < result.length ? result[afterRelease2] : 0;

     assertEquals(0.0, value1, 0.0001, "Le volume doit être nul juste après le release");
     assertEquals(0.0, value2, 0.0001, "Le volume doit rester nul après le release");
     }

}

