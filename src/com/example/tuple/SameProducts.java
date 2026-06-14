package com.example.tuple;

	import java.util.HashMap;
	 
	public class SameProducts {
	 
	    public static int tupleSameProduct(int[] nums) {
	 
	        HashMap<Integer, Integer> map = new HashMap<>();
	 
	        int n = nums.length;
	 
	        // Generate all pairs and store product frequency
	        for (int i = 0; i < n; i++) {
	                                                // 2,3,4,6
	            for (int j = i + 1; j < n; j++) {
	 
	                int product = nums[i] * nums[j];  //[2*3=6]
	                                                  //[2*4=8]
	                                                  //[3*
	                                                    
	                
	                
	 
	                // Debug statement
	                System.out.println(nums[i] + " * " + nums[j] + " = " + product);
	 
	                map.put(product, map.getOrDefault(product, 0) + 1);
	            }
	        }
	 
	        System.out.println("\nProduct Frequencies:");
	        System.out.println(map);
	 
	        int count = 0;
	 
	        // Calculate tuples
	        for (int freq : map.values()) {
	 
	            if (freq > 1) {
	 
	                int tuples = (freq * (freq - 1) / 2) * 8;
	 
	                count += tuples;
	            }
	        }              
	        return count;
	    }
	 
	    public static void main(String[] args) {
	 
	        // Test Case 1
	        int[] nums1 = {2, 3, 4, 6};
	 
	        System.out.println("===== TEST CASE 1 =====");
	 
	        int result1 = tupleSameProduct(nums1);
	 
	        System.out.println("Total Tuples: " + result1);
	 
	        // Test Case 2
	        int[] nums2 = {1, 2, 4, 5, 10};
	 
	        System.out.println("\n===== TEST CASE 2 =====");
	 
	        int result2 = tupleSameProduct(nums2);
	 
	        System.out.println("Total Tuples: " + result2);
	 
	        // Test Case 3
	        int[] nums3 = {2, 3, 4, 6, 8, 12};
	 
	        System.out.println("\n===== TEST CASE 3 =====");
	 
	        int result3 = tupleSameProduct(nums3);
	 
	        System.out.println("Total Tuples: " + result3);
	    }
	}
	 


