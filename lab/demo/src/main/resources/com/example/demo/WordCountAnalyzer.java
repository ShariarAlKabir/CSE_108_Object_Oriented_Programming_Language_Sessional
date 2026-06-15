package com.example.fxpractice;
import java.io.*;
import java.util.*;

public class WordCountAnalyzer {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the path to the text file: ");
        String filePath = scanner.nextLine();

        try {
            Map<String, Integer> wordCountMap = countWords(filePath);
            printWordCountPairs(wordCountMap);
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
            e.printStackTrace();
        }
    }

    public static Map<String, Integer> countWords(String filePath) throws IOException {
        Map<String, Integer> wordCountMap = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] words = line.split("\\s+");
                for (String word : words) {
                    word = word.toLowerCase().replaceAll("[^a-zA-Z0-9']", ""); // Remove non-alphabetic characters
                    if (!word.isEmpty()) {
                        wordCountMap.merge(word, 1, Integer::sum);
                    }
                }
            }
        }

        return wordCountMap;
    }

    public static void printWordCountPairs(Map<String, Integer> wordCountMap) {
        for (Map.Entry<String, Integer> entry : wordCountMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
