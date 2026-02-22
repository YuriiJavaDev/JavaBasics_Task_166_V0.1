package com.yurii.pavlenko;

/**
 * Simulates a data conversion error during player registration.
 */
public class Solution {
    public static void main(String[] args) {
        // Simulated invalid user input
        String playerAgeInput = "abc";

        // Attempting to convert string "abc" to an integer
        // This will result in a NumberFormatException
        int parsedAge = Integer.parseInt(playerAgeInput);

        // This line will never be reached due to the exception
        System.out.println("Parsed Player Age: " + parsedAge);
    }
}