import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        while(true){
            System.out.println("To run the model, press enter. To end task, enter any key");
            if(!reader.nextLine().equals("")) break;
            runModel();
        }
        reader.close();
    }

    public static void runModel(){
        DataLoader loader = new DataLoader("src/spam_or_not_spam.csv");
        List<Email> emails = loader.loadEmails();

        // Shuffle before splitting
        Collections.shuffle(emails);

        // Feature extraction
        for (Email email : emails) {
            email.setFeatures(FeatureExtractor.extractFeatures(email.getText()));
        }

        // Split 80/20 for train/test
        int splitIndex = (int) (emails.size() * 0.8);
        List<Email> trainingData = emails.subList(0, splitIndex);
        List<Email> testData = emails.subList(splitIndex, emails.size());

        Classifier classifier = new Classifier(trainingData);

        Evaluator evaluator = new Evaluator();
        evaluator.calculateAccuracy(testData, classifier);
    }
}