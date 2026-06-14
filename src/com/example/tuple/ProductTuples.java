package com.example.tuple;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;


public class ProductTuples {

    public static int tupleSameProduct(int[] arr) {

        // Store product and list of pairs
        HashMap<Integer, ArrayList<String>> map = new HashMap<>();

        int n = arr.length;

        // Generate all pairs
        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                int product = arr[i] * arr[j];

                // Create list if product not present
                map.putIfAbsent(product, new ArrayList<>());

                // Store pair as string
                map.get(product).add(arr[i] + "," + arr[j]);
            }
        }

        int result = 0;

        // Check products having more than one pair
        for (int product : map.keySet()) {

            ArrayList<String> pairs = map.get(product);

            if (pairs.size() > 1) {

                System.out.println("\nProduct = " + product);

                // Compare every pair combination
                for (int i = 0; i < pairs.size(); i++) {

                    for (int j = i + 1; j < pairs.size(); j++) {

                        String[] p1 = pairs.get(i).split(",");
                        String[] p2 = pairs.get(j).split(",");

                        int a = Integer.parseInt(p1[0]);
                        int b = Integer.parseInt(p1[1]);

                        int c = Integer.parseInt(p2[0]);
                        int d = Integer.parseInt(p2[1]);

                        // Print all 8 tuples
                        System.out.println("(" + a + "," + b + "," + c + "," + d + ")");
                        System.out.println("(" + a + "," + b + "," + d + "," + c + ")");
                        System.out.println("(" + b + "," + a + "," + c + "," + d + ")");
                        System.out.println("(" + b + "," + a + "," + d + "," + c + ")");
                        System.out.println("(" + c + "," + d + "," + a + "," + b + ")");
                        System.out.println("(" + d + "," + c + "," + a + "," + b + ")");
                        System.out.println("(" + c + "," + d + "," + b + "," + a + ")");
                        System.out.println("(" + d + "," + c + "," + b + "," + a + ")");

                        result += 8;
                    }
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input size
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Input array
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Function call
        int answer = tupleSameProduct(arr);

        // Final output
        System.out.println("\nNumber of tuples: " + answer);

        sc.close();
    }
}