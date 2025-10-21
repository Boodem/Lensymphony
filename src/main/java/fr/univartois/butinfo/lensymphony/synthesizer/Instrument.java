/**
 * Ce fichier fait partie du projet lensymphony.
 *
 * (c) 2025 lefeb
 * Tous droits réservés.
 */

package fr.univartois.butinfo.lensymphony.synthesizer;


/**
 * type Instrument
 *
 * @author Ninon Lefebvre
 *
 * @version 0.1.0
 */
public enum Instrument {
    
    /**
     * Pure tone instrument using the {@link PureToneSynthesizer}.
     */
    PURE_TONE(PureToneSynthesizer.getInstance()),
    
    /**
     * Piano instrument with 20 harmonics.
     */
    PIANO(new HarmonicNote(PureToneSynthesizer.getInstance(), 20)),

    /**
     * Violin instrument with 18 harmonics.
     */
    VIOLIN(new HarmonicNote(PureToneSynthesizer.getInstance(), 18)),

    /**
     * Synth pad instrument with 25 harmonics.
     */
    SYNTH_PAD(new HarmonicNote(PureToneSynthesizer.getInstance(), 25));

    /**
     * The synthesizer used by this instrument.
     */
    private final NoteSynthesizer synthesizer;

    /**
     * Creates a new Instrument with the given synthesizer.
     * 
     * @param synthesizer the {@link NoteSynthesizer} associated with this instrument
     */
    Instrument(NoteSynthesizer synthesizer) {
        this.synthesizer = synthesizer;
    }

    /**
     * Returns the synthesizer associated with this instrument.
     * 
     * @return the {@link NoteSynthesizer} of this instrument
     */
    public NoteSynthesizer getSynthesizer() {
        return synthesizer;
    }

}

