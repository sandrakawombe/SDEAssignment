package com.ads.gateway.arrayutils;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/** Test-case 2: the input is null. */
class ArrayFlattenerNullInputTest {

    private ArrayFlattener arrayFlattener;

    @BeforeEach
    void setUp() {
        arrayFlattener = new ArrayFlattener();
    }

    @Test
    @DisplayName("flattenArray(null) returns an empty array, not null")
    void flattenArray_withNullInput_returnsEmptyArray() {
        int[] actual = arrayFlattener.flattenArray(null);

        assertNotNull(actual, "A null input should yield an empty array, never null");
        assertEquals(0, actual.length);
    }
}