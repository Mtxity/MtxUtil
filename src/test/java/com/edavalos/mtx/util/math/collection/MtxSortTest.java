package com.edavalos.mtx.util.math.collection;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MtxSortTest {
    private static final int PARALLEL_SIZE = 20_000;

    // ---------------------------------------------------------
    // int[] tests
    // ---------------------------------------------------------

    @Test
    void sortIntArray() {
        int[] values = {5, 2, 8, 1, 9, 3};

        MtxSort.sort(values);

        assertArrayEquals(
                new int[]{1, 2, 3, 5, 8, 9},
                values
        );
    }

    @Test
    void sortEmptyIntArray() {
        int[] values = {};

        MtxSort.sort(values);

        assertArrayEquals(new int[]{}, values);
    }

    @Test
    void sortSingleElementIntArray() {
        int[] values = {42};

        MtxSort.sort(values);

        assertArrayEquals(new int[]{42}, values);
    }

    @Test
    void sortAlreadySortedIntArray() {
        int[] values = {1, 2, 3, 4, 5};

        MtxSort.sort(values);

        assertArrayEquals(
                new int[]{1, 2, 3, 4, 5},
                values
        );
    }

    @Test
    void sortReverseSortedIntArray() {
        int[] values = {9, 7, 5, 3, 1};

        MtxSort.sort(values);

        assertArrayEquals(
                new int[]{1, 3, 5, 7, 9},
                values
        );
    }

    @Test
    void sortIntArrayWithDuplicates() {
        int[] values = {4, 2, 4, 1, 2, 4, 1};

        MtxSort.sort(values);

        assertArrayEquals(
                new int[]{1, 1, 2, 2, 4, 4, 4},
                values
        );
    }

    @Test
    void sortIntArrayWithNegativeNumbers() {
        int[] values = {0, -5, 10, -20, 5, -1};

        MtxSort.sort(values);

        assertArrayEquals(
                new int[]{-20, -5, -1, 0, 5, 10},
                values
        );
    }

    @Test
    void sortIntArrayWithIntegerBoundaries() {
        int[] values = {
                Integer.MAX_VALUE,
                0,
                Integer.MIN_VALUE,
                -1,
                1
        };

        MtxSort.sort(values);

        assertArrayEquals(
                new int[]{
                        Integer.MIN_VALUE,
                        -1,
                        0,
                        1,
                        Integer.MAX_VALUE
                },
                values
        );
    }

    // ---------------------------------------------------------
    // char[] tests
    // ---------------------------------------------------------

    @Test
    void sortCharArray() {
        char[] values = {'z', 'A', '\u0000', 'a', '\uffff', '0'};

        MtxSort.sort(values);

        assertArrayEquals(new char[]{'\u0000', '0', 'A', 'a', 'z', '\uffff'}, values);
    }

    @Test
    void sortEmptyCharArray() {
        char[] values = {};

        MtxSort.sort(values);

        assertArrayEquals(new char[]{}, values);
    }

    @Test
    void sortSingleElementCharArray() {
        char[] values = {'x'};

        MtxSort.sort(values);

        assertArrayEquals(new char[]{'x'}, values);
    }

    @Test
    void sortCharArrayWithDuplicates() {
        char[] values = {'b', 'a', 'b', 'A', 'a'};

        MtxSort.sort(values);

        assertArrayEquals(new char[]{'A', 'a', 'a', 'b', 'b'}, values);
    }

    // ---------------------------------------------------------
    // double[] tests
    // ---------------------------------------------------------

    @Test
    void sortDoubleArray() {
        double[] values = {5.5, 2.2, 8.8, 1.1, 9.9};

        MtxSort.sort(values);

        assertArrayEquals(
                new double[]{1.1, 2.2, 5.5, 8.8, 9.9},
                values
        );
    }

    @Test
    void sortEmptyDoubleArray() {
        double[] values = {};

        MtxSort.sort(values);

        assertArrayEquals(new double[]{}, values);
    }

    @Test
    void sortSingleElementDoubleArray() {
        double[] values = {42.5};

        MtxSort.sort(values);

        assertArrayEquals(new double[]{42.5}, values);
    }

    @Test
    void sortDoubleArrayWithDuplicates() {
        double[] values = {3.5, 1.5, 3.5, 2.5, 1.5};

        MtxSort.sort(values);

        assertArrayEquals(
                new double[]{1.5, 1.5, 2.5, 3.5, 3.5},
                values
        );
    }

    @Test
    void sortDoubleArrayWithNegativeNumbers() {
        double[] values = {0.0, -5.5, 10.5, -20.5, 5.5};

        MtxSort.sort(values);

        assertArrayEquals(
                new double[]{-20.5, -5.5, 0.0, 5.5, 10.5},
                values
        );
    }

    @Test
    void sortDoubleArrayWithSpecialValues() {
        double[] values = {
                Double.NaN,
                Double.POSITIVE_INFINITY,
                0.0,
                -0.0,
                Double.NEGATIVE_INFINITY,
                5.0,
                -5.0
        };

        MtxSort.sort(values);

        assertArrayEquals(
                new double[]{
                        Double.NEGATIVE_INFINITY,
                        -5.0,
                        -0.0,
                        0.0,
                        5.0,
                        Double.POSITIVE_INFINITY,
                        Double.NaN
                },
                values
        );
    }

    // ---------------------------------------------------------
    // Generic array tests
    // ---------------------------------------------------------

    @Test
    void sortStringArray() {
        String[] values = {
                "Charlie",
                "Alice",
                "Bob"
        };

        MtxSort.sort(values, Comparator.naturalOrder());

        assertArrayEquals(
                new String[]{"Alice", "Bob", "Charlie"},
                values
        );
    }

    @Test
    void sortStringArrayInReverseOrder() {
        String[] values = {
                "Alice",
                "Bob",
                "Charlie"
        };

        MtxSort.sort(values, Comparator.reverseOrder());

        assertArrayEquals(
                new String[]{"Charlie", "Bob", "Alice"},
                values
        );
    }

    @Test
    void sortEmptyObjectArray() {
        String[] values = {};

        MtxSort.sort(values, Comparator.naturalOrder());

        assertArrayEquals(new String[]{}, values);
    }

    @Test
    void sortSingleElementObjectArray() {
        String[] values = {"Alice"};

        MtxSort.sort(values, Comparator.naturalOrder());

        assertArrayEquals(new String[]{"Alice"}, values);
    }

    @Test
    void sortObjectArrayWithDuplicates() {
        Integer[] values = {5, 2, 5, 1, 2, 5};

        MtxSort.sort(values, Comparator.naturalOrder());

        assertArrayEquals(
                new Integer[]{1, 2, 2, 5, 5, 5},
                values
        );
    }

    @Test
    void sortObjectArrayUsingCustomComparator() {
        String[] values = {
                "apple",
                "Banana",
                "cherry",
                "Apricot"
        };

        MtxSort.sort(
                values,
                String.CASE_INSENSITIVE_ORDER
        );

        assertArrayEquals(
                new String[]{
                        "apple",
                        "Apricot",
                        "Banana",
                        "cherry"
                },
                values
        );
    }

    @Test
    void sortObjectArrayIsStable() {
        Item[] values = {
                new Item(2, "A"),
                new Item(1, "B"),
                new Item(2, "C"),
                new Item(1, "D"),
                new Item(2, "E")
        };

        MtxSort.sort(
                values,
                Comparator.comparingInt(item -> item.key)
        );

        assertArrayEquals(
                new String[]{"B", "D", "A", "C", "E"},
                Arrays.stream(values)
                        .map(item -> item.name)
                        .toArray(String[]::new)
        );
    }

    // ---------------------------------------------------------
    // Parallel sorting tests
    // ---------------------------------------------------------

    // @TODO: Add very large size test to properly test multithreaded sorting

    @Test
    void sortLargeIntArrayInParallel() {
        int[] values = randomInts(PARALLEL_SIZE);
        int[] expected = values.clone();

        Arrays.sort(expected);
        MtxSort.sort(values);

        assertArrayEquals(expected, values);
    }

    @Test
    void sortLargeCharArrayInParallel() {
        Random random = new Random(12345);
        char[] values = new char[PARALLEL_SIZE];
        for (int i = 0; i < values.length; i++) {
            values[i] = (char) random.nextInt(Character.MAX_VALUE + 1);
        }
        char[] expected = values.clone();

        Arrays.sort(expected);
        MtxSort.sort(values);

        assertArrayEquals(expected, values);
    }

    @Test
    void sortLargeDoubleArrayInParallel() {
        double[] values = randomDoubles(PARALLEL_SIZE);
        double[] expected = values.clone();

        Arrays.sort(expected);
        MtxSort.sort(values);

        assertArrayEquals(expected, values);
    }

    @Test
    void sortLargeObjectArrayInParallel() {
        Integer[] values = randomIntegers(PARALLEL_SIZE);
        Integer[] expected = values.clone();

        Arrays.sort(expected);
        MtxSort.sort(values, Comparator.naturalOrder());

        assertArrayEquals(expected, values);
    }

    @Test
    void parallelSortMaintainsStability() {
        Item[] values = new Item[PARALLEL_SIZE];

        // Reverse the original sequence.
        for (int i = 0; i < values.length; i++) {
            values[i] = new Item(
                    i % 10,
                    String.valueOf(values.length - i)
            );
        }

        // Store original positions for stability verification.
        Item[] original = values.clone();

        MtxSort.sort(
                values,
                Comparator.comparingInt(item -> item.key)
        );

        for (int i = 1; i < values.length; i++) {
            assertTrue(values[i - 1].key <= values[i].key);
        }

        // Verify relative order of equal keys.
        for (int key = 0; key < 10; key++) {
            int previousPosition = -1;

            for (Item item : values) {
                if (item.key == key) {
                    int originalPosition = -1;

                    for (int j = 0; j < original.length; j++) {
                        if (original[j] == item) {
                            originalPosition = j;
                            break;
                        }
                    }

                    assertTrue(originalPosition > previousPosition);

                    previousPosition = originalPosition;
                }
            }
        }
    }

    // ---------------------------------------------------------
    // Null argument tests
    // ---------------------------------------------------------

    @Test
    void sortNullIntArrayDoesNotThrowException() {
        assertDoesNotThrow(
                () -> MtxSort.sort((int[]) null)
        );
    }

    @Test
    void sortNullCharArrayDoesNotThrowException() {
        assertDoesNotThrow(() -> MtxSort.sort((char[]) null));
    }

    @Test
    void sortNullDoubleArrayDoesNotThrowException() {
        assertDoesNotThrow(
                () -> MtxSort.sort((double[]) null)
        );
    }

    @Test
    void sortNullObjectArrayDoesNotThrowException() {
        assertDoesNotThrow(
                () -> MtxSort.sort(
                        (String[]) null,
                        Comparator.naturalOrder()
                )
        );
    }

    @Test
    void sortWithNullComparatorDoesNotThrowException() {
        assertDoesNotThrow(
                () -> MtxSort.sort(
                        new String[]{"B", "A"},
                        null
                )
        );
    }

    // ---------------------------------------------------------
    // Random data helpers
    // ---------------------------------------------------------

    private static int[] randomInts(int size) {
        Random random = new Random(12345);
        int[] values = new int[size];

        for (int i = 0; i < size; i++) {
            values[i] = random.nextInt();
        }

        return values;
    }

    private static double[] randomDoubles(int size) {
        Random random = new Random(12345);
        double[] values = new double[size];

        for (int i = 0; i < size; i++) {
            values[i] = random.nextDouble() * 100_000 - 50_000;
        }

        return values;
    }

    private static Integer[] randomIntegers(int size) {
        Random random = new Random(12345);
        Integer[] values = new Integer[size];

        for (int i = 0; i < size; i++) {
            values[i] = random.nextInt();
        }

        return values;
    }

    // ---------------------------------------------------------
    // Test model
    // ---------------------------------------------------------

    private static class Item {
        final int key;
        final String name;

        Item(int key, String name) {
            this.key = key;
            this.name = name;
        }
    }
}
