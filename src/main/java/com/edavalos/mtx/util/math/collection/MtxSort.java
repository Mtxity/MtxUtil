package com.edavalos.mtx.util.math.collection;

import java.util.Comparator;

public final class MtxSort {
    private MtxSort() { }

    /**
     * Sorts an int array in ascending order.
     */
    public static void sort(int[] values) {
        if (values == null || values.length == 0) {
            return;
        }

        sort(values.length, new IntArrayAccess(values));
    }

    /**
     * Sorts a double array in ascending order.
     */
    public static void sort(double[] values) {
        if (values == null || values.length == 0) {
            return;
        }

        sort(values.length, new DoubleArrayAccess(values));
    }

    /**
     * Sorts an object array using the specified comparator.
     */
    public static <T> void sort(T[] values, Comparator<T> comparator) {
        if (values == null || values.length == 0 || comparator == null) {
            return;
        }

        sort(values.length, new ObjectArrayAccess<>(values, comparator));
    }

    /**
     * Shared bottom-up MergeSort implementation.
     */
    private static void sort(int length, ArrayAccess access) {
        if (length < 2) {
            return;
        }

        // Allocate temporary storage
        access.initializeBuffer(length);

        // Bottom-up MergeSort
        for (int width = 1; width < length; width = (width > length / 2) ? length : width * 2) {
            for (int start = 0; start < length; start += 2 * width) {
                int mid = Math.min(start + width, length);
                int end = Math.min(start + 2 * width, length);
                merge(access, start, mid, end);
            }
            access.swapBuffers();
        }

        access.copyBackIfNecessary(length);
    }

    /**
     * Merges two sorted ranges.
     *
     * The left range is [left, mid).
     * The right range is [mid, right).
     */
    private static void merge(ArrayAccess access, int left, int mid, int right) {
        int i = left;
        int j = mid;

        for (int k = left; k < right; k++) {
            if (i >= mid) {
                access.copyFromSource(j++, k);

            } else if (j >= right) {
                access.copyFromSource(i++, k);

            } else if (access.compareSource(i, j) <= 0) {
                access.copyFromSource(i++, k);

            } else {
                access.copyFromSource(j++, k);
            }
        }
    }

    /**
     * Operations required by the shared sorting algorithm.
     *
     * Implementations provide type-specific storage and comparison.
     */
    private interface ArrayAccess {

        void initializeBuffer(int length);

        int compareSource(int left, int right);

        void copyFromSource(int source, int destination);

        void swapBuffers();

        void copyBackIfNecessary(int length);
    }

    /**
     * int[] storage implementation.
     */
    private static final class IntArrayAccess implements ArrayAccess {

        private int[] values;
        private int[] buffer;

        private int[] source;
        private int[] destination;

        IntArrayAccess(int[] values) {
            this.values = values;
        }

        @Override
        public void initializeBuffer(int length) {
            buffer = new int[length];
            source = values;
            destination = buffer;
        }

        @Override
        public int compareSource(int left, int right) {
            return Integer.compare(source[left], source[right]);
        }

        @Override
        public void copyFromSource(int sourceIndex, int destinationIndex) {
            destination[destinationIndex] = source[sourceIndex];
        }

        @Override
        public void swapBuffers() {
            int[] temp = source;
            source = destination;
            destination = temp;
        }

        @Override
        public void copyBackIfNecessary(int length) {
            if (source != values) {
                System.arraycopy(source, 0, values, 0, length);
            }
        }
    }

    /**
     * double[] storage implementation.
     */
    private static final class DoubleArrayAccess implements ArrayAccess {

        private double[] values;
        private double[] buffer;

        private double[] source;
        private double[] destination;

        DoubleArrayAccess(double[] values) {
            this.values = values;
        }

        @Override
        public void initializeBuffer(int length) {
            buffer = new double[length];
            source = values;
            destination = buffer;
        }

        @Override
        public int compareSource(int left, int right) {
            return Double.compare(source[left], source[right]);
        }

        @Override
        public void copyFromSource(int sourceIndex, int destinationIndex) {
            destination[destinationIndex] = source[sourceIndex];
        }

        @Override
        public void swapBuffers() {
            double[] temp = source;
            source = destination;
            destination = temp;
        }

        @Override
        public void copyBackIfNecessary(int length) {
            if (source != values) {
                System.arraycopy(source, 0, values, 0, length);
            }
        }
    }

    /**
     * Object array storage implementation.
     */
    private static final class ObjectArrayAccess<T>
            implements ArrayAccess {

        private final T[] values;
        private final Comparator<T> comparator;

        private T[] buffer;

        private T[] source;
        private T[] destination;

        ObjectArrayAccess(
                T[] values,
                Comparator<T> comparator) {

            this.values = values;
            this.comparator = comparator;
        }

        @Override
        public void initializeBuffer(int length) {
            buffer = values.clone();
            source = values;
            destination = buffer;
        }

        @Override
        public int compareSource(int left, int right) {
            return comparator.compare(source[left], source[right]);
        }

        @Override
        public void copyFromSource(int sourceIndex, int destinationIndex) {
            destination[destinationIndex] = source[sourceIndex];
        }

        @Override
        public void swapBuffers() {
            T[] temp = source;
            source = destination;
            destination = temp;
        }

        @Override
        public void copyBackIfNecessary(int length) {
            if (source != values) {
                System.arraycopy(source, 0, values, 0, length);
            }
        }
    }
}
