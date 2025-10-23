package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * Singleton class that synthesizes the sound of timbales.
 * The frequency adapts to the note's frequency according to a formula.
 * This class implements the NoteSynthesizer interface.
 *  * @author Ailyas Filali
 *  *
 *  * @version 0.1.0
 */
public final class TimpaniSynthesizer implements NoteSynthesizer {

    private static final NoteSynthesizer INSTANCE = new TimpaniSynthesizer();

    private TimpaniSynthesizer() {
        // Private constructor prevents external instantiation.
    }

    /**
     * Returns the unique instance of the TimpaniSynthesizer.
     *
     * @return The singleton instance.
     */
    public static NoteSynthesizer getInstance() {
        return INSTANCE;
    }

    /**
     * Synthesizes audio samples for the given note.
     * The frequency evolves according to the formula:
     * frequency = f + t * (0.6 * f - f), where f is note frequency.
     *
     * @param note The note to synthesize.
     * @param tempo The tempo in BPM.
     * @param volume The output volume.
     * @return An array of audio samples representing the synthesized sound.
     */
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        if (note.getFrequency() == 0) {
            return new double[0];
        }
        double durationSeconds = note.getDuration(tempo) / 1000.0;
        int sampleCount = (int) (SAMPLE_RATE * durationSeconds);
        double[] samples = new double[sampleCount];

        double f = note.getFrequency();

        for (int i = 0; i < sampleCount; i++) {
            double t = i / (double) SAMPLE_RATE;
            double frequency = f + t * (0.6 * f - f);
            samples[i] = volume * Math.exp(-5 * t) * Math.sin(2 * Math.PI * frequency * t);
        }

        return samples;
    }
}
