package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.MusicPiece;

import java.util.ArrayList;
import java.util.List;

/**
 * Composite MusicSynthesizer that combines multiple voices playing simultaneously.
 * Each voice is a MusicSynthesizer, and their samples are mixed together.
 */
public class SimultaneousVoice implements MusicSynthesizer {

    /**
     * List of all voices (MusicSynthesizer) to be played simultaneously.
     */
    private final List<MusicSynthesizer> voices = new ArrayList<>();

    /**
     * Adds a new voice (MusicSynthesizer) to the composite.
     * @param voice The MusicSynthesizer to add.
     */
    public void addVoice(MusicSynthesizer voice) {
        voices.add(voice);
    }

    /**
     * Calls synthesize() on all contained voices.
     */
    @Override
    public void synthesize() {
        for (MusicSynthesizer voice : voices) {
            voice.synthesize();
        }
    }

    /**
     * Returns the mixed audio samples of all voices.
     * The result array has the maximum length of all voices.
     * If a voice is shorter, missing values are considered as 0.
     * The result is averaged by the number of voices.
     * @return The mixed and averaged audio samples.
     */
    @Override
    public double[] getSamples() {
        // If there are no voices, return an empty array.
        if (voices.isEmpty()) {
            return new double[0];
        }

        // Find the maximum length among all sample arrays.
        int maxLength = 0;
        for (MusicSynthesizer voice : voices) {
            double[] samples = voice.getSamples();
            if (samples.length > maxLength) {
                maxLength = samples.length;
            }
        }

        // Create the combined samples array with the maximum length.
        double[] combinedSamples = new double[maxLength];

        // Add samples from each voice, filling missing values with 0 if the array is shorter.
        for (MusicSynthesizer voice : voices) {
            double[] samples = voice.getSamples();
            for (int i = 0; i < maxLength; i++) {
                if (i < samples.length) {
                    combinedSamples[i] += samples[i];
                }
                // If the voice is shorter, add 0 (do nothing).
            }
        }

        // Average the combined samples by the number of voices.
        int numVoices = voices.size();
        for (int i = 0; i < maxLength; i++) {
            combinedSamples[i] /= numVoices;
        }

        return combinedSamples;
    }

    /**
     * Utility method to create a SimultaneousVoice composite from a MusicPiece.
     * For each staff in the piece, creates a SimpleMusicSynthesizer and adds it as a voice.
     * @param piece The MusicPiece containing all staves (voices).
     * @return A SimultaneousVoice composite with all voices from the piece.
     */
    public static SimultaneousVoice createCompositeFromPiece(MusicPiece piece) {
        SimultaneousVoice composite = new SimultaneousVoice();
        for (var staff : piece) {
            NoteSynthesizer ns = staff.getInstrument().getSynthesizer();
            SimpleMusicSynthesizer sms = new SimpleMusicSynthesizer(staff, ns, piece.getTempo());
            composite.addVoice(sms);
        }
        return composite;
    }
}
