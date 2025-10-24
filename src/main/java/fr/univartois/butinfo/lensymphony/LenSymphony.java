package fr.univartois.butinfo.lensymphony;

import java.io.File;
import java.util.List;
import java.util.Map;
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

    private static final AbstractNoteFactory noteFactory = NoteFactory.getInstance();

    private LenSymphony() {
        throw new AssertionError("No LenSymphony instances for you!");
    }

    /**
     * Start music synthesis with given options.
     *
     * @param inputFile  MusicXML file to read
     * @param outputFile WAV output file (optional)
     * @param play       Play in real time
     * @param voices     Map of voiceId -> instrument (some can be missing)
     * @throws Exception if an error occurs
     */
    public static void start(String inputFile, String outputFile, boolean play, Map<String, String> voices) throws Exception {
        if (inputFile == null || inputFile.isBlank()) {
            throw new IllegalArgumentException("MusicXML input file is required");
        }

        // Create SAX parser
        SAXParserFactory factory = SAXParserFactory.newInstance();
        SAXParser saxParser = factory.newSAXParser();
        MusicXMLSaxParser handler = new MusicXMLSaxParser(noteFactory);
        saxParser.parse(new File(inputFile), handler);

        // Default instruments for missing voices
        Instrument[] defaultInstruments = Instrument.values();

        int defaultIndex = 0;
        for (String partId : handler.getParts().keySet()) {
            if (voices == null) voices = new java.util.HashMap<>();
            if (!voices.containsKey(partId)) {
                voices.put(partId, defaultInstruments[defaultIndex % defaultInstruments.length].name());
                defaultIndex++;
            }
        }

        int tempo = handler.getTempo();
        SimultaneousVoice composite = new SimultaneousVoice();

        // Create synthesizers for each part
        for (var entry : handler.getParts().entrySet()) {
            String partId = entry.getKey();
            List<Note> notes = entry.getValue();

            Instrument instrument;
            try {
                instrument = Instrument.valueOf(voices.get(partId).toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Unknown instrument '" + voices.get(partId) + "' for part " + partId);
            }

            NoteSynthesizer ns = instrument.getSynthesizer();
            SimpleMusicSynthesizer sms = new SimpleMusicSynthesizer(notes, ns, tempo);
            composite.addVoice(sms);
        }

        composite.synthesize();

        if (play) composite.play();
        if (outputFile != null && !outputFile.isBlank()) {
            composite.save(outputFile);
            System.out.println("✅ Audio exported to " + outputFile);
        }
    }
}


