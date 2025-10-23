package fr.univartois.butinfo.lensymphony;

import java.io.File;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import fr.univartois.butinfo.lensymphony.musicxml.MusicXMLSaxParser;
import fr.univartois.butinfo.lensymphony.notes.AbstractNoteFactory;
import fr.univartois.butinfo.lensymphony.notes.Note;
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

        int tempo = handler.getTempo();

        // Composite synthesizer to play all parts simultaneously
        SimultaneousVoice composite = new SimultaneousVoice();

        // Define an array of instruments to assign to parts
        Instrument[] instruments =  {Instrument.XYLOPHONE,
                Instrument.XYLOPHONE,
                Instrument.TRIANGLE,
                Instrument.SNARE_DRUM,
                Instrument.BASS_DRUM,
                Instrument.CYMBAL};

        int instrumentIndex = 0;

        // For each part in the piece
        for (var entry : handler.getParts().entrySet()) {
            String partName = entry.getKey();
            java.util.List<Note> notes = entry.getValue();

            // Assign a single instrument to this part
            Instrument instrument = instruments[instrumentIndex % instruments.length];
            NoteSynthesizer ns = instrument.getSynthesizer();

            // Create a synthesizer for this part
            SimpleMusicSynthesizer sms = new SimpleMusicSynthesizer(notes, ns, tempo);
            composite.addVoice(sms);

            instrumentIndex++; // Move to the next instrument for the next part
        }

        // Synthesize and play all parts together
        composite.synthesize();
        composite.play();

    }
}


