
import java.io.*;
import java.util.*;

public class smartfile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, Integer> frequency = new HashMap<>();

        int totalWords = 0;

        System.out.println("==========================================");
        System.out.println("       SMART FILE ANALYZER SYSTEM");
        System.out.println("==========================================");

        try {
            File file = new File("input.txt");

            Scanner reader = new Scanner(file);

            while (reader.hasNext()) {

                String word = reader.next().toLowerCase();

                word = word.replaceAll("[^a-z0-9]", "");

                if (!word.isEmpty()) {
                    frequency.put(word,
                        frequency.getOrDefault(word, 0) + 1);

                    totalWords++;
                }
            }

            reader.close();

            TreeMap<String, Integer> sorted =
                new TreeMap<>(frequency);

            String topWord = "";
            int highest = 0;

            for (String word : sorted.keySet()) {

                if (sorted.get(word) > highest) {
                    highest = sorted.get(word);
                    topWord = word;
                }
            }

            System.out.println("\n========== WORD FREQUENCY REPORT ==========");

            System.out.printf("%-20s %s%n", "WORD", "COUNT");
            System.out.println("------------------------------------------");

            for (String word : sorted.keySet()) {
                System.out.printf("%-20s %d%n",
                    word, sorted.get(word));
            }

            System.out.println("------------------------------------------");
            System.out.println("Total Words    : " + totalWords);
            System.out.println("Unique Words   : " + frequency.size());
            System.out.println("Most Used Word : " + topWord);
            System.out.println("Frequency      : " + highest);

            FileWriter writer = new FileWriter("output.txt");

            writer.write("====================================\n");
            writer.write("       SMART FILE ANALYZER REPORT\n");
            writer.write("====================================\n\n");

            writer.write(String.format("%-20s %s%n",
                "WORD", "COUNT"));

            writer.write("------------------------------------\n");

            for (String word : sorted.keySet()) {
                writer.write(String.format("%-20s %d%n",
                    word, sorted.get(word)));
            }

            writer.write("\n------------------------------------\n");
            writer.write("Total Words    : " + totalWords + "\n");
            writer.write("Unique Words   : " + frequency.size() + "\n");
            writer.write("Most Used Word : " + topWord + "\n");
            writer.write("Frequency      : " + highest + "\n");

            writer.close();

            System.out.println("\nReport saved successfully!");
            System.out.println("Output File: output.txt");

        } catch (FileNotFoundException e) {

            System.out.println("Input file not found!");

        } catch (IOException e) {

            System.out.println("Error writing output file!");
        }

        System.out.println("\n==========================================");
        System.out.println("       FILE ANALYSIS COMPLETED");
        System.out.println("==========================================");

        sc.close();
    }
}
