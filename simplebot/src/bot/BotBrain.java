package bot;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;

public class BotBrain {

    static Map<String, String> bot = new HashMap<>();

    static {
        loadFAQ();
    }

    public static String getResponse(String userInput) {

        String input = cleanInput(userInput);

        int maxScore = 0;
        String bestAnswer = "Sorry, I didn't understand that.";

        String[] inputWords = input.split(" ");

        for (String question : bot.keySet()) {

            String[] questionWords = question.split(" ");
            int score = 0;

            for (String iw : inputWords) {
                for (String qw : questionWords) {
                    if (iw.equals(qw)) {
                        score++;
                    }
                }
            }

            if (score > maxScore) {
                maxScore = score;
                bestAnswer = bot.get(question);
            }
        }

        return bestAnswer;
    }

    static String cleanInput(String input) {
        return input.toLowerCase().replaceAll("[^a-z ]", "").trim();
    }

    static void loadFAQ() {
        try (BufferedReader br =
             new BufferedReader(new FileReader("bot/faq.txt"))) {

            String line;
            while ((line = br.readLine()) != null) {

                if (!line.contains("=")) continue;

                String[] data = line.split("=", 2);
                bot.put(data[0].toLowerCase().trim(), data[1].trim());
            }

        } catch (Exception e) {
            System.out.println("FAQ file not found!");
        }
    }
}
