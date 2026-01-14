import java.util.Iterator;
import java.util.List;

public class TempoIterator implements Iterable<Sound> {
    private List<Sound> drums;
    private int tempo;
    private int duration;

    public TempoIterator(List<Sound> drums, int tempo) {
        this.drums = drums;
        this.tempo = tempo;
        this.duration = drums.size(); // Initialize the duration to the number of drums
    }

    @Override
    public Iterator<Sound> iterator() {
        return new Iterator<Sound>() {
            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return duration > 0;
            }

            @Override
            public Sound next() {
                Sound drum = drums.get(currentIndex);
                currentIndex = (currentIndex + 1) % drums.size();
                duration--;
                try {
                    Thread.sleep(getTempoInMillis(tempo));
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                return drum;
            }
        };
    }

    private int getTempoInMillis(int tempo) {
        return 60000 / tempo;
    }
}
