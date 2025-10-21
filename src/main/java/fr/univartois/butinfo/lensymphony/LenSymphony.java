package fr.univartois.butinfo.lensymphony;

import java.io.File;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import fr.univartois.butinfo.lensymphony.musicxml.MusicXMLSaxParser;
import fr.univartois.butinfo.lensymphony.notes.AbstractNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.NoteFactory;
import fr.univartois.butinfo.lensymphony.synthesizer.Instrument;
import fr.univartois.butinfo.lensymphony.synthesizer.NoteSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.SimpleMusicSynthesizer;
import fr.univartois.butinfo.lensymphony.synthesizer.SimultaneousVoice;

/**
 * The LenSymphony class provides a simple application to synthesize and play music from a
 * MusicXML file.
 * This file must be provided as a command line argument to the application.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public final class LenSymphony {

    /**
     * The note factory used to create notes.
     */
    private static AbstractNoteFactory noteFactory =  NoteFactory.getInstance();

    /**
     * Disables instantiation.
     */
    private LenSymphony() {
        throw new AssertionError("No LenSymphony instances for you!");
    }

    /**
     * The main method of the application.
     *
     * @param args The command line arguments, which must contain exactly the path to the
     *        MusicXML file to play.
     *
     * @throws Exception If any error occurs.
     */
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            throw new IllegalArgumentException("MusicXML file is required as single argument");
        }

        // Create the SAX parser.
        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser saxParser = factory.newSAXParser();

        // Parse the MusicXML file.
        MusicXMLSaxParser handler = new MusicXMLSaxParser(noteFactory);
        saxParser.parse(new File(args[0]), handler);

        int tempo = handler.getTempo(); // Get the tempo from the parsed file.

        // Create the composite synthesizer for simultaneous voices.
        SimultaneousVoice composite = new SimultaneousVoice();

        // For each part (voice/instrument) in the piece, create a synthesizer and add it to the composite.
        for (var entry : handler.getParts().entrySet()) {
            String partName = entry.getKey(); // Name of the part (can be used for instrument selection).
            java.util.List<fr.univartois.butinfo.lensymphony.notes.Note> notes = entry.getValue(); // Notes for this part.

            Instrument instrument = Instrument.PIANO; // Default instrument, can be customized per part.
            NoteSynthesizer ns = instrument.getSynthesizer(); // Get the synthesizer for the instrument.

            // Create the synthesizer for this voice (uses your constructor: notes + ns)
            SimpleMusicSynthesizer sms = new SimpleMusicSynthesizer(notes, ns,tempo);

            composite.addVoice(sms); // Add the voice synthesizer to the composite.
        }

        // Synthesize and play the complete piece with all voices.
        composite.synthesize(); // Synthesize all voices simultaneously.
        composite.play(); // Play the complete music.
    }
}
