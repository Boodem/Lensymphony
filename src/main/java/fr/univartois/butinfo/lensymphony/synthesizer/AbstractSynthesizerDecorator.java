package fr.univartois.butinfo.lensymphony.synthesizer;

import fr.univartois.butinfo.lensymphony.notes.Note;

/**
 * AbstractSynthesizerDecorator - Base class for decorators that modify the behavior of a NoteSynthesizer.
 * <p>
 * This abstract class serves as the foundation for all synthesizer decorators,
 * storing a reference to the wrapped {@link NoteSynthesizer}.
 * </p>
 *
 * @author Romain
 * @version 0.1.0
 */
public abstract class AbstractSynthesizerDecorator implements NoteSynthesizer {

    /**
     * The underlying NoteSynthesizer being decorated.
     */
    protected final NoteSynthesizer baseSynth;

    /**
     * Creates a new {@code AbstractSynthesizerDecorator} wrapping the given synthesizer.
     *
     * @param baseSynth The {@link NoteSynthesizer} to decorate.
     * @throws NullPointerException if {@code baseSynth} is null.
     */
    protected AbstractSynthesizerDecorator(NoteSynthesizer baseSynth) {
        if (baseSynth == null) {
            throw new NullPointerException("Base synthesizer cannot be null.");
        }
        this.baseSynth = baseSynth;
    }
    
    
    @Override
    public double[] synthesize(Note note, int tempo, double volume) {
    return baseSynth.synthesize(note, tempo, volume);
    }

}
