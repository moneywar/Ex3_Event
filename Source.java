import java.util.ArrayList;

public class Source {
    private ArrayList<ScoreListener> listenerList = new ArrayList<>();

    public void add(ScoreListener listener) {
        listenerList.add(listener);
    }

    public void remove(ScoreListener listener) {
        listenerList.remove(listener);
    }

    public void setScoreEvent(ScoreEvent e) {
        for(int i=0;i<listenerList.size();i++) {
            listenerList.get(i).scoreChange(e);
        }
    }
}
