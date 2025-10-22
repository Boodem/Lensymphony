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
     * Synth pad instrument with 25 harmonics.
     */
    SYNTH_PAD(
        new ComplexHarmonicNote(
            PureToneSynthesizer.getInstance(),
            25,
            i -> i,
            (i, t) -> 1.0
        )
    ),

    /** 
     * Violin instrument: 10 harmonics + ADSR + Vibrato
     */
    VIOLIN(
        new VibratoDecorator(
            new ADSRDecorator(
                new ComplexHarmonicNote(
                    PureToneSynthesizer.getInstance(),
                    10,
                    i -> i,          // harmonics function
                    (i, t) -> 1.0    // amplitude function
                ),
                0.1, 0.2, 0.7, 0.3 // ADSR a, d, s, r
            ),
            0.01, 5.0             // Vibrato p, v
        )
    ),

    /** 
     * Guitar instrument: 8 harmonics + ADSR + Vibrato
     */
    GUITAR(
        new VibratoDecorator(
            new ADSRDecorator(
                new ComplexHarmonicNote(
                    PureToneSynthesizer.getInstance(),
                    8,
                    i -> i,           // harmonics function
                    (i, t) -> 1.5/i   // amplitude function
                ),
                0.008, 0.05, 0.2, 2.5 // ADSR a, d, s, r
            ),
            0.02, 3.0                // Vibrato p, v
        )
    ),

    /**
     * Piano instrument: 10 harmonics + ADSR
     */
    PIANO(
        new ADSRDecorator(
            new ComplexHarmonicNote(
                PureToneSynthesizer.getInstance(),
                10,
                i -> i,                  // harmonics function
                (i, t) -> Math.exp(-2*i*t)/i // amplitude function
            ),
            0.01, 0.3, 0.2, 0.5         // ADSR a, d, s, r
        )
    ),

    /**
     * Flute instrument: 5 odd harmonics + ADSR + Noise + Vibrato
     */
    FLUTE(
        new VibratoDecorator(
            new NoiseSynthesizer(
                new ADSRDecorator(
                    new ComplexHarmonicNote(
                        PureToneSynthesizer.getInstance(),
                        5,
                        i -> 2*i - 1,              // odd harmonics only
                        (i, t) -> 1.0 / Math.pow(3, i-1) // amplitude function
                    ),
                    0.09, 0.0, 1.0, 0.3          // ADSR a, d, s, r
                ),
                0.003                             // noise amplitude
            ),
            0.01, 5.0                             // Vibrato p, v
        )
    ),
    
    /**
     * Celesta instrument: 8 harmonics + very fast ADSR + fast decay of harmonics.
     */
    CELESTA(
        new ADSRDecorator(
            new ComplexHarmonicNote(
                PureToneSynthesizer.getInstance(),
                8,
                i -> i,
                (i, t) -> Math.exp(-1.5 * t) / (i * i) 
            ),
            0.005, 0.1, 0.3, 1.0 
        )
    ),
    /**
     * Electric Bass Guitar: Few lower harmonics + ADSR (pluck sound)
     */
    BASS_GUITAR(
        new ADSRDecorator(
            new ComplexHarmonicNote(
                PureToneSynthesizer.getInstance(),
                5, 
                i -> i,
                (i, t) -> Math.exp(-2*i*t) / Math.pow(i, 0.5) 
            ),
            0.005, 0.1, 0.4, 0.8 
        )
    ),
    /** * Pipe Organ instrument: 15 harmonics + high Sustain ADSR.
     * Characteristics: stable, rich, sustained sound.
     */
    PIPE_ORGAN(
        new ADSRDecorator(
            new ComplexHarmonicNote(
                PureToneSynthesizer.getInstance(),
                15,         
                i -> i,      
                (i, t) -> 1.0 / Math.sqrt(i) 
            ),
            0.005, 
            0.0,  
            0.95,  
            0.5   
        )
    ),

    /**
     * Vibraphone instrument: Percussive metal sound with fast ADSR and a very long Release
     * to simulate the decay of metal bars.
     */
    VIBRAPHONE(
        new ADSRDecorator(
            new ComplexHarmonicNote(
                PureToneSynthesizer.getInstance(),
                10,
                i -> i,
               
                (i, t) -> Math.exp(-0.8 * t) / (i * i) 
            ),
            0.003, 
            0.1,   
            0.1,   
            3.5    
        )
    ),
    


    /**
     * Timpani (Timbales) instrument: Percussion with strong fundamental tone and fast decay.
     * Uses fewer harmonics, fast ADSR, and a simple decay.
     */
    TIMPANI(
        new ADSRDecorator(
            new ComplexHarmonicNote(
                PureToneSynthesizer.getInstance(),
                4,
                i -> i,
               
                (i, t) -> (i == 1 ? 2.0 : 0.5) * Math.exp(-3 * t) / i
            ),
            0.01, 0.2, 0.0, 1.5 
        )
    );

    /**
     * The synthesizer used by this instrument.
     */
    private final NoteSynthesizer synthesizer;

    Instrument(NoteSynthesizer synthesizer) {
        this.synthesizer = synthesizer;
    }

    public NoteSynthesizer getSynthesizer() {
        return synthesizer;
    }
}


