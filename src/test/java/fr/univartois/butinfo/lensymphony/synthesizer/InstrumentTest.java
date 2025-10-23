package fr.univartois.butinfo.lensymphony.synthesizer;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import fr.univartois.butinfo.lensymphony.synthesizer.Instrument;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;

class InstrumentTest {

    @Test
    void testSynthesizersNotNull() {
        for (Instrument instr : Instrument.values()) {
            assertNotNull(instr.getSynthesizer(), "Le synthétiseur de " + instr + " ne doit pas être null");
        }
    }

    @Test
    void testHarmonicInstruments() {
        NoteSynthesizer pianoSynth = Instrument.PIANO.getSynthesizer();
        assertEquals("HarmonicNote", pianoSynth.getClass().getSimpleName());

        NoteSynthesizer violinSynth = Instrument.VIOLIN.getSynthesizer();
        assertEquals("HarmonicNote", violinSynth.getClass().getSimpleName());

        NoteSynthesizer synthPadSynth = Instrument.SYNTH_PAD.getSynthesizer();
        assertEquals("HarmonicNote", synthPadSynth.getClass().getSimpleName());
    }

}
