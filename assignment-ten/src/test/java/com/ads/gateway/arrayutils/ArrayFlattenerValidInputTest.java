package com.ads.gateway.arrayutils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** Test-case 1: the input is a legit 2-D nested array. */
class ArrayFlattenerValidInputTest {

    private ArrayFlattener arrayFlattener;

    @BeforeEach
    void setUp() {
        arrayFlattener = new ArrayFlattener();
    }

    @Test
    @DisplayName("flattenArray([[1,3],[0],[4,5,9]]) returns [1,3,0,4,5,9]")
    void flattenArray_withLegitNestedArray_returnsFlattenedArray() {
        int[][] input = { {1, 3}, {0}, {4, 5, 9} };
        int[] expected = { 1, 3, 0, 4, 5, 9 };

        int[] actual = arrayFlattener.flattenArray(input);

        assertArrayEquals(expected, actual);
        assertEquals(6, actual.length);
    }
}