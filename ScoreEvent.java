import java.util.EventObject;

public class ScoreEvent extends EventObject {
    private String score;

    public ScoreEvent(Object source, String score) {
        super(source);
        this.score = score;
    }

    public String getScore() {
        return score;
    }
}
