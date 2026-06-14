package com.character.deletion;	

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;

public class UniqueFrequency {

    // Function to find minimum deletions
    public static int minDeletions(String str) {

        // Step 1: Store frequency of each character
        HashMap<Character, Integer> freqMap = new HashMap<>();

        for (char ch : str.toCharArray()) {
            freqMap.put(ch, freqMap.getOrDefault(ch, 0) + 1);
        }

        // Display Frequency Count
        System.out.println("\nFrequency Count:");
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // Step 2: HashSet to store used frequencies
        HashSet<Integer> usedFreq = new HashSet<>();

        int deletions = 0;

        System.out.println("\nProcess:");

        // Step 3: Make frequencies unique
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {

            char ch = entry.getKey(); //ch
            int freq = entry.getValue();//frequency

            // Reduce frequency until unique
            while (freq > 0 && usedFreq.contains(freq)) {

                System.out.println("Frequency " + freq + " already used");

                freq--;

                deletions++;

                System.out.println("Reduce frequency of '" + ch + "' to " + freq);
                System.out.println("One deletion performed");
            }

            // Store updated frequency
            if (freq > 0) {
                usedFreq.add(freq);
            }

            // Update map with new frequency
            freqMap.put(ch, freq);
        }

        // Display final frequencies
        System.out.println("\nFinal Frequencies:");
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        return deletions;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // User input
        System.out.print("Enter the string: ");
        String str = sc.nextLine();

        // Function call
        int result = minDeletions(str);

        // Final Output
        System.out.println("\nMinimum deletions required: " + result);

        sc.close();
    }
}