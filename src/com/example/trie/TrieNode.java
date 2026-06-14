package com.example.trie;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class TrieNode {

    TrieNode[] children = new TrieNode[26];
    boolean isEndOfWord;
}

class Trie {

    private TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    // Insert word into Trie
    public void insert(String word) {

        TrieNode current = root;

        for (char ch : word.toCharArray()) {

            int index = ch - 'a';

            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            current = current.children[index];
        }

        current.isEndOfWord = true;
    }

    // Search node for prefix
    private TrieNode searchPrefix(String prefix) {

        TrieNode current = root;

        for (char ch : prefix.toCharArray()) {

            int index = ch - 'a';

            if (current.children[index] == null) {
                return null;
            }

            current = current.children[index];
        }

        return current;
    }

    // Print all suggestions
    public void printSuggestions(String prefix) {

        TrieNode node = searchPrefix(prefix);

        // No suggestions found
        if (node == null) {

            System.out.println("No suggestions");

            // Add new word into dictionary
            insert(prefix);

            return;
        }

        List<String> suggestions = new ArrayList<>();

        collectWords(node, prefix, suggestions);

        Collections.sort(suggestions);

        for (String word : suggestions) {
            System.out.println(word);
        }
    }

    // Recursive function to collect words
    private void collectWords(TrieNode node,
                              String word,
                              List<String> suggestions) {

        if (node.isEndOfWord) {
            suggestions.add(word);
        }

        for (char ch = 'a'; ch <= 'z'; ch++) {

            int index = ch - 'a';

            if (node.children[index] != null) {

                collectWords(node.children[index],
                             word + ch,
                             suggestions);
            }
        }
    }
}




