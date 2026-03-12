import java.util.List;
import java.util.Map;

public class Classifier {
    private List<Email> trainingData;

    public Classifier(List<Email> trainingData) {
        this.trainingData = trainingData;
    }

    public boolean predict(Email email) {
        Map<String, Integer> emailFeatures = FeatureExtractor.extractFeatures(email.getText());

        double nearestDistance = Double.MAX_VALUE;
        Email nearestNeighbor = null;

        for (Email trainEmail : trainingData) {
            double distance = computeDistance(emailFeatures, trainEmail.getFeatures());
            if (distance < nearestDistance) {
                nearestDistance = distance;
                nearestNeighbor = trainEmail;
            }
        }

        return nearestNeighbor != null && nearestNeighbor.isSpam();
    }


    /**
     * Calculates Euclidean Distance :
     * Smaller distance means more similar emails.
     * @param features1 feature set of the first email
     * @param features2 feature set of the second email
     * @return Euclidean distance between the two emails feature sets
     */
    private double computeDistance(Map<String, Integer> features1, Map<String, Integer> features2) {
        double sum = 0.0;
        for (String word : features1.keySet()) {
            int freq1 = features1.getOrDefault(word, 0);    //Find frequency of word in email
            int freq2 = features2.getOrDefault(word, 0);
            sum += Math.pow(freq1 - freq2, 2);      //Summate the square of their difference
        }
        for (String word : features2.keySet()) {    //Repeat to find frequency of words not found in features1
            if (!features1.containsKey(word)) {
                int freq2 = features2.get(word);
                sum += Math.pow(freq2, 2);
            }
        }
        return Math.sqrt(sum);      //Square root the sum for Euclidean Distance
    }
}