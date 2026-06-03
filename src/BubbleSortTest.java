


import org.junit.Test;

import static org.testng.internal.junit.ArrayAsserts.assertArrayEquals;


public class BubbleSortTest {

    @Test
    public void testRandomArray() {
        int[] arr = {5, 1, 9, 3, 7};
        int[] expected = {1, 3, 5, 7, 9};

        BubbleSortBasic.bubbleSort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    public void testAlreadySortedArray() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};

        BubbleSortBasic.bubbleSort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    public void testReverseSortedArray() {
        int[] arr = {9, 7, 5, 3, 1};
        int[] expected = {1, 3, 5, 7, 9};

        BubbleSortBasic.bubbleSort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    public void testIdenticalElements() {
        int[] arr = {4, 4, 4, 4, 4};
        int[] expected = {4, 4, 4, 4, 4};

        BubbleSortBasic.bubbleSort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    public void testEmptyArray() {
        int[] arr = {};
        int[] expected = {};

        BubbleSortBasic.bubbleSort(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    public void testSingleElementArray() {
        int[] arr = {42};
        int[] expected = {42};

        BubbleSortBasic.bubbleSort(arr);
        assertArrayEquals(expected, arr);
    }


    // Optimized version tests


    @Test
    public void testOptimizedAlreadySortedArrayStopsEarly() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};

        BubbleSortOptimized.bubbleSortOptimized(arr);
        assertArrayEquals(expected, arr);
    }

    @Test
    public void testOptimizedRandomArray() {
        int[] arr = {8, 2, 6, 1, 9};
        int[] expected = {1, 2, 6, 8, 9};

        BubbleSortOptimized.bubbleSortOptimized(arr);
        assertArrayEquals(expected, arr);
    }
}
