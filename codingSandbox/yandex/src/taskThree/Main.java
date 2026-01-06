package taskThree;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        Main main = new Main();
        main.start();
    }

    public void start() {
        int n = Integer.parseInt(getUserInput());
        String[] words = getUserInput().split("\s");
        int count = count(words);
        System.out.println(count);
    }

    public String getUserInput() {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String inputLine = null;
        try {
            inputLine = reader.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return inputLine;
    }

    private int count(String[] words) {
        TreeSet<String> wordTreeSet = new TreeSet<>();
        wordTreeSet.add(words[0]);
        int count = words[0].length();
        for (int i = 1; i < words.length; i++) {
            if (wordTreeSet.add(words[i])) {
                count += words[i].length();
            } else {
                String similarWord = wordTreeSet.lower(words[i]);
                if (similarWord == null) {
                    similarWord = wordTreeSet.higher(words[i]);
                }
                count += lengthOfSimilarity(words[i], similarWord) + 1;
            }
        }
        return count;
    }

    private int lengthOfSimilarity(String word1, String word2) {
        int minLength = Math.min(word1.length(), word2.length());
        for (int i = 0; i < minLength; i++) {
            if (word1.charAt(i) != word2.charAt(i)) return i;
        }
        return minLength;
    }
}
