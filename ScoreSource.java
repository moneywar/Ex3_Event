public class ScoreSource extends Source {
    private String score;

    public String getScoreLine() {
        return score;
    }
    
    public void setScoreLine(String score) {
        this.score = score;
        setScoreEvent(new ScoreEvent(this, score));
    }
}