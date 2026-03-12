import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DataLoader {
    private String filePath;

    public DataLoader(String filePath) {
        this.filePath = filePath;
    }

    public List<Email> loadEmails() {
        List<Email> emails = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                if (isHeader) {
                    isHeader = false; // Skip header
                    continue;
                }

                String[] parts = line.split(",", 2); // text,label
                if (parts.length < 2) continue;

                String emailText = parts[0].trim();
                boolean isSpam = parts[1].trim().equals("1");

                emails.add(new Email(emailText, isSpam));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return emails;
    }
}