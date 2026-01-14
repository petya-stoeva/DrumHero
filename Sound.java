import javax.sound.sampled.UnsupportedAudioFileException;
import javax.sound.sampled.LineUnavailableException;
import java.io.IOException;

public interface Sound {
    void playSound() throws UnsupportedAudioFileException, IOException, LineUnavailableException;
}