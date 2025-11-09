/**
 * Java program to find numbers dividable by 3.
 */

package com.numbers;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating ArrayList for storing integers
        List<Integer> list = new ArrayList<>();

        // Adding 27 random numbers in range 0 - 200
        for (int index = 0; index < 27; index++) {

            list.add(new Random().nextInt(200));

        }

        // Checking if number is dividable by 3 and printing result to console
        for (int index = 0; index < list.size(); index++) {

            // Saving current number to variable
            int number = list.get(index);

            // Condition
            if (number % 3 == 0){

                // Printing result
                System.out.println(number + " is dividable by 3.");

            } else {

                // Printing result
                System.out.println(number + " is not dividable by 3.");
            }

        }
    }
}