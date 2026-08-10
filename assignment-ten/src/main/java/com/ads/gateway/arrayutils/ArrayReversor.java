package com.ads.gateway.arrayutils;

import java.util.Arrays;

/**
 * Q2 - Flattens a 2-D nested array (via the remote ArrayFlattenerService)
 * and returns the result reversed.
 */
public class ArrayReversor {

    private final ArrayFlattenerService arrayFlattenerService;

    /** Constructor injection - this is the seam the mock is supplied through. */
    public ArrayReversor(ArrayFlattenerService arrayFlattenerService) {
        this.arrayFlattenerService = arrayFlattenerService;
    }

    /**
     * Flattens then reverses the given 2-D nested array.
     *
     * The flattening is always delegated to the service, including for a null
     * input, so the collaboration can be verified in every test-case.
     *
     * @param nestedArray the 2-D input, may be null
     * @return a new flattened-and-reversed 1-D array
     */
    public int[] reverseArray(int[][] nestedArray) {
        int[] flattened = arrayFlattenerService.flattenArray(nestedArray);

        if (flattened == null) {
            return new int[0];
        }

        int[] reversed = new int[flattened.length];
        for (int i = 0; i < flattened.length; i++) {
            reversed[i] = flattened[flattened.length - 1 - i];
        }
        return reversed;
    }

    public static void main(String[] args) {
        // ArrayFlattener stands in for the remote service when running locally.
        ArrayReversor arrayReversor = new ArrayReversor(new ArrayFlattener());

        int[][] input = { {1, 3}, {0}, {4, 5, 9} };
        System.out.println("===== ArrayReversor =====");
        System.out.println("Input : " + Arrays.deepToString(input));
        System.out.println("Output: " + Arrays.toString(arrayReversor.reverseArray(input)));

        System.out.println("\nInput : null");
        System.out.println("Output: " + Arrays.toString(arrayReversor.reverseArray(null)));
    }
}