import java.util.HashMap;
import java.util.Map;

public class FeatureExtractor {
    public static Map<String, Integer> extractFeatures(String text) {
        Map<String, Integer> features = new HashMap<>();
        // Regex : Match a single character that is not a-z or 0-9
        text = text.toLowerCase().replaceAll("[^a-z0-9\\s]", "");   // Delete said characters
        String[] words = text.split("\\s+");    //Regex for whitespace characters
        for (String word : words) {
            if (!word.isEmpty()) {
                features.put(word, features.getOrDefault(word, 0) + 1);
            }
        }
        return features;
    }
}