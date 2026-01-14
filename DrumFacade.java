import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class DrumFacade implements Iterable<Sound> {
    private static DrumFacade instance;
    private DrumFactory drumFactory;
    private List<Sound> drums;

    private DrumFacade() {
        drumFactory = new DrumFactory();
        drums = new ArrayList<>();
    }

    public static DrumFacade getInstance() {
        if (instance == null) {
            instance = new DrumFacade();
        }
        return instance;
    }

    public void playDrums(String sequence, int tempo, boolean loop) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        do {
            for (int i = 0; i < sequence.length(); i++) {
                char c = sequence.charAt(i);
                switch (c) {
                    case 'a':
                        Sound bass = drumFactory.createDrum("bass");
                        drums.add(bass);
                        break;
                    case 's':
                        Sound snare = drumFactory.createDrum("snare");
                        drums.add(snare);
                        break;
                    case 'd':
                        Sound hiHat = drumFactory.createDrum("hi-hat");
                        drums.add(hiHat);
                        break;
                }
            }

            TempoIterator iterator = new TempoIterator(drums, tempo);
            for (Sound drum : iterator) {
                try {
                    drum.playSound();
                } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
                    e.printStackTrace();
                }
                // Check if user wants to stop the loop
                try {
                    if (reader.ready() && reader.readLine().equalsIgnoreCase("q")) {
                        loop = false;
                        break;
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            drums.clear(); // Clear the sequence
        } while (loop);
    }

    @Override
    public Iterator<Sound> iterator() {
        return drums.iterator();
    }
}
