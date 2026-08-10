package com.ads.gateway.arrayutils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

/** Test-case 2: the input is null. */
@ExtendWith(MockitoExtension.class)
class ArrayReversorNullInputTest {

    @Mock
    private ArrayFlattenerService arrayFlattenerService;

    @InjectMocks
    private ArrayReversor arrayReversor;

    @Test
    @DisplayName("reverseArray(null) returns an empty array and still calls the service")
    void reverseArray_withNullInput_returnsEmptyArrayAndInvokesService() {
        when(arrayFlattenerService.flattenArray((int[][]) null))
                .thenReturn(new int[0]);

        int[] actual = arrayReversor.reverseArray(null);

        assertNotNull(actual, "A null input should yield an empty array, never null");
        assertEquals(0, actual.length);

        // The service must be invoked even for a null input - not by-passed.
        verify(arrayFlattenerService, times(1)).flattenArray((int[][]) null);
        verifyNoMoreInteractions(arrayFlattenerService);
    }
}