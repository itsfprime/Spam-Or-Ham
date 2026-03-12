import java.util.Map;

public class Email {
    private String text;
    private boolean isSpam;
    private Map<String, Integer> features;  // Word counts or similar

    public Email(String text, boolean isSpam) {
        this.text = text;
        this.isSpam = isSpam;
    }

    public String getText() {
        return text;
    }

    public boolean isSpam() {
        return isSpam;
    }

    public Map<String, Integer> getFeatures() {
        return features;
    }

    public void setFeatures(Map<String, Integer> features) {
        this.features = features;
    }
}