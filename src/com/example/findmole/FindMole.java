package com.example.findmole;

	import java.util.Scanner;

	public class FindMole {

	    // Function to find the mole
	    public static int findMole(int n, int[][] trust) {

	        // Arrays to store in-degree and out-degree
	        int[] indegree = new int[n + 1];
	        int[] outdegree = new int[n + 1];

	        // Process trust relationships
	        for (int i = 0; i < trust.length; i++) {

	            int a = trust[i][0]; // person who trusts
	            int b = trust[i][1]; // trusted person

	            outdegree[a]++;
	            indegree[b]++;
	        }

	        // Display in-degree and out-degree
	        System.out.println("\nAgent Details:");
	        for (int i = 1; i <= n; i++) {
	            System.out.println("Agent " + i +
	                    " -> In-degree: " + indegree[i] +
	                    ", Out-degree: " + outdegree[i]);
	        }

	        // Find the mole
	        for (int i = 1; i <= n; i++) {

	            // Mole trusts nobody and everyone trusts mole
	            if (indegree[i] == n - 1 && outdegree[i] == 0) {
	                return i;
	            }
	        }

	        return -1;
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        // Input number of agents
	        System.out.print("Enter number of agents: ");
	        int n = sc.nextInt();

	        // Input number of trust relations
	        System.out.print("Enter number of trust relationships: ");
	        int m = sc.nextInt();

	        int[][] trust = new int[m][2];

	        // Input trust pairs
	        System.out.println("\nEnter trust relationships:");
	        System.out.println("(Example: 1 3 means Agent 1 trusts Agent 3)");

	        for (int i = 0; i < m; i++) {

	            System.out.print("Relationship " + (i + 1) + ": ");

	            trust[i][0] = sc.nextInt();
	            trust[i][1] = sc.nextInt();
	        }

	        // Find mole
	        int mole = findMole(n, trust);

	        // Output result
	        System.out.println("\nResult:");

	        if (mole == -1) {
	            System.out.println("No mole found.");
	            System.out.println("Output: -1");
	        } else {
	            System.out.println("Mole (Spy) is Agent: " + mole);
	        }

	        sc.close();
	    }
	}


