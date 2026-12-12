package com.edavalos.mtx.util.math.collection;

import java.util.Comparator;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

public final class MtxSort {
    private static final int PARALLEL_THRESHOLD = 16_384;
    private static final int TASK_THRESHOLD = 4;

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
     * Sorts a char array in ascending order.
     */
    public static void sort(char[] values) {
        if (values == null || values.length == 0) {
            return;
        }

        sort(values.length, new CharArrayAccess(values));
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

        boolean parallel = length >= PARALLEL_THRESHOLD;
        for (int width = 1; width < length; width = (width > length / 2) ? length : width * 2) {
            long groupSize = 2L * width;
            int groups = (int) ((length + groupSize - 1L) / groupSize);

            if (parallel && groups > TASK_THRESHOLD) {
                ForkJoinPool.commonPool().invoke(new MergeTask(access, width, 0, groups));

            } else {
                for (int group = 0; group < groups; group++) {
                    mergeGroup(access, width, group, length);
                }
            }

            // All tasks have completed before buffers are swapped.
            access.swapBuffers();
        }
        access.copyBackIfNecessary(length);
    }

    /**
     * Recursive ForkJoin task.
     *
     * Each task processes an independent set of merge groups.
     */
    private static final class MergeTask extends RecursiveAction {
        private final ArrayAccess access;
        private final int width;
        private final int fromGroup;
        private final int toGroup;

        MergeTask(ArrayAccess access, int width, int fromGroup, int toGroup) {
            this.access = access;
            this.width = width;
            this.fromGroup = fromGroup;
            this.toGroup = toGroup;
        }

        @Override
        protected void compute() {
            int groups = toGroup - fromGroup;
            if (groups <= TASK_THRESHOLD) {
                int length = access.length();
                for (int group = fromGroup; group < toGroup; group++) {
                    mergeGroup(access, width, group, length);
                }
                return;
            }

            int middle = fromGroup + groups / 2;
            MergeTask left  = new MergeTask(access, width, fromGroup, middle);
            MergeTask right = new MergeTask(access, width, middle, toGroup);
            invokeAll(left, right);
        }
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
     * Merges one pair of adjacent sorted ranges.
     */
    private static void mergeGroup(ArrayAccess access, int width, int group, int length) {
        long startLong = (long) group * 2L * width;

        int left =  (int) startLong;
        int mid =   (int) Math.min(startLong + width, length);
        int right = (int) Math.min(startLong + 2L * width, length);

        merge(access, left, mid, right);
    }

    /**
     * Operations required by the shared sorting algorithm.
     *
     * Implementations provide type-specific storage and comparison.
     */
    private interface ArrayAccess {

        int length();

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
        public int length() {
            return values.length;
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
     * char[] storage implementation.
     */
    private static final class CharArrayAccess implements ArrayAccess {

        private final char[] values;
        private char[] buffer;
        private char[] source;
        private char[] destination;

        CharArrayAccess(char[] values) {
            this.values = values;
        }

        @Override
        public int length() {
            return values.length;
        }

        @Override
        public void initializeBuffer(int length) {
            buffer = new char[length];
            source = values;
            destination = buffer;
        }

        @Override
        public int compareSource(int left, int right) {
            return Character.compare(source[left], source[right]);
        }

        @Override
        public void copyFromSource(int sourceIndex, int destinationIndex) {
            destination[destinationIndex] = source[sourceIndex];
        }

        @Override
        public void swapBuffers() {
            char[] temp = source;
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
        public int length() {
            return values.length;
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
    private static final class ObjectArrayAccess<T> implements ArrayAccess {

        private final T[] values;
        private final Comparator<T> comparator;

        private T[] buffer;

        private T[] source;
        private T[] destination;

        ObjectArrayAccess(T[] values, Comparator<T> comparator) {
            this.values = values;
            this.comparator = comparator;
        }

        @Override
        public int length() {
            return values.length;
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
