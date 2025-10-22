package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;
import java.util.Random;

public class NoiseDecorator implements NoteSynthesizer {

    private final NoiseDecorator base;
    private final double noiseLevel;
    private final Random random = new Random();

    public NoiseSynthesizer(NoteSynthesizer base, double noiseLevel) {
        this.base = base;
        this.noiseLevel = noiseLevel;
    }

    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
        double[] samples = base.synthesize(note, tempo, volume);
        for (int i = 0; i < samples.length; i++) {
            samples[i] += (random.nextDouble() * 2 - 1) * noiseLevel; // adds white noise in range [-noiseLevel, noiseLevel]
        }
        return samples;
    }
}
