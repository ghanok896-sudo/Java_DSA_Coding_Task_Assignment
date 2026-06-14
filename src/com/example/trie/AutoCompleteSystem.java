package com.example.trie;

import java.util.Scanner;

public class AutoCompleteSystem {
	
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        Trie trie = new Trie();

	        // Dictionary input
	        System.out.print("Enter number of dictionary words: ");
	        int n = sc.nextInt();

	        System.out.println("Enter dictionary words:");

	        for (int i = 0; i < n; i++) {

	            String word = sc.next().toLowerCase();

	            trie.insert(word);
	        }

	        // Query input
	        System.out.print("Enter number of queries: ");
	        int q = sc.nextInt();

	        for (int i = 1; i <= q; i++) {

	            System.out.print("\nEnter query prefix: ");

	            String query = sc.next().toLowerCase();

	            System.out.println("Suggestions:");

	            trie.printSuggestions(query);
	        }

	        sc.close();
	    }
}
