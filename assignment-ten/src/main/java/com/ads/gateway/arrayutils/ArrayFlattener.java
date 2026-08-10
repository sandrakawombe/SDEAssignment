package com.ads.gateway.arrayutils;

import java.util.Arrays;

/**
 * Q1 - Flattens a 2-D nested array into a 1-D array.
 *
 * Also implements ArrayFlattenerService (Q2) so it can stand in for the
 * remote service when the application is run from the command line.
 */
public class ArrayFlattener implements ArrayFlattenerService {

    /**
     * Flattens a 2-D nested array.
     *
     * @param nestedArray the 2-D input, may be null
     * @return a new flattened 1-D array; an empty array when the input is null
     */
    @Override
    public int[] flattenArray(int[][] nestedArray) {
        if (nestedArray == null) {
            return new int[0];
        }

        // First pass: work out how big the flattened array needs to be.
        int totalLength = 0;
        for (int[] row : nestedArray) {
            if (row != null) {
                totalLength += row.length;
            }
        }

        // Second pass: copy every element across.
        int[] flattened = new int[totalLength];
        int index = 0;
        for (int[] row : nestedArray) {
            if (row == null) {
                continue;
            }
            for (int value : row) {
                flattened[index++] = value;
            }
        }
        return flattened;
    }

    public static void main(String[] args) {
        ArrayFlattener arrayFlattener = new ArrayFlattener();

        int[][] input = { {1, 3}, {0}, {4, 5, 9} };
        System.out.println("===== ArrayFlattener =====");
        System.out.println("Input : " + Arrays.deepToString(input));
        System.out.println("Output: " + Arrays.toString(arrayFlattener.flattenArray(input)));

        System.out.println("\nInput : null");
        System.out.println("Output: " + Arrays.toString(arrayFlattener.flattenArray(null)));
    }
}