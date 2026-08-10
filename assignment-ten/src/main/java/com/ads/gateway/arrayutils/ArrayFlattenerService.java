package com.ads.gateway.arrayutils;

/**
 * Q2 - The remote (and/or unavailable) flattening service.
 *
 * ArrayReversor depends on this interface rather than a concrete class, which
 * is what makes it possible to substitute a Mockito mock during unit testing.
 */
public interface ArrayFlattenerService {

    int[] flattenArray(int[][] nestedArray);
}