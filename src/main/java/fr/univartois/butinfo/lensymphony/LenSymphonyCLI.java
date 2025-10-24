package fr.univartois.butinfo.lensymphony;

import picocli.CommandLine;
import picocli.CommandLine.Option;
import java.util.HashMap;
import java.util.Map;

/**
 * LenSymphonyCLI - Interface en ligne de commande pour LenSymphony
 * 
 * @author lefeb
 * @version 0.1.0
 */
public class LenSymphonyCLI implements Runnable {

    @Option(names = {"-i", "--input"}, required = true, description = "Input MusicXML file")
    private String inputFile;

    @Option(names = {"-o", "--output"}, description = "Output WAV file (optional)")
    private String outputFile;

    @Option(names = {"-p", "--play"}, description = "Play the piece in real time")
    private boolean play;

    @Option(names = {"-v", "--voice"}, description = "Voice mapping: <id>:<instrument>")
    private String[] voices;

    @Override
    public void run() {
        try {
            Map<String, String> voiceConfig = new HashMap<>();
            if (voices != null) {
                for (String v : voices) {
                    String[] parts = v.split(":");
                    if (parts.length == 2) {
                        voiceConfig.put(parts[0], parts[1]);
                    } else {
                        throw new IllegalArgumentException("Invalid voice mapping: " + v);
                    }
                }
            }

            // Call LenSymphony
            LenSymphony.start(inputFile, outputFile, play, voiceConfig);

        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new LenSymphonyCLI()).execute(args);
        System.exit(exitCode);
    }
}
