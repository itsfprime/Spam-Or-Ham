import java.util.List;

public class Evaluator {
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";

    public double calculateAccuracy(List<Email> testData, Classifier classifier) {
        int correct = 0;
        int falsePositives = 0;
        int falseNegatives = 0;

        int count = 1;
        for (Email email : testData) {

            boolean prediction = classifier.predict(email);
            boolean actual = email.isSpam();
            boolean predictionEqualsActual = prediction == actual;

            if (predictionEqualsActual) {
                correct++;
                System.out.println(count + ": " + ANSI_GREEN + "Actual: " + (actual ? "spam" : "ham") +
                        ", Predicted: " + (prediction ? "spam" : "ham") + ANSI_RESET);
            }
            else {
                String x = count + ": " + ANSI_RED + "Actual: " + (actual ? "spam" : "ham") +
                        ", Predicted: " + (prediction ? "spam" : "ham") + ANSI_RESET;
                if (prediction) {
                    falsePositives++;
                    System.out.println(x);
                }
                else {
                    falseNegatives++;
                    System.out.println(x);
                }
            }
            count++;
        }

        double accuracy = (double) correct / testData.size();

        System.out.println("\nEvaluation Summary:");
        System.out.println("Total Emails: " + testData.size());
        System.out.println("Correct Predictions: " + correct);
        System.out.println("False Positives (ham classified as spam): " + falsePositives);
        System.out.println("False Negatives (spam classified as ham): " + falseNegatives);
        System.out.println("Accuracy: " + accuracy);

        return accuracy;
    }
}