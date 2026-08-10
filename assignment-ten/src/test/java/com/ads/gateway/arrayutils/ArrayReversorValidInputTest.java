package com.ads.gateway.arrayutils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

/** Test-case 1: the input is a legit 2-D nested array. */
@ExtendWith(MockitoExtension.class)
class ArrayReversorValidInputTest {

    @Mock
    private ArrayFlattenerService arrayFlattenerService;   // the mocked remote service

    @InjectMocks
    private ArrayReversor arrayReversor;                   // mock injected via constructor

    @Test
    @DisplayName("reverseArray([[1,3],[0],[4,5,9]]) returns [9,5,4,0,3,1]")
    void reverseArray_withLegitNestedArray_returnsReversedFlattenedArray() {
        int[][] input = { {1, 3}, {0}, {4, 5, 9} };

        // Arrange: tell the mock what the remote service would have returned.
        when(arrayFlattenerService.flattenArray(input))
                .thenReturn(new int[] { 1, 3, 0, 4, 5, 9 });

        // Act
        int[] actual = arrayReversor.reverseArray(input);

        // Assert the result
        assertArrayEquals(new int[] { 9, 5, 4, 0, 3, 1 }, actual);

        // Assert the service was genuinely invoked, exactly once, with our input
        verify(arrayFlattenerService, times(1)).flattenArray(input);
        verifyNoMoreInteractions(arrayFlattenerService);
    }
}