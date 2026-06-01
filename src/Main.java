import java.io.*;
import java.util.*;


public class Main {

    public static void main(String[] args) {
            String filePath = "sample.txt";

        Map<String, HashSet<Integer>> wordLines = new HashMap<>();
        Map<String, Integer> wordCounts = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 1;

            while ((line = br.readLine()) != null) {

                String cleanLine = line.toLowerCase().replaceAll("[^a-z0-9\\s]", "");


                String[] words = cleanLine.split("\\s+");

                for (String word : words) {
                    if (word.isEmpty()) continue;


                    if (!wordCounts.containsKey(word)) {
                        wordCounts.put(word, 1);
                    } else {
                        wordCounts.put(word, wordCounts.get(word) + 1);
                    }


                    if (!wordLines.containsKey(word)) {
                        wordLines.put(word, new HashSet<>());
                    }
                    wordLines.get(word).add(lineNumber);
                }

                lineNumber++;
            }


            System.out.println("\n===== DOCUMENT WORD DICTIONARY =====");
            for (String word : wordCounts.keySet()) {
                int count = wordCounts.get(word);
                HashSet<Integer> lines = wordLines.get(word);

                System.out.println("Word: '" + word + "' -> Frequency: " + count + ", Lines: " + lines);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }


    }

    public static void write(String filePath){

        try{
            BufferedWriter bw = new BufferedWriter(new FileWriter(filePath));
            bw.write("The quick brown fox jumps over the lazy dog.\n" +
                    "The dog did not mind, because the dog was sleeping.\n" +
                    "\n" +
                    "Foxes are quick, but are they quicker than a dog?\n" +
                    "Hello world! Welcome to the Java dictionary program.\n" +
                    "This is a test. Just a test!");
            bw.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}