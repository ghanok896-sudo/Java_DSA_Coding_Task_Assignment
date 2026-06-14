package com.example.atomos;


	import java.util.*;

	public class AtomCounter {

	    public static String countOfAtoms(String formula) {

	        // Stack to handle nested parentheses
	        Stack<HashMap<String, Integer>> stack = new Stack<>();

	        // Current level map
	        HashMap<String, Integer> currentMap = new HashMap<>();

	        int i = 0;
	        int n = formula.length();

	        while (i < n) {    //H2O  i  

	            char ch = formula.charAt(i);

	            // Opening bracket
	            if (ch == '(') {

	                System.out.println("Found '(' → Push current map into stack");

	                stack.push(currentMap);
	                currentMap = new HashMap<>();
	                i++;
	            }

	            // Closing bracket
	            else if (ch == ')') {

	                i++;

	                // Read multiplier after ')'
	                int multiplier = 0;

	                while (i < n && Character.isDigit(formula.charAt(i))) {
	                    multiplier = multiplier * 10 + (formula.charAt(i) - '0');
	                    i++;
	                }

	                if (multiplier == 0)
	                    multiplier = 1;

	                System.out.println("Found ')' with multiplier = " + multiplier);

	                // Multiply current map values
	                HashMap<String, Integer> tempMap = currentMap;
	                currentMap = stack.pop();

	                for (String atom : tempMap.keySet()) {

	                    int value = tempMap.get(atom) * multiplier;

	                    currentMap.put(atom,
	                            currentMap.getOrDefault(atom, 0) + value);
	                }
	            }

	            // Atom parsing
	            else {

	                StringBuilder atom = new StringBuilder();

	                // First uppercase letter
	                atom.append(formula.charAt(i));
	                i++;

	                // Remaining lowercase letters
	                while (i < n && Character.isLowerCase(formula.charAt(i))) {
	                    atom.append(formula.charAt(i));
	                    i++;
	                }

	                // Read count
	                int count = 0;

	                while (i < n && Character.isDigit(formula.charAt(i))) {
	                    count = count * 10 + (formula.charAt(i) - '0');
	                    i++;
	                }

	                if (count == 0)
	                    count = 1;

	                String atomName = atom.toString();

	                System.out.println("Atom Found: " + atomName +
	                        " Count: " + count);

	                currentMap.put(atomName,
	                        currentMap.getOrDefault(atomName, 0) + count);
	            }
	        }

	        // Sort atoms alphabetically
	        TreeMap<String, Integer> sortedMap = new TreeMap<>(currentMap);

	        // Build final answer
	        StringBuilder result = new StringBuilder();

	        for (String atom : sortedMap.keySet()) {

	            result.append(atom);

	            int count = sortedMap.get(atom);

	            if (count > 1)
	                result.append(count);
	        }

	        return result.toString();
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter chemical formula: ");
	        String formula = sc.nextLine();

	        System.out.println("\nProcessing Formula...\n");

	        String answer = countOfAtoms(formula);

	        System.out.println("\nFinal Atom Count:");
	        System.out.println(answer);

	        sc.close();
	    }
	}


