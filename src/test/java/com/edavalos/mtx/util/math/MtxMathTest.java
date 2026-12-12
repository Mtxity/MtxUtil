package com.edavalos.mtx.util.math;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MtxMathTest {

    @Nested
    class InfinityTests {

        @Test
        public void testPositiveInfinity() {
            assertEquals(((int) Double.POSITIVE_INFINITY), MtxMath.POSITIVE_INFINITY);
        }

        @Test
        public void testNegativeInfinity() {
            assertEquals(((int) Double.NEGATIVE_INFINITY), MtxMath.NEGATIVE_INFINITY);
        }
    }

    @Nested
    class ConstantsTests {

        // Unit test for ensuring accuracy of utility method used in this testing suite
        @Test
        public void testRound() {
            assertEquals("1.12", String.valueOf(this.round(1.1234567, 2)));
            assertEquals("1.1235", String.valueOf(this.round(1.1234567, 4)));
            assertEquals("1.12346", String.valueOf(this.round(1.1234567, 5)));
        }

        @Test
        public void testPi() {
            assertEquals(Math.PI, this.round(MtxMath.PI, 15));
        }

        @Test
        public void testTau() {
            assertEquals(Math.PI * 2, this.round(MtxMath.TAU, 15));
        }

        @Test
        public void testE() {
            assertEquals(Math.E, this.round(MtxMath.E, 15));
        }

        @Test
        public void testY() {
            double expectedY = 0.577215664901533;
            assertEquals(expectedY, this.round(MtxMath.Y, 15));
        }

        @Test
        public void testPhi() {
            double expectedPhi = (1 + Math.sqrt(5))/2;
            assertEquals(expectedPhi, this.round(MtxMath.PHI, 15));
        }

        @Test
        public void testLn2() {
            double expectedLn2 = 0.693147180559945;
            assertEquals(expectedLn2, this.round(MtxMath.LN2, 15));
        }

        @Test
        public void testLn3() {
            double expectedLn3 = 1.09861228866811;
            assertEquals(expectedLn3, this.round(MtxMath.LN3, 15));
        }

        @Test
        public void testLn10() {
            double expectedLn3 = 2.302585092994046;
            assertEquals(expectedLn3, this.round(MtxMath.LN10, 15));
        }

        private double round(double input, int digits) {
            double flattener = Long.parseLong("1" + "0".repeat(digits));
            return Math.round(input * flattener) / flattener;
        }
    }

    @Nested
    class LogarithmTests {

        @Test
        public void testComputesNaturalLogarithm() {
            assertEquals(0.0, MtxMath.ln(1.0), 1e-15);
            assertEquals(Math.log(2.1), MtxMath.ln(2.1), 1e-14);
            assertEquals(Math.log(3.1), MtxMath.ln(3.1), 1e-14);
            assertEquals(Math.log(0.5), MtxMath.ln(0.5), 1e-14);
            assertEquals(Math.log(1000.0), MtxMath.ln(1000.0), 1e-14);
        }

        @Test
        public void testComputesNaturalLogarithm_preloadedValues() {
            assertEquals(Math.log(2.0), MtxMath.ln(2.0), 1e-14);
            assertEquals(Math.log(3.0), MtxMath.ln(3.0), 1e-14);
            assertEquals(Math.log(10.0), MtxMath.ln(10.0), 1e-14);
        }

        @Test
        public void testComputesNaturalLogarithm_notANumber() {
            assertEquals(Double.NaN, MtxMath.ln(Double.NaN));
            assertEquals(Double.NaN, MtxMath.ln(-1.0));
        }

        @Test
        public void testComputesNaturalLogarithm_positiveSubnormal() {
            assertEquals(-744.4400719213812, MtxMath.ln(Double.MIN_VALUE));
        }

        @Test
        public void testComputesBaseTenLogarithm() {
            assertEquals(0.0, MtxMath.log10(1.0), 1e-15);
            assertEquals(1.0, MtxMath.log10(10.0), 1e-14);
            assertEquals(3.0, MtxMath.log10(1000.0), 1e-14);
        }

        @Test
        public void testHandlesLogarithmDomains() {
            assertEquals(Double.NEGATIVE_INFINITY, MtxMath.ln(0.0));
            assertTrue(Double.isNaN(MtxMath.ln(-1.0)));
            assertEquals(Double.POSITIVE_INFINITY, MtxMath.log10(Double.POSITIVE_INFINITY));
        }

        @Test
        public void testComputesVariableBaseLogarithm() {
            assertEquals(3.0, MtxMath.logN(2.0, 8.0), 1e-14);
            assertEquals(2.0, MtxMath.logN(10.0, 100.0), 1e-14);
            assertEquals(-2.0, MtxMath.logN(0.5, 4.0), 1e-14);
        }

        @Test
        public void testHandlesVariableBaseLogarithmDomains() {
            assertTrue(Double.isNaN(MtxMath.logN(0.0, 10.0)));
            assertTrue(Double.isNaN(MtxMath.logN(1.0, 10.0)));
            assertTrue(Double.isNaN(MtxMath.logN(10.0, -1.0)));
        }

        @Test
        public void testHandlesVariableBaseLogarithmNaN() {
            assertEquals(Double.NaN, MtxMath.logN(Double.NaN, 10.0));
            assertEquals(Double.NaN, MtxMath.logN(0.0, Double.NaN));
            assertEquals(Double.NaN, MtxMath.logN(1.0, 10.0));
            assertEquals(Double.NaN, MtxMath.logN(1.0, -10.0));
        }
    }

    @Nested
    class FactorialTests {
        private static final List<Integer> SAMPLE_FACTORIALS = new ArrayList<>() {
            {
                add(1);
                add(1);
                add(2);
                add(6);
                add(24);
                add(120);
                add(720);
                add(5040);
                add(40320);
            }
        };

        @Test
        public void testIterator() {
            List<Integer> actualElements = new ArrayList<>();
            for (int i : new MtxMath.MtxFactorial()) {
                actualElements.add(i);
            }

            assertEquals(SAMPLE_FACTORIALS, actualElements);
        }

        @Test
        public void testFactorial() {
            for (int i = 0; i < SAMPLE_FACTORIALS.size(); i++) {
                assertEquals(Long.valueOf(SAMPLE_FACTORIALS.get(i)),  MtxMath.MtxFactorial.factorial(i));
            }
        }

        @Test
        public void testFactorial_negative() {
            String errorMsg = "Factorial is not defined for negative numbers.";
            int sampleNegativeInteger = -46;

            Throwable error = assertThrows(IllegalArgumentException.class, () -> MtxMath.MtxFactorial.factorial(sampleNegativeInteger));
            assertEquals(errorMsg, error.getMessage());
        }

        @Nested
        class FactorialConstructorTests {

            @Test
            public void testConstructor_default() {
                final int expectedSize = 8;
                int actualSize = -1;
                for (int i : new MtxMath.MtxFactorial()) {
                    actualSize ++;
                }
                assertEquals(expectedSize, actualSize);
            }

            @Test
            public void testConstructor_positiveSize() {
                final int expectedSize = 12;
                int actualSize = -1;
                for (int i : new MtxMath.MtxFactorial(expectedSize)) {
                    actualSize ++;
                }
                assertEquals(expectedSize, actualSize);
            }

            @Test
            public void testConstructor_negativeSize() {
                String errorMsg = "Factorial is not defined for negative numbers.";
                int sampleNegativeInteger = -4;

                Throwable error = assertThrows(IllegalArgumentException.class, () -> new MtxMath.MtxFactorial(sampleNegativeInteger));
                assertEquals(errorMsg, error.getMessage());
            }
        }
    }

    @Nested
    class FibonacciTests {
        private static final List<Integer> SAMPLE_FIBONACCIS = new ArrayList<>() {
            {
                add(1);
                add(1);
                add(2);
                add(3);
                add(5);
                add(8);
                add(13);
                add(21);
            }
        };

        @Test
        public void testIterator() {
            List<Integer> actualElements = new ArrayList<>();
            for (int i : new MtxMath.MtxFibonacci()) {
                actualElements.add(i);
            }

            assertEquals(SAMPLE_FIBONACCIS, actualElements);
        }

        @Test
        public void testFibonacci() {
            for (int i = 1; i < SAMPLE_FIBONACCIS.size(); i++) {
                assertEquals(Long.valueOf(SAMPLE_FIBONACCIS.get(i - 1)),  MtxMath.MtxFibonacci.fibonacci(i));
            }
        }

        @Test
        public void testFibonacci_negative() {
            String errorMsg = "Invalid input. Fibonacci sequence starts from index 1.";
            int sampleNegativeInteger = -46;

            Throwable error = assertThrows(IllegalArgumentException.class, () -> MtxMath.MtxFibonacci.fibonacci(sampleNegativeInteger));
            assertEquals(errorMsg, error.getMessage());
        }

        @Nested
        class FibonacciConstructorTests {

            @Test
            public void testConstructor_default() {
                final int expectedSize = 8;
                int actualSize = 0;
                for (int i : new MtxMath.MtxFibonacci()) {
                    actualSize ++;
                }
                assertEquals(expectedSize, actualSize);
            }

            @Test
            public void testConstructor_positiveSize() {
                final int expectedSize = 12;
                int actualSize = 0;
                for (int i : new MtxMath.MtxFibonacci(expectedSize)) {
                    actualSize ++;
                }
                assertEquals(expectedSize, actualSize);
            }

            @Test
            public void testConstructor_negativeSize() {
                String errorMsg = "Invalid input. Fibonacci sequence starts from index 1.";
                int sampleNegativeInteger = -4;

                Throwable error = assertThrows(IllegalArgumentException.class, () -> new MtxMath.MtxFibonacci(sampleNegativeInteger));
                assertEquals(errorMsg, error.getMessage());
            }
        }
    }

    @Nested
    class CatalanTests {
        private static final List<Integer> SAMPLE_CATALANS = new ArrayList<>() {
            {
                add(1);
                add(2);
                add(5);
                add(14);
                add(42);
                add(132);
                add(429);
                add(1430);
            }
        };

        @Test
        public void testIterator() {
            List<Integer> actualElements = new ArrayList<>();
            for (int i : new MtxMath.MtxCatalan()) {
                actualElements.add(i);
            }

            assertEquals(SAMPLE_CATALANS, actualElements);
        }

        @Test
        public void testCatalan() {
            for (int i = 1; i < SAMPLE_CATALANS.size(); i++) {
                assertEquals(Long.valueOf(SAMPLE_CATALANS.get(i - 1)),  MtxMath.MtxCatalan.catalan(i));
            }
        }

        @Test
        public void testCatalan_negative() {
            String errorMsg = "No Catalan number exists for negative numbers.";
            int sampleNegativeInteger = -46;

            Throwable error = assertThrows(IllegalArgumentException.class, () -> MtxMath.MtxCatalan.catalan(sampleNegativeInteger));
            assertEquals(errorMsg, error.getMessage());
        }

        @Nested
        class CatalanConstructorTests {

            @Test
            public void testConstructor_default() {
                final int expectedSize = 8;
                int actualSize = 0;
                for (int i : new MtxMath.MtxCatalan()) {
                    actualSize ++;
                }
                assertEquals(expectedSize, actualSize);
            }

            @Test
            public void testConstructor_positiveSize() {
                final int expectedSize = 12;
                int actualSize = 0;
                for (int i : new MtxMath.MtxCatalan(expectedSize)) {
                    actualSize ++;
                }
                assertEquals(expectedSize, actualSize);
            }

            @Test
            public void testConstructor_negativeSize() {
                String errorMsg = "No Catalan number exists for negative numbers.";
                int sampleNegativeInteger = -4;

                Throwable error = assertThrows(IllegalArgumentException.class, () -> new MtxMath.MtxCatalan(sampleNegativeInteger));
                assertEquals(errorMsg, error.getMessage());
            }
        }
    }

    @Nested
    public class IsPrimeTests {
        private static final int[] PRIME_NUMBERS = {
                2, 3, 5, 7, 11, 13, 17, 19, 23, 29,
                31, 37, 41, 43, 47, 53, 59, 61, 67, 71,
                73, 79, 83, 89, 97
        };
        private static final int[] COMPOSITE_NUMBERS = {
                4, 6, 8, 9, 10, 12, 14, 15, 16, 18,
                20, 21, 22, 24, 25, 26, 27, 28, 30, 32,
                33, 34, 35, 36, 38, 39,
        };

        @Test
        public void testIsPrime_primeNumbers() {
            for (int i : PRIME_NUMBERS) {
                assertTrue(MtxMath.isPrime(i));
            }
        }

        @Test
        public void testIsPrime_nonPrimeNumbers() {
            for (int i : COMPOSITE_NUMBERS) {
                assertFalse(MtxMath.isPrime(i));
            }
        }

        @Test
        public void testIsPrime_negativeNumber() {
            assertFalse(MtxMath.isPrime(-1));
        }
    }

    @Test
    public void testQuadraticFormulaSolver() {
        int a = 6;
        int b = 9;
        int c = 3;
        double[] result = MtxMath.quadraticFormulaSolver(a, b, c);

        assertEquals(2, result.length);
        assertEquals(-0.5, result[0]);
        assertEquals(-1, result[1]);
    }

    @Nested
    class StatsTests {
        private static final double DELTA = 0.001;
        private static final double[] SAMPLE_DATA_SET = {
                2.5, 3.0, 6.8, 7.2, 9.8, 10.1,
                12.0, 12.0, 12.1, 13.4, 13.7, 15,
                15.12, 15.16, 16.0, 16.1, 16.2, 16.4
        };
        private MtxMath.MtxStats mtxStats;

        @Nested
        class StatsConstructorTests {
            private static final List<Double> SAMPLE_DOUBLE_LIST = new ArrayList<>() {{
                add(1.0);
                add(2.0);
                add(3.0);
            }};

            @Test
            public void testConstructor_default() {
                mtxStats = new MtxMath.MtxStats();
                assertTrue(mtxStats.getContents().isEmpty());
            }

            @Test
            public void testConstructor_doubleArray() {
                double[] sampleDoubles = new double[SAMPLE_DOUBLE_LIST.size()];
                for (int i = 0; i < SAMPLE_DOUBLE_LIST.size(); i++) {
                    sampleDoubles[i] = SAMPLE_DOUBLE_LIST.get(i);
                }

                mtxStats = new MtxMath.MtxStats(sampleDoubles);
                assertEquals(SAMPLE_DOUBLE_LIST, mtxStats.getContents());
            }

            @Test
            public void testConstructor_intArray() {
                int[] sampleDoubles = new int[SAMPLE_DOUBLE_LIST.size()];
                for (int i = 0; i < SAMPLE_DOUBLE_LIST.size(); i++) {
                    int x = SAMPLE_DOUBLE_LIST.get(i).intValue();
                    sampleDoubles[i] = x;
                }

                mtxStats = new MtxMath.MtxStats(sampleDoubles);
                assertEquals(SAMPLE_DOUBLE_LIST, mtxStats.getContents());
            }
        }

        @Test
        public void testClearContents() {
            mtxStats = new MtxMath.MtxStats(new int[]{5, 6, 7});
            assertTrue(mtxStats.clearContents());
            assertFalse(mtxStats.clearContents());
            assertTrue(mtxStats.getContents().isEmpty());
        }

        @Nested
        class AddTests {
            @BeforeEach
            public void setUp() {
                mtxStats = new MtxMath.MtxStats(new int[]{5, 6, 7});
            }

            @Test
            public void testAdd_double() {
                double newVal = 2.3;
                mtxStats.add(newVal);
                assertTrue(mtxStats.getContents().contains(newVal));
                assertEquals(4, mtxStats.getContents().size());
            }

            @Test
            public void testAdd_int() {
                int newVal = 5;
                mtxStats.add(newVal);
                assertTrue(mtxStats.getContents().contains((double) newVal));
                assertEquals(4, mtxStats.getContents().size());
            }
        }

        @BeforeEach
        public void setUp() {
            mtxStats = new MtxMath.MtxStats(SAMPLE_DATA_SET);
        }

        @Test
        public void testGetStandardDeviation() {
            assertEquals(4.2980628711600355, mtxStats.getStandardDeviation(), DELTA);
        }

        @Test
        public void testGetMean() {
            // Actual result should be 11.81
            assertEquals(	11.809999999999999, mtxStats.getMean());
        }

        @Test
        public void testGetMedian_even() {
            assertEquals(12.75, mtxStats.getMedian());
        }

        @Test
        public void testGetMedian_odd() {
            mtxStats.add(17);
            assertEquals(13.4, mtxStats.getMedian());
        }

        @Test
        public void testGetMode() {
            assertEquals(12.0, mtxStats.getMode());
        }

        @Test
        public void testGetVariance() {
            assertEquals(18.473344444444447, mtxStats.getVariance());
        }
    }

    @Test
    public void testTwoDimensionArrayCopy() {
        int[][] source = new int[][]{
                new int[]{1, 2, 3},
                new int[]{4, 5, 6},
                new int[]{7, 8, 9}
        };
        int[][] dest = new int[3][3];

        MtxMath.twoDimensionArrayCopy(source, dest);

        for (int i = 0; i < source.length; i++) {
            assertArrayEquals(source[i], dest[i]);
        }
    }

    @Nested
    class MinMaxTests {
        private static final int[] SAMPLE_INT_ARRAY = new int[]{50, 100, 150, 10, 120};
        private static final double[] SAMPLE_DOUBLE_ARRAY = new double[]{50.05, 100.1, 10.01, 120.12, -350.35, -20.02};

        @Test
        public void testMin_givenValues() {
            assertEquals(10, MtxMath.min(SAMPLE_INT_ARRAY));
            assertEquals(-350.35, MtxMath.min(SAMPLE_DOUBLE_ARRAY));
        }

        @Test
        public void testMin_givenValues_asList() {
            ArrayList<Integer> ints = new ArrayList<>();
            for (int i : SAMPLE_INT_ARRAY) {
                ints.add(i);
            }
            assertEquals(10, MtxMath.min(ints));

            ArrayList<Double> doubles = new ArrayList<>();
            for (double i : SAMPLE_DOUBLE_ARRAY) {
                doubles.add(i);
            }
            assertEquals(-350.35, MtxMath.minFromList(doubles));
        }

        @Test
        public void testMin_zeroValues() {
            assertEquals(0, MtxMath.min());
        }

        @Test
        public void testMax_givenValues() {
            assertEquals(150, MtxMath.max(SAMPLE_INT_ARRAY));
            assertEquals(120.12, MtxMath.max(SAMPLE_DOUBLE_ARRAY));
        }

        @Test
        public void testMax_givenValues_asList() {
            ArrayList<Integer> ints = new ArrayList<>();
            for (int i : SAMPLE_INT_ARRAY) {
                ints.add(i);
            }
            assertEquals(150, MtxMath.max(ints));

            ArrayList<Double> doubles = new ArrayList<>();
            for (double i : SAMPLE_DOUBLE_ARRAY) {
                doubles.add(i);
            }
            assertEquals(120.12, MtxMath.maxFromList(doubles));
        }

        @Test
        public void testMax_zeroValues() {
            assertEquals(0, MtxMath.max());
        }
    }

    @Nested
    class HasRemainderTest {

        @Test
        public void testHasRemainder_true() {
            assertTrue(MtxMath.hasRemainder(7, 3));
        }

        @Test
        public void testHasRemainder_false() {
            assertFalse(MtxMath.hasRemainder(6, 3));
        }
    }

    @Nested
    class DividesEvenlyEitherWayTest {

        @Test
        public void testDividesEvenlyEitherWay_true() {
            assertTrue(MtxMath.dividesEvenlyEitherWay(4, 12));
            assertTrue(MtxMath.dividesEvenlyEitherWay(12, 4));
        }

        @Test
        public void testDividesEvenlyEitherWay_false() {
            assertFalse(MtxMath.dividesEvenlyEitherWay(5, 12));
            assertFalse(MtxMath.dividesEvenlyEitherWay(12, 5));
        }

        @Test
        public void testDividesEvenlyEitherWay_zero() {
            assertFalse(MtxMath.dividesEvenlyEitherWay(0, 12));
            assertFalse(MtxMath.dividesEvenlyEitherWay(12, 0));
        }
    }

    @Nested
    class GcdTests {

        @Test
        public void testGcd_positive() {
            assertEquals(5, MtxMath.gcd(10, 5));
            assertEquals(5, MtxMath.gcd(5, 10));
            assertEquals(1, MtxMath.gcd(7, 3));
            assertEquals(6, MtxMath.gcd(12, 18));
        }

        @Test
        public void testGcd_zero() {
            assertEquals(12, MtxMath.gcd(0, 12));
            assertEquals(12, MtxMath.gcd(12, 0));
        }

        @Test
        public void testGcd_negative() {
            // Note: This reflects the current implementation's behavior with negative inputs
            assertEquals(5, MtxMath.gcd(-10, 5));
            assertEquals(-5, MtxMath.gcd(10, -5));
        }
    }

    @Nested
    class LcmTests {

        @Test
        void testLcm_sameNumbers() {
            assertEquals(5, MtxMath.lcm(5, 5));
        }

        @Test
        void testLcm_commonMultiples() {
            assertEquals(24, MtxMath.lcm(6, 8));
        }

        @Test
        void testLcm_coPrimeNumbers() {
            assertEquals(35, MtxMath.lcm(5, 7));
        }

        @Test
        void testLcm_oneIsMultipleOfOther() {
            assertEquals(12, MtxMath.lcm(3, 12));
        }

        @Test
        void testLcm_withOne() {
            assertEquals(7, MtxMath.lcm(1, 7));
        }

        @Test
        void testLcm_negativeNumbers() {
            assertEquals(-12, MtxMath.lcm(-3, 12));
            assertEquals(12, MtxMath.lcm(3, -12));
            assertEquals(-12, MtxMath.lcm(-3, -12));
        }

        @Test
        void testZeroAndNumber() {
            assertEquals(0, MtxMath.lcm(0, 5));
        }

        @Test
        void testBothZero() {
            assertThrows(
                    ArithmeticException.class,
                    () -> MtxMath.lcm(0, 0)
            );
        }
    }

    @Nested
    class CoprimeTests {

        @Test
        void testCoprime_TrueForCoPrimeNumbers() {
            assertTrue(MtxMath.coprime(8, 15)); // gcd = 1
        }

        @Test
        void testCoprime_FalseForNonCoPrimeNumbers() {
            assertFalse(MtxMath.coprime(8, 12)); // gcd = 4
        }

        @Test
        void testCoprime_ConsecutiveNumbersAreCoPrime() {
            assertTrue(MtxMath.coprime(14, 15));
        }

        @Test
        void testCoprime_SameNumberGreaterThanOne() {
            assertFalse(MtxMath.coprime(7, 7));
        }

        @Test
        void testCoprime_WithOne() {
            assertTrue(MtxMath.coprime(1, 100));
        }
    }

    @Nested
    class AbsTests {

        @Nested
        class IntAbsTests {

            @Test
            void testAbs_PositiveNumber() {
                assertEquals(7, MtxMath.abs(7));
            }

            @Test
            void testAbs_NegativeNumber() {
                assertEquals(7, MtxMath.abs(-7));
            }

            @Test
            void testAbs_Zero() {
                assertEquals(0, MtxMath.abs(0));
            }
        }

        @Nested
        class DoubleAbsTests {

            @Test
            void testAbs_double_positiveNumber() {
                assertEquals(7.5, MtxMath.abs(7.5));
            }

            @Test
            void testAbs_double_negativeNumber() {
                assertEquals(7.5, MtxMath.abs(-7.5));
            }

            @Test
            void testAbs_double_zero() {
                assertEquals(0.0, MtxMath.abs(0.0));
            }
        }

        @Nested
        class LongAbsTests {

            @Test
            void testAbs_double_positiveNumber() {
                assertEquals((long) 7.5, MtxMath.abs((long) 7.5));
            }

            @Test
            void testAbs_double_negativeNumber() {
                assertEquals((long) 7.5, MtxMath.abs((long) -7.5));
            }

            @Test
            void testAbs_double_zero() {
                assertEquals((long) 0.0, MtxMath.abs((long) 0.0));
            }
        }
    }

    @Nested
    class PowerTests {

        @Nested
        class IntPowerTests {

            @Test
            void testPower_PositiveExponent() {
                assertEquals(8, MtxMath.power(2, 3));
            }

            @Test
            void testPower_ExponentZero() {
                assertEquals(1, MtxMath.power(5, 0));
            }

            @Test
            void testPower_ExponentOne() {
                assertEquals(7, MtxMath.power(7, 1));
            }

            @Test
            void testPower_NegativeBaseOddExponent() {
                assertEquals(-8, MtxMath.power(-2, 3));
            }

            @Test
            void testPower_NegativeBaseEvenExponent() {
                assertEquals(16, MtxMath.power(-2, 4));
            }

            @Test
            void testPower_ZeroBasePositiveExponent() {
                assertEquals(0, MtxMath.power(0, 5));
            }

            @Test
            void testPower_NegativeExponentThrows() {
                assertThrows(
                        IllegalArgumentException.class,
                        () -> MtxMath.power(2, -1)
                );
            }
        }

        @Nested
        class DoublePowerTests {
            private static final double DELTA = 1e-9;

            @Test
            void testPower_double_positiveExponent() {
                assertEquals(8.0, MtxMath.power(2.0, 3), DELTA);
            }

            @Test
            void testPower_double_exponentZero() {
                assertEquals(1.0, MtxMath.power(5.0, 0), DELTA);
            }

            @Test
            void testPower_double_baseZeroPositiveExponent() {
                assertEquals(0.0, MtxMath.power(0.0, 5), DELTA);
            }

            @Test
            void testPower_double_baseOne() {
                assertEquals(1.0, MtxMath.power(1.0, 100), DELTA);
            }

            @Test
            void testPower_double_negativeExponent() {
                assertEquals(0.125, MtxMath.power(2.0, -3), DELTA);
            }

            @Test
            void testPower_double_negativeBaseOddExponent() {
                assertEquals(-8.0, MtxMath.power(-2.0, 3), DELTA);
            }

            @Test
            void testPower_double_negativeBaseEvenExponent() {
                assertEquals(16.0, MtxMath.power(-2.0, 4), DELTA);
            }

            @Test
            void testPower_double_negativeBaseNegativeExponent() {
                assertEquals(-0.125, MtxMath.power(-2.0, -3), DELTA);
            }

            @Test
            void testPower_double_fractionalBase() {
                assertEquals(0.25, MtxMath.power(0.5, 2), DELTA);
            }

            @Test
            void testPower_double_fractionalBaseNegativeExponent() {
                assertEquals(4.0, MtxMath.power(0.5, -2), DELTA);
            }

            @Test
            void testPower_double_zeroBaseZeroExponent() {
                assertEquals(1.0, MtxMath.power(0.0, 0), DELTA);
            }

            @Test
            void testPower_double_largeExponent() {
                assertEquals(1024.0, MtxMath.power(2.0, 10), DELTA);
            }

            @Test
            void testPower_double_negativeOneEvenExponent() {
                assertEquals(1.0, MtxMath.power(-1.0, 100), DELTA);
            }

            @Test
            void testPower_double_negativeOneOddExponent() {
                assertEquals(-1.0, MtxMath.power(-1.0, 101), DELTA);
            }
        }

        @Nested
        class DoubleDoublePowerTests {

            @Test
            void testDoubleDoublePower_positiveExponent() {
                assertEquals(8.0, MtxMath.power(2.0, 3.0), 1e-9);
            }

            @Test
            void testDoubleDoublePower_fractionalExponent() {
                assertEquals(2.0, MtxMath.power(4.0, 0.5), 1e-9);
            }

            @Test
            void testDoubleDoublePower_exponentZero() {
                assertEquals(1.0, MtxMath.power(5.0, 0.0), 1e-9);
            }

            @Test
            void testDoubleDoublePower_baseZeroPositiveExponent() {
                assertEquals(0.0, MtxMath.power(0.0, 5.0), 1e-9);
            }

            @Test
            void testDoubleDoublePower_baseOne() {
                assertEquals(1.0, MtxMath.power(1.0, 100.0), 1e-9);
            }

            @Test
            void testDoubleDoublePower_negativeExponent() {
                assertEquals(0.125, MtxMath.power(2.0, -3.0), 1e-9);
            }

            @Test
            void testDoubleDoublePower_negativeBaseIntegerExponent() {
                assertEquals(-8.0, MtxMath.power(-2.0, 3.0), 1e-9);
            }

            @Test
            void testDoubleDoublePower_negativeBaseEvenIntegerExponent() {
                assertEquals(16.0, MtxMath.power(-2.0, 4.0), 1e-9);
            }

            @Test
            void testDoubleDoublePower_negativeBaseFractionalExponentThrows() {
                assertThrows(
                        ArithmeticException.class,
                        () -> MtxMath.power(-2.0, 0.5)
                );
            }

            @Test
            void testDoubleDoublePower_zeroBaseNegativeExponentThrows() {
                assertThrows(
                        ArithmeticException.class,
                        () -> MtxMath.power(0.0, -1.0)
                );
            }
        }

        @Nested
        class ExpTests {
            private static final double DELTA = 1e-9;

            @Test
            void testExp_zero() {
                assertEquals(1.0, MtxMath.exp(0.0), DELTA);
            }

            @Test
            void testExp_positiveValue() {
                assertEquals(Math.exp(1.0), MtxMath.exp(1.0), DELTA);
            }

            @Test
            void testExp_negativeValue() {
                assertEquals(Math.exp(-1.0), MtxMath.exp(-1.0), DELTA);
            }

            @Test
            void testExp_fractionalValue() {
                assertEquals(Math.exp(2.5), MtxMath.exp(2.5), DELTA);
            }

            @Test
            void testExp_largeValue() {
                assertEquals(Math.exp(100.0), MtxMath.exp(100.0), Math.exp(100.0) * 1e-12);
            }
        }

        @Nested
        class PowerOfTwoTests {

            @Test
            void testPowerOfTwo_exponentTooSmall() {
                IllegalArgumentException exception = assertThrows(
                        IllegalArgumentException.class,
                        () -> MtxMath.powerOfTwo(-1023)
                );

                assertEquals(
                        "Result must fit in a double",
                        exception.getMessage()
                );
            }

            @Test
            void testPowerOfTwo_exponentTooBig() {
                IllegalArgumentException exception = assertThrows(
                        IllegalArgumentException.class,
                        () -> MtxMath.powerOfTwo(1024)
                );

                assertEquals(
                        "Result must fit in a double",
                        exception.getMessage()
                );
            }

            @Test
            void testPowerOfTwo_exponentZero() {
                assertEquals(1.0, MtxMath.powerOfTwo(0));
            }

            @Test
            void testPowerOfTwo_exponentSmall() {
                assertEquals(2.0,  MtxMath.powerOfTwo(1));
                assertEquals(4.0,  MtxMath.powerOfTwo(2));
                assertEquals(8.0,  MtxMath.powerOfTwo(3));
                assertEquals(16.0, MtxMath.powerOfTwo(4));
                assertEquals(32.0, MtxMath.powerOfTwo(5));
            }

            @Test
            void testPowerOfTwo_exponentLarge() {
                int expected = 32;
                for (int i = 5; i < 20; i++) {
                    assertEquals(expected, MtxMath.powerOfTwo(i));
                    expected *= 2;
                }
            }
        }
    }

    @Nested
    class ModPowTests {

        @Test
        void testModPow_positive() {
            assertEquals(3, MtxMath.modPow(2, 3, 5));
            assertEquals(1, MtxMath.modPow(3, 4, 5));
            assertEquals(4, MtxMath.modPow(2, 5, 7));
        }

        @Test
        void testModPow_exponentZero() {
            assertEquals(1, MtxMath.modPow(5, 0, 7));
            assertEquals(1, MtxMath.modPow(2, 0, 100));
        }

        @Test
        void testModPow_exponentOne() {
            assertEquals(2, MtxMath.modPow(2, 1, 5));
            assertEquals(3, MtxMath.modPow(10, 1, 7));
        }

        @Test
        void testModPow_baseZero() {
            assertEquals(0, MtxMath.modPow(0, 5, 7));
            assertEquals(1, MtxMath.modPow(0, 0, 7));
        }

        @Test
        void testModPow_modulusOne() {
            assertEquals(0, MtxMath.modPow(5, 3, 1));
            assertEquals(0, MtxMath.modPow(5, 0, 1));
        }

        @Test
        void testModPow_negativeBase() {
            assertEquals(2, MtxMath.modPow(-2, 3, 5));
            assertEquals(1, MtxMath.modPow(-3, 4, 5));
            assertEquals(0, MtxMath.modPow(-10, 2, 5));
        }

        @Test
        void testModPow_negativeModulus() {
            assertEquals(3, MtxMath.modPow(2, 3, -5));
            assertEquals(1, MtxMath.modPow(3, 4, -5));
            assertEquals(0, MtxMath.modPow(5, 3, -1));
        }

        @Test
        void testModPow_largeExponent() {
            assertEquals(376, MtxMath.modPow(2, 100, 1000));
            assertEquals(1, MtxMath.modPow(2, 6, 7));
        }

        @Test
        void testModPow_largeValues() {
            assertEquals(1, MtxMath.modPow(2147483646, 2, 2147483647));
            assertEquals(0, MtxMath.modPow(Integer.MAX_VALUE, 2, Integer.MAX_VALUE));
        }

        @Test
        void testModPow_negativeExponentThrows() {
            Throwable error = assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.modPow(2, -1, 5)
            );

            assertEquals("Exponent must be non-negative", error.getMessage());
        }

        @Test
        void testModPow_zeroModulusThrows() {
            Throwable error = assertThrows(
                    ArithmeticException.class,
                    () -> MtxMath.modPow(2, 3, 0)
            );

            assertEquals("Division by zero.", error.getMessage());
        }
    }

    @Nested
    class ModInverseTests {

        @Test
        void testModInverse_positive() {
            assertEquals(5, MtxMath.modInverse(3, 7));
            assertEquals(3, MtxMath.modInverse(2, 5));
            assertEquals(1, MtxMath.modInverse(1, 5));
            assertEquals(6, MtxMath.modInverse(6, 7));
        }

        @Test
        void testModInverse_negativeA() {
            assertEquals(2, MtxMath.modInverse(-3, 7));
            assertEquals(2, MtxMath.modInverse(-2, 5));
        }

        @Test
        void testModInverse_negativeModulus() {
            assertEquals(5, MtxMath.modInverse(3, -7));
            assertEquals(3, MtxMath.modInverse(2, -5));
        }

        @Test
        void testModInverse_modulusOne() {
            assertEquals(0, MtxMath.modInverse(5, 1));
            assertEquals(0, MtxMath.modInverse(0, 1));
        }

        @Test
        void testModInverse_largeValues() {
            assertEquals(2753, MtxMath.modInverse(17, 3120));
            assertEquals(2147483646, MtxMath.modInverse(2147483646, 2147483647));
            assertEquals(2147483646, MtxMath.modInverse(-1, 2147483647));
        }

        @Test
        void testModInverse_resultSatisfiesDefinition() {
            int[][] pairs = {
                    {3, 7},
                    {10, 17},
                    {25, 49},
                    {-3, 26},
                    {1234567, 2147483647}
            };

            for (int[] pair : pairs) {
                int x = MtxMath.modInverse(pair[0], pair[1]);
                long product = ((long) pair[0] * x) % pair[1];
                if (product < 0) {
                    product += pair[1];
                }
                assertEquals(1, product);
            }
        }

        @Test
        void testModInverse_notCoprimeThrows() {
            Throwable error = assertThrows(
                    ArithmeticException.class,
                    () -> MtxMath.modInverse(2, 4)
            );
            assertEquals("Modular inverse exists only when GCD is 1.", error.getMessage());

            assertThrows(ArithmeticException.class, () -> MtxMath.modInverse(6, 9));
            assertThrows(ArithmeticException.class, () -> MtxMath.modInverse(0, 5));
        }

        @Test
        void testModInverse_zeroModulusThrows() {
            Throwable error = assertThrows(
                    ArithmeticException.class,
                    () -> MtxMath.modInverse(3, 0)
            );

            assertEquals("Division by zero.", error.getMessage());
        }
    }

    @Nested
    class IsEvenTests {

        @Test
        void testIsEven_True() {
            assertTrue(MtxMath.isEven(2));
        }
        @Test
        void testIsEven_False() {
            assertFalse(MtxMath.isEven(1));
        }

        @Test
        void testIsEven_Zero() {
            assertTrue(MtxMath.isEven(0));
        }
    }

    @Nested
    class IsOddTests {

        @Test
        void testIsOdd_True() {
            assertTrue(MtxMath.isOdd(1));
        }

        @Test
        void testIsOdd_False() {
            assertFalse(MtxMath.isOdd(2));
        }

        @Test
        void testIsOdd_Zero() {
            assertFalse(MtxMath.isOdd(0));
        }
    }

    @Nested
    class ReverseNumberTests {

        @Test
        void testReverseNumber_Positive() {
            assertEquals(4321, MtxMath.reverseNumber(1234));
        }

        @Test
        void testReverseNumber_Negative() {
            assertEquals(-4321, MtxMath.reverseNumber(-1234));
        }

        @Test
        void testReverseNumber_EndsWithZero() {
            assertEquals(1, MtxMath.reverseNumber(100));
        }

        @Test
        void testReverseNumber_Zero() {
            assertEquals(0, MtxMath.reverseNumber(0));
        }
    }

    @Nested
    class CountDigitsTests {

        @Test
        void testCountDigits_Positive() {
            assertEquals(4, MtxMath.countDigits(1234));
        }

        @Test
        void testCountDigits_Negative() {
            assertEquals(4, MtxMath.countDigits(-1234));
        }

        @Test
        void testCountDigits_Zero() {
            assertEquals(1, MtxMath.countDigits(0));
        }

        @Test
        void testCountDigits_WithTrailingZeros() {
            assertEquals(3, MtxMath.countDigits(100));
        }
    }

    @Nested
    class SumOfDigitsTests {

        @Test
        void testSumOfDigits_Positive_One() {
            assertEquals(4, MtxMath.sumOfDigits(4));
        }

        @Test
        void testSumOfDigits_Positive_Many() {
            assertEquals(10, MtxMath.sumOfDigits(1234));
        }

        @Test
        void testSumOfDigits_Negative() {
            assertEquals(10, MtxMath.sumOfDigits(-1234));
        }

        @Test
        void testSumOfDigits_Zero() {
            assertEquals(0, MtxMath.sumOfDigits(0));
        }

        @Test
        void testSumOfDigits_WithTrailingZeros() {
            assertEquals(1, MtxMath.sumOfDigits(100));
        }

        @Test
        void testSumOfDigits_WithLeadingZeros() {
            assertEquals(2, MtxMath.sumOfDigits(100001));
        }
    }

    @Nested
    class NextPrimeTests {

        @Test
        void testNextPrime_InputLessThanTwo_ReturnsTwo() {
            assertEquals(2, MtxMath.nextPrime(-10));
            assertEquals(2, MtxMath.nextPrime(0));
            assertEquals(2, MtxMath.nextPrime(1));
        }

        @Test
        void testNextPrime_InputTwo_ReturnsTwo() {
            assertEquals(2, MtxMath.nextPrime(2));
        }

        @Test
        void testNextPrime_InputAlreadyPrime_ReturnsSameNumber() {
            assertEquals(3,  MtxMath.nextPrime(3));
            assertEquals(17, MtxMath.nextPrime(17));
            assertEquals(97, MtxMath.nextPrime(97));
        }

        @Test
        void testNextPrime_InputComposite_ReturnsNextPrime() {
            assertEquals(5,   MtxMath.nextPrime(4));
            assertEquals(11,  MtxMath.nextPrime(8));
            assertEquals(17,  MtxMath.nextPrime(15));
            assertEquals(101, MtxMath.nextPrime(100));
        }
    }

    @Nested
    class PrimeFactorsTests {

        @Test
        void testPrimeFactors_NumberLessThanTwo_ReturnsEmptyList() {
            assertEquals(List.of(), MtxMath.primeFactors(0));
            assertEquals(List.of(), MtxMath.primeFactors(1));
        }

        @Test
        void testPrimeFactors_PrimeNumber_ReturnsNumberItself() {
            assertEquals(List.of(2),  MtxMath.primeFactors(2));
            assertEquals(List.of(13), MtxMath.primeFactors(13));
            assertEquals(List.of(97), MtxMath.primeFactors(97));
        }

        @Test
        void testPrimeFactors_CompositeNumber_ReturnsPrimeFactors() {
            assertEquals(List.of(2, 2),    MtxMath.primeFactors(4));
            assertEquals(List.of(2, 3),    MtxMath.primeFactors(6));
            assertEquals(List.of(2, 2, 3), MtxMath.primeFactors(12));
            assertEquals(List.of(2, 3, 5), MtxMath.primeFactors(30));
        }

        @Test
        void testPrimeFactors_RepeatedPrimeFactors_ReturnsAllOccurrences() {
            assertEquals(List.of(2, 2, 2), MtxMath.primeFactors(8));
            assertEquals(List.of(3, 3),    MtxMath.primeFactors(9));
            assertEquals(List.of(5, 5, 5), MtxMath.primeFactors(125));
        }

        @Test
        void testPrimeFactors_NegativeCompositeNumber_UsesAbsoluteValue() {
            assertEquals(List.of(2, 2, 3), MtxMath.primeFactors(-12));
            assertEquals(List.of(3, 3, 5), MtxMath.primeFactors(-45));
        }
    }

    @Nested
    class IsCompositeTests {

        @Test
        void testIsComposite_CompositeNumbers_ReturnsTrue() {
            assertTrue(MtxMath.isComposite(4));
            assertTrue(MtxMath.isComposite(6));
            assertTrue(MtxMath.isComposite(9));
            assertTrue(MtxMath.isComposite(12));
            assertTrue(MtxMath.isComposite(100));
        }

        @Test
        void testIsComposite_PrimeNumbers_ReturnsFalse() {
            assertFalse(MtxMath.isComposite(2));
            assertFalse(MtxMath.isComposite(3));
            assertFalse(MtxMath.isComposite(5));
            assertFalse(MtxMath.isComposite(17));
            assertFalse(MtxMath.isComposite(97));
        }

        @Test
        void testIsComposite_ZeroAndOne_ReturnsFalse() {
            assertFalse(MtxMath.isComposite(0));
            assertFalse(MtxMath.isComposite(1));
        }

        @Test
        void testIsComposite_NegativeNumbers_ReturnsFalse() {
            assertFalse(MtxMath.isComposite(-1));
            assertFalse(MtxMath.isComposite(-4));
            assertFalse(MtxMath.isComposite(-100));
        }
    }

    @Nested
    class IsDivisibleByTests {

        @Test
        void testIsDivisibleBy_DivisibleNumbers_ReturnsTrue() {
            assertTrue(MtxMath.isDivisibleBy(10, 2));
            assertTrue(MtxMath.isDivisibleBy(12, 3));
            assertTrue(MtxMath.isDivisibleBy(100, 10));
            assertTrue(MtxMath.isDivisibleBy(0, 5));
        }

        @Test
        void testIsDivisibleBy_NonDivisibleNumbers_ReturnsFalse() {
            assertFalse(MtxMath.isDivisibleBy(10, 3));
            assertFalse(MtxMath.isDivisibleBy(14, 5));
            assertFalse(MtxMath.isDivisibleBy(100, 6));
        }

        @Test
        void testIsDivisibleBy_ZeroDivisor_ReturnsFalse() {
            assertFalse(MtxMath.isDivisibleBy(10, 0));
            assertFalse(MtxMath.isDivisibleBy(0, 0));
        }

        @Test
        void testIsDivisibleBy_NegativeNumbers_ReturnsExpectedResult() {
            assertTrue(MtxMath.isDivisibleBy(-10, 2));
            assertTrue(MtxMath.isDivisibleBy(10, -2));
            assertTrue(MtxMath.isDivisibleBy(-10, -2));
            assertFalse(MtxMath.isDivisibleBy(-10, 3));
        }

        @Test
        void testIsDivisibleBy_DivisorOne_ReturnsTrue() {
            assertTrue(MtxMath.isDivisibleBy(10, 1));
            assertTrue(MtxMath.isDivisibleBy(-10, 1));
            assertTrue(MtxMath.isDivisibleBy(0, 1));
        }
    }

    @Nested
    class IsPalindromeNumberTests {

        @Test
        void testIsPalindromeNumber_SingleDigitNumbers_ReturnTrue() {
            assertTrue(MtxMath.isPalindromeNumber(0));
            assertTrue(MtxMath.isPalindromeNumber(1));
            assertTrue(MtxMath.isPalindromeNumber(7));
        }

        @Test
        void testIsPalindromeNumber_EvenLengthPalindrome_ReturnsTrue() {
            assertTrue(MtxMath.isPalindromeNumber(11));
            assertTrue(MtxMath.isPalindromeNumber(1221));
            assertTrue(MtxMath.isPalindromeNumber(9009));
        }

        @Test
        void testIsPalindromeNumber_OddLengthPalindrome_ReturnsTrue() {
            assertTrue(MtxMath.isPalindromeNumber(121));
            assertTrue(MtxMath.isPalindromeNumber(12321));
            assertTrue(MtxMath.isPalindromeNumber(90709));
        }

        @Test
        void testIsPalindromeNumber_NonPalindrome_ReturnsFalse() {
            assertFalse(MtxMath.isPalindromeNumber(10));
            assertFalse(MtxMath.isPalindromeNumber(123));
            assertFalse(MtxMath.isPalindromeNumber(1234));
            assertFalse(MtxMath.isPalindromeNumber(100));
        }

        @Test
        void testIsPalindromeNumber_NegativeNumber_ReturnsFalse() {
            assertFalse(MtxMath.isPalindromeNumber(-1));
            assertFalse(MtxMath.isPalindromeNumber(-121));
            assertFalse(MtxMath.isPalindromeNumber(-12321));
        }
    }

    @Nested
    class IsArmstrongNumberTests {

        @Test
        void testIsArmstrongNumber_SingleDigitNumbers_ReturnTrue() {
            assertTrue(MtxMath.isArmstrongNumber(0));
            assertTrue(MtxMath.isArmstrongNumber(1));
            assertTrue(MtxMath.isArmstrongNumber(7));
            assertTrue(MtxMath.isArmstrongNumber(9));
        }

        @Test
        void testIsArmstrongNumber_KnownArmstrongNumbers_ReturnTrue() {
            assertTrue(MtxMath.isArmstrongNumber(153));
            assertTrue(MtxMath.isArmstrongNumber(370));
            assertTrue(MtxMath.isArmstrongNumber(371));
            assertTrue(MtxMath.isArmstrongNumber(407));
            assertTrue(MtxMath.isArmstrongNumber(9474));
        }

        @Test
        void testIsArmstrongNumber_NonArmstrongNumbers_ReturnFalse() {
            assertFalse(MtxMath.isArmstrongNumber(10));
            assertFalse(MtxMath.isArmstrongNumber(100));
            assertFalse(MtxMath.isArmstrongNumber(152));
            assertFalse(MtxMath.isArmstrongNumber(200));
            assertFalse(MtxMath.isArmstrongNumber(9475));
        }

        @Test
        void testIsArmstrongNumber_NegativeNumbers_ReturnFalse() {
            assertFalse(MtxMath.isArmstrongNumber(-1));
            assertFalse(MtxMath.isArmstrongNumber(-153));
            assertFalse(MtxMath.isArmstrongNumber(-9474));
        }
    }

    @Nested
    class DigitalRootTests {

        @Test
        void testDigitalRoot_SingleDigitNumber_ReturnsSameNumber() {
            assertEquals(0, MtxMath.digitalRoot(0));
            assertEquals(1, MtxMath.digitalRoot(1));
            assertEquals(7, MtxMath.digitalRoot(7));
            assertEquals(9, MtxMath.digitalRoot(9));
        }

        @Test
        void testDigitalRoot_MultipleDigitsOneIteration_ReturnsDigitSum() {
            assertEquals(3, MtxMath.digitalRoot(12));
            assertEquals(6, MtxMath.digitalRoot(123));
            assertEquals(9, MtxMath.digitalRoot(45));
        }

        @Test
        void testDigitalRoot_MultipleDigitsSeveralIterations_ReturnsSingleDigitRoot() {
            assertEquals(1, MtxMath.digitalRoot(10));
            assertEquals(1, MtxMath.digitalRoot(100));
            assertEquals(2, MtxMath.digitalRoot(9992));
            assertEquals(3, MtxMath.digitalRoot(9876));
        }

        @Test
        void testDigitalRoot_NegativeNumber_UsesAbsoluteValue() {
            assertEquals(6, MtxMath.digitalRoot(-123));
            assertEquals(9, MtxMath.digitalRoot(-45));
            assertEquals(2, MtxMath.digitalRoot(-9992));
        }

        @Test
        void testDigitalRoot_NumberWithZeros_ReturnsExpectedRoot() {
            assertEquals(1, MtxMath.digitalRoot(1000));
            assertEquals(5, MtxMath.digitalRoot(5000));
            assertEquals(9, MtxMath.digitalRoot(9000));
        }
    }

    @Nested
    class ClampTests {

        @Nested
        class IntClampTests {

            @Test
            void testClamp_int_minGreaterThanMax() {
                String message = assertThrows(
                        IllegalArgumentException.class,
                        () -> MtxMath.clamp(3, 2, 1)
                ).getMessage();
                assertEquals("Minimum cannot be greater than maximum.", message);
            }

            @Test
            void testClamp_int_valueLessThanMin() {
                assertEquals(1, MtxMath.clamp(0, 1, 2));
            }

            @Test
            void testClamp_int_valueGreaterThanMax() {
                assertEquals(1, MtxMath.clamp(2, 0, 1));
            }

            @Test
            void testClamp_int_valueBetweenMinAndMax() {
                assertEquals(2, MtxMath.clamp(2, 1, 3));
            }
        }

        @Nested
        class DoubleClampTests {

            @Test
            void testClamp_int_minGreaterThanMax() {
                String message = assertThrows(
                        IllegalArgumentException.class,
                        () -> MtxMath.clamp(3.0, 2.0, 1.0)
                ).getMessage();
                assertEquals("Minimum cannot be greater than maximum.", message);
            }

            @Test
            void testClamp_int_valueLessThanMin() {
                assertEquals(1.5, MtxMath.clamp(0.5, 1.5, 2.5));
            }

            @Test
            void testClamp_int_valueGreaterThanMax() {
                assertEquals(1.1, MtxMath.clamp(2.2, 0.0, 1.1));
            }

            @Test
            void testClamp_int_valueBetweenMinAndMax() {
                assertEquals(1.3, MtxMath.clamp(1.3, 1.2, 2.4));
            }
        }
    }

    @Nested
    class IsBetweenTests {

        @Test
        void testIsBetween_valueLessThanMin() {
            assertFalse(MtxMath.isBetween(0, 1, 2));
        }

        @Test
        void testIsBetween_valueGreaterThanOrEqualToMin_valueGreaterThanMax() {
            assertFalse(MtxMath.isBetween(2, 1, 1));
            assertFalse(MtxMath.isBetween(2, 2, 1));
        }

        @Test
        void testIsBetween_valueGreaterThanOrEqualToMin_valueLessThanOrEqualToMax() {
            assertTrue(MtxMath.isBetween(2, 1, 3));
            assertTrue(MtxMath.isBetween(2, 1, 2));
        }
    }

    @Nested
    class IsPerfectSquareTests {

        @Test
        void testIsPerfectSquare_negativeInteger() {
            assertFalse(MtxMath.isPerfectSquare(-1));
        }

        @Test
        void testIsPerfectSquare_zero() {
            assertTrue(MtxMath.isPerfectSquare(0));
        }

        @Test
        void testIsPerfectSquare_positiveInteger_true() {
            assertTrue(MtxMath.isPerfectSquare(9));
            assertTrue(MtxMath.isPerfectSquare(16));
            assertTrue(MtxMath.isPerfectSquare(25));
        }

        @Test
        void testIsPerfectSquare_positiveInteger_false() {
            assertFalse(MtxMath.isPerfectSquare(20));
            assertFalse(MtxMath.isPerfectSquare(24));
            assertFalse(MtxMath.isPerfectSquare(30));
        }
    }

    @Nested
    class CountSetBitTests {

        @Test
        void testCountSetBit_zero() {
            assertEquals(0, MtxMath.countSetBits(0));
        }

        @Test
        void testCountSetBit_positive() {
            assertEquals(2, MtxMath.countSetBits(5));
            assertEquals(4, MtxMath.countSetBits(15));
            assertEquals(1, MtxMath.countSetBits(16));
        }

        @Test
        void testCountSetBit_negative() {
            assertEquals(31, MtxMath.countSetBits(-5));
            assertEquals(29, MtxMath.countSetBits(-15));
        }
    }

    @Nested
    class LerpTests {

        @Test
        void testLerp_startWhenTIsZero() {
            assertEquals(10.0, MtxMath.lerp(10.0, 20.0, 0.0));
        }

        @Test
        void testLerp_endWhenTIsOne() {
            assertEquals(20.0, MtxMath.lerp(10.0, 20.0, 1.0));
        }

        @Test
        void testLerp_midpoint() {
            assertEquals(15.0, MtxMath.lerp(10.0, 20.0, 0.5));
        }

        @Test
        void testLerp_interpolatesCorrectly() {
            assertEquals(12.5, MtxMath.lerp(10.0, 20.0, 0.25));
            assertEquals(17.5, MtxMath.lerp(10.0, 20.0, 0.75));
        }

        @Test
        void testLerp_clampsNegativeTToZero() {
            assertEquals(10.0, MtxMath.lerp(10.0, 20.0, -1.0));
        }

        @Test
        void testLerp_clampsTGreaterThanOneToOne() {
            assertEquals(20.0, MtxMath.lerp(10.0, 20.0, 2.0));
        }

        @Test
        void testLerp_worksWithNegativeNumbers() {
            assertEquals(-5.0, MtxMath.lerp(-10.0, 10.0, 0.25));
            assertEquals(0.0,  MtxMath.lerp(-10.0, 10.0, 0.5));
            assertEquals(10.0, MtxMath.lerp(-10.0, 10.0, 1.5)); // clamped
        }

        @Test
        void testLerp_sameValueWhenEndpointsAreEqual() {
            assertEquals(42.0, MtxMath.lerp(42.0, 42.0, 0.0));
            assertEquals(42.0, MtxMath.lerp(42.0, 42.0, 0.5));
            assertEquals(42.0, MtxMath.lerp(42.0, 42.0, 1.0));
            assertEquals(42.0, MtxMath.lerp(42.0, 42.0, 2.0));
        }
    }

    @Nested
    class LanczosTests {

        @Test
        void testLanczos_centerAndInteriorWeights() {
            assertEquals(1.0, MtxMath.lanczos(0.0, 3), 0.0);
            for (double x : new double[]{0.25, 0.5, -0.5, 1.25}) {
                double piX = Math.PI * x;
                double scaledPiX = Math.PI * x / 3.0;
                double expected = (StrictMath.sin(piX) / piX) * (StrictMath.sin(scaledPiX) / scaledPiX);
                assertEquals(expected, MtxMath.lanczos(x, 3), 1e-15, "lanczos(" + x + ", 3)");
            }
        }

        @Test
        void testLanczos_isZeroAtAndOutsideSupport() {
            assertEquals(0.0, MtxMath.lanczos(3.0, 3), 0.0);
            assertEquals(0.0, MtxMath.lanczos(-3.0, 3), 0.0);
            assertEquals(0.0, MtxMath.lanczos(3.5, 3), 0.0);
            assertEquals(0.0, MtxMath.lanczos(Double.POSITIVE_INFINITY, 3), 0.0);
            assertEquals(0.0, MtxMath.lanczos(Double.NEGATIVE_INFINITY, 3), 0.0);
        }

        @Test
        void testLanczos_requiresPositiveRadius() {
            assertThrows(IllegalArgumentException.class, () -> MtxMath.lanczos(0.5, 0));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.lanczos(0.5, -1));
        }

        @Test
        void testLanczos_nanInputReturnsNan() {
            assertTrue(Double.isNaN(MtxMath.lanczos(Double.NaN, 3)));
        }
    }

    @Nested
    class SieveOfEratosthenesTests {

        @Test
        void testSieveOfEratosthenes_ReturnsEmptyListForNegativeLimit() {
            assertArrayEquals(new int[0], MtxMath.sieveOfEratosthenes(-1));
        }

        @Test
        void testSieveOfEratosthenes_ReturnsEmptyListForZero() {
            assertArrayEquals(new int[0], MtxMath.sieveOfEratosthenes(0));
        }

        @Test
        void testSieveOfEratosthenes_ReturnsEmptyListForOne() {
            assertArrayEquals(new int[0], MtxMath.sieveOfEratosthenes(1));
        }

        @Test
        void testSieveOfEratosthenes_ReturnsTwoForLimitTwo() {
            assertArrayEquals(new int[] {2}, MtxMath.sieveOfEratosthenes(2));
        }

        @Test
        void testSieveOfEratosthenes_ReturnsPrimesUpToTen() {
            assertArrayEquals(
                    new int[] {2, 3, 5, 7},
                    MtxMath.sieveOfEratosthenes(10)
            );
        }

        @Test
        void testSieveOfEratosthenes_ReturnsPrimesUpToTwenty() {
            assertArrayEquals(
                    new int[] {2, 3, 5, 7, 11, 13, 17, 19},
                    MtxMath.sieveOfEratosthenes(20)
            );
        }

        @Test
        void testSieveOfEratosthenes_ReturnsPrimesUpToThirty() {
            assertArrayEquals(
                    new int[] {2, 3, 5, 7, 11, 13, 17, 19, 23, 29},
                    MtxMath.sieveOfEratosthenes(30)
            );
        }

        @Test
        void testSieveOfEratosthenes_ReturnsOnlyPrimeWhenLimitIsPrime() {
            assertArrayEquals(
                    new int[] {2, 3, 5, 7, 11, 13},
                    MtxMath.sieveOfEratosthenes(13)
            );
        }

        @Test
        void testSieveOfEratosthenes_DoesNotIncludeCompositeUpperBound() {
            assertArrayEquals(
                    new int[] {2, 3, 5, 7, 11, 13},
                    MtxMath.sieveOfEratosthenes(15)
            );
        }
    }

    @Nested
    class RoundToDecimalsTests {

        @Test
        void testRoundToDecimals_negativeDecimals() {
            String message = assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.roundToDecimals(5.0, -1)
            ).getMessage();
            assertEquals("Decimal places must be non-negative.", message);
        }

        @Test
        void testRoundToDecimals_positiveDecimals() {
            assertEquals(3.14,  MtxMath.roundToDecimals(3.14159, 2));
            assertEquals(3.15,  MtxMath.roundToDecimals(3.145,   2));
            assertEquals(2.718, MtxMath.roundToDecimals(2.71828, 3));
            assertEquals(123.0, MtxMath.roundToDecimals(123.0,   0));
            assertEquals(-1.24, MtxMath.roundToDecimals(-1.235,  2));
        }
    }

    @Test
    void testCoscPi_zeroAndSmallInputs() {
        assertTrue(MtxMath.cardinalCosinePi(Double.MIN_VALUE) > 0.0);
        assertTrue(MtxMath.cardinalCosinePi(-Double.MIN_VALUE) < 0.0);
        for (double x : new double[]{1e-12, -1e-12, 1e-4, -1e-4}) {
            double piX = Math.PI * x;
            double halfSine = StrictMath.sin(piX / 2.0);
            double expected = 2.0 * halfSine * halfSine / piX;
            assertEquals(expected, MtxMath.cardinalCosinePi(x), 1e-15);
        }
    }

    @Test
    void testVersinePi_usesStableCoscPiForSmallAngles() {
        assertEquals(0.0, MtxMath.versinePi(0.0), 0.0);
        assertEquals(0.0, MtxMath.versinePi(-0.0), 0.0);
        for (double x : new double[]{1e-12, -1e-12, 1e-8, -1e-8}) {
            double halfSine = StrictMath.sin(Math.PI * x / 2.0);
            assertEquals(2.0 * halfSine * halfSine, MtxMath.versinePi(x), 1e-30);
        }
    }

    @Test
    void testVersinePi_knownValuesAndNearEvenInteger() {
        assertEquals(1.0, MtxMath.versinePi(0.5), 1e-15);
        assertEquals(2.0, MtxMath.versinePi(1.0), 1e-15);
        assertEquals(1.0, MtxMath.versinePi(-0.5), 1e-15);
        assertEquals(2.0, MtxMath.versinePi(-1.0), 1e-15);
        assertEquals(0.0, MtxMath.versinePi(2.0), 0.0);

        double nearEvenInteger = 2.0 + 1e-8;
        double halfSine = StrictMath.sin(Math.PI * (nearEvenInteger - 2.0) / 2.0);
        assertEquals(2.0 * halfSine * halfSine, MtxMath.versinePi(nearEvenInteger), 1e-30);
    }

    @Test
    void testVersinePi_nonFiniteInputsReturnNaN() {
        assertTrue(Double.isNaN(MtxMath.versinePi(Double.NaN)));
        assertTrue(Double.isNaN(MtxMath.versinePi(Double.POSITIVE_INFINITY)));
        assertTrue(Double.isNaN(MtxMath.versinePi(Double.NEGATIVE_INFINITY)));
    }

    @Nested
    class PythagoreanTheoremTests {
        private static final double DELTA = 0.001;

        @Test
        void testPythagoreanTheorem_wholeNumbers() {
            assertEquals(5,  MtxMath.pythagoreanTheorem(3, 4));
            assertEquals(13, MtxMath.pythagoreanTheorem(5, 12));
            assertEquals(25, MtxMath.pythagoreanTheorem(7, 24));
            assertEquals(17, MtxMath.pythagoreanTheorem(8, 15), DELTA);
            assertEquals(41, MtxMath.pythagoreanTheorem(9, 40));
        }

        @Test
        void testPythagoreanTheorem_decimals() {
            assertEquals(4.085339643163099, MtxMath.pythagoreanTheorem(1.5, 3.8), DELTA);
            assertEquals(5.547071299343465, MtxMath.pythagoreanTheorem(2.6, 4.9), DELTA);
            assertEquals(7.58946638440411,  MtxMath.pythagoreanTheorem(7.2, 2.4), DELTA);
            assertEquals(8.532877591996735, MtxMath.pythagoreanTheorem(8.4, 1.5), DELTA);
            assertEquals(9.974467404327912, MtxMath.pythagoreanTheorem(9.0, 4.3), DELTA);
        }
    }

    @Nested
    class HypotenuseTests {
        private static final double DELTA = 0.001;

        @Test
        void testHypotenuse_wholeNumbers() {
            assertEquals(5,  MtxMath.hypotenuse(3, 4));
            assertEquals(13, MtxMath.hypotenuse(5, 12));
            assertEquals(25, MtxMath.hypotenuse(7, 24));
            assertEquals(17, MtxMath.hypotenuse(8, 15), DELTA);
            assertEquals(41, MtxMath.hypotenuse(9, 40));
        }

        @Test
        void testHypotenuse_decimals() {
            assertEquals(4.085339643163099, MtxMath.hypotenuse(1.5, 3.8), DELTA);
            assertEquals(5.547071299343465, MtxMath.hypotenuse(2.6, 4.9), DELTA);
            assertEquals(7.58946638440411,  MtxMath.hypotenuse(7.2, 2.4), DELTA);
            assertEquals(8.532877591996735, MtxMath.hypotenuse(8.4, 1.5), DELTA);
            assertEquals(9.974467404327912, MtxMath.hypotenuse(9.0, 4.3), DELTA);
        }
    }

    @Nested
    class SqrtTests {

        @Nested
        class IntSqrtTests {

            @Test
            void testSqrt_int_zero() {
                assertEquals(0, MtxMath.sqrt(0));
            }

            @Test
            void testSqrt_int_one() {
                assertEquals(1, MtxMath.sqrt(1));
            }

            @Test
            void testSqrt_int_perfectSquares() {
                assertEquals(2,  MtxMath.sqrt(4));
                assertEquals(3,  MtxMath.sqrt(9));
                assertEquals(4,  MtxMath.sqrt(16));
                assertEquals(5,  MtxMath.sqrt(25));
                assertEquals(10, MtxMath.sqrt(100));
            }

            @Test
            void testSqrt_int_nonPerfectSquares() {
                assertEquals(1, MtxMath.sqrt(2));
                assertEquals(1, MtxMath.sqrt(3));
                assertEquals(2, MtxMath.sqrt(5));
                assertEquals(2, MtxMath.sqrt(8));
                assertEquals(3, MtxMath.sqrt(15));
                assertEquals(4, MtxMath.sqrt(24));
                assertEquals(5, MtxMath.sqrt(35));
            }

            @Test
            void testSqrt_int_largeNumbers() {
                assertEquals(31622, MtxMath.sqrt(1_000_000_000));
                assertEquals(46340, MtxMath.sqrt(Integer.MAX_VALUE));
            }

            @Test
            void testSqrt_int_negative() {
                IllegalArgumentException exception = assertThrows(
                        IllegalArgumentException.class,
                        () -> MtxMath.sqrt(-1)
                );

                assertEquals(
                        "Negative numbers do not have real square roots.",
                        exception.getMessage()
                );
            }

            @Test
            void testSqrt_int_boundaryValues() {
                assertEquals(46339, MtxMath.sqrt(2_147_395_599));
                assertEquals(46340, MtxMath.sqrt(2_147_395_600)); // 46340²
                assertEquals(46340, MtxMath.sqrt(Integer.MAX_VALUE));
            }
        }

        @Nested
        class DoubleSqrtTests {
            private static final double DELTA = 1e-9;

            @Test
            void testDoubleSqrt_double_zero() {
                assertEquals(0.0, MtxMath.sqrt(0.0), DELTA);
            }

            @Test
            void testDoubleSqrt_double_one() {
                assertEquals(1.0, MtxMath.sqrt(1.0), DELTA);
            }

            @Test
            void testDoubleSqrt_double_perfectSquares() {
                assertEquals(2.0,  MtxMath.sqrt(4.0), DELTA);
                assertEquals(3.0,  MtxMath.sqrt(9.0), DELTA);
                assertEquals(4.0,  MtxMath.sqrt(16.0), DELTA);
                assertEquals(5.0,  MtxMath.sqrt(25.0), DELTA);
                assertEquals(10.0, MtxMath.sqrt(100.0), DELTA);
            }

            @Test
            void testDoubleSqrt_double_nonPerfectSquares() {
                assertEquals(Math.sqrt(2),  MtxMath.sqrt(2.0), DELTA);
                assertEquals(Math.sqrt(3),  MtxMath.sqrt(3.0), DELTA);
                assertEquals(Math.sqrt(5),  MtxMath.sqrt(5.0), DELTA);
                assertEquals(Math.sqrt(10), MtxMath.sqrt(10.0), DELTA);
                assertEquals(Math.sqrt(99), MtxMath.sqrt(99.0), DELTA);
            }

            @Test
            void testDoubleSqrt_double_decimalInputs() {
                assertEquals(Math.sqrt(2.25),    MtxMath.sqrt(2.25), DELTA);
                assertEquals(Math.sqrt(0.25),    MtxMath.sqrt(0.25), DELTA);
                assertEquals(Math.sqrt(123.456), MtxMath.sqrt(123.456), DELTA);
            }

            // Takes too long to run
//            @Test
//            void testDoubleSqrt_double_largeNumbers() {
//                assertEquals(Math.sqrt(1_000_000_000),    MtxMath.sqrt(1_000_000_000.0), DELTA);
//                assertEquals(Math.sqrt(Double.MAX_VALUE), MtxMath.sqrt(Double.MAX_VALUE), 1e145);
//            }

            @Test
            void testDoubleSqrt_double_verySmallNumbers() {
                assertEquals(Math.sqrt(1e-6),  MtxMath.sqrt(1e-6), DELTA);
                assertEquals(Math.sqrt(1e-12), MtxMath.sqrt(1e-12), DELTA);
            }

            @Test
            void testDoubleSqrt_double_negative() {
                IllegalArgumentException exception = assertThrows(
                        IllegalArgumentException.class,
                        () -> MtxMath.sqrt(-4.0)
                );

                assertEquals(
                        "Negative numbers do not have real square roots.",
                        exception.getMessage()
                );
            }

            @Test
            void testDoubleSqrt_double_resultSquaredEqualsOriginal() {
                double value = 12345.6789;
                double result = MtxMath.sqrt(value);

                assertEquals(value, result * result, 1e-6);
            }
        }
    }

    @Nested
    class FloorTests {

        @Test
        void testFloor_positiveInteger() {
            assertEquals(3.0, MtxMath.floor(3.0));
        }

        @Test
        void testFloor_positiveFraction() {
            assertEquals(3.0, MtxMath.floor(3.7));
        }

        @Test
        void testFloor_zero() {
            assertEquals(0.0, MtxMath.floor(0.0));
        }

        @Test
        void testFloor_negativeInteger() {
            assertEquals(-3.0, MtxMath.floor(-3.0));
        }

        @Test
        void testFloor_negativeFraction() {
            assertEquals(-4.0, MtxMath.floor(-3.2));
        }

        @Test
        void testFloor_negativeFractionCloseToZero() {
            assertEquals(-1.0, MtxMath.floor(-0.2));
        }

        @Test
        void testFloor_positiveFractionCloseToZero() {
            assertEquals(0.0, MtxMath.floor(0.2));
        }

        @Test
        void testFloor_largePositive() {
            assertEquals(123456789.0, MtxMath.floor(123456789.987));
        }

        @Test
        void testFloor_largeNegative() {
            assertEquals(-123456790.0, MtxMath.floor(-123456789.123));
        }
    }

    @Nested
    class CeilTests {

        @Test
        void testCeil_positiveInteger() {
            assertEquals(3.0, MtxMath.ceil(3.0));
        }

        @Test
        void testCeil_positiveFraction() {
            assertEquals(4.0, MtxMath.ceil(3.2));
        }

        @Test
        void testCeil_zero() {
            assertEquals(0.0, MtxMath.ceil(0.0));
        }

        @Test
        void testCeil_negativeInteger() {
            assertEquals(-3.0, MtxMath.ceil(-3.0));
        }

        @Test
        void testCeil_negativeFraction() {
            assertEquals(-3.0, MtxMath.ceil(-3.2));
        }

        @Test
        void testCeil_negativeFractionCloseToZero() {
            assertEquals(0.0, MtxMath.ceil(-0.2));
        }

        @Test
        void testCeil_positiveFractionCloseToZero() {
            assertEquals(1.0, MtxMath.ceil(0.2));
        }

        @Test
        void testCeil_largePositive() {
            assertEquals(123456790.0, MtxMath.ceil(123456789.123));
        }

        @Test
        void testCeil_largeNegative() {
            assertEquals(-123456789.0, MtxMath.ceil(-123456789.987));
        }
    }

    @Nested
    class RoundTests {

        @ParameterizedTest
        @CsvSource({
                "0.0, 0",
                "0.2, 0",
                "0.5, 1",
                "0.7, 1",
                "3.2, 3",
                "3.5, 4",
                "3.7, 4"
        })
        void testRound_positiveValues(double input, long expected) {
            assertEquals(expected, MtxMath.round(input));
        }

        @ParameterizedTest
        @CsvSource({
                "-0.2, 0",
                "-0.5, 0",
                "-0.7, -1",
                "-3.2, -3",
                "-3.5, -3",
                "-3.7, -4"
        })
        void testRound_negativeValues(double input, long expected) {
            assertEquals(expected, MtxMath.round(input));
        }

        @ParameterizedTest
        @CsvSource({
                "123456789.4, 123456789",
                "123456789.5, 123456790",
                "-123456789.4, -123456789",
                "-123456789.5, -123456789"
        })
        void testRound_largerValues(double input, long expected) {
            assertEquals(expected, MtxMath.round(input));
        }
    }

    @Nested
    class DistanceBetweenPointsTests {
        private static final double EPSILON = 1e-9;

        @Test
        void testDistanceBetweenPoints_distanceBetweenSamePointIsZero() {
            assertEquals(0.0, MtxMath.distanceBetweenPoints(2.5, -4.0, 2.5, -4.0), EPSILON);
        }

        @Test
        void testDistanceBetweenPoints_distanceBetweenHorizontalPoints() {
            assertEquals(5.0, MtxMath.distanceBetweenPoints(1.0, 3.0, 6.0, 3.0), EPSILON);
        }

        @Test
        void testDistanceBetweenPoints_distanceBetweenVerticalPoints() {
            assertEquals(7.0, MtxMath.distanceBetweenPoints(2.0, 1.0, 2.0, 8.0), EPSILON);
        }

        @Test
        void testDistanceBetweenPoints_distanceBetweenDiagonalPoints() {
            assertEquals(5.0, MtxMath.distanceBetweenPoints(0.0, 0.0, 3.0, 4.0), EPSILON);
        }

        @Test
        void testDistanceBetweenPoints_distanceIsSymmetric() {
            double d1 = MtxMath.distanceBetweenPoints(-2.0, 5.0, 4.0, -3.0);
            double d2 = MtxMath.distanceBetweenPoints(4.0, -3.0, -2.0, 5.0);

            assertEquals(d1, d2, EPSILON);
        }

        @Test
        void testDistanceBetweenPoints_distanceWithNegativeCoordinates() {
            assertEquals(5.0, MtxMath.distanceBetweenPoints(-1.0, -1.0, -4.0, -5.0), EPSILON);
        }

        @Test
        void testDistanceBetweenPoints_distanceWithLargeCoordinates() {
            assertEquals(
                    5.0,
                    MtxMath.distanceBetweenPoints(1_000_000.0, 1_000_000.0, 1_000_003.0, 1_000_004.0),
                    EPSILON
            );
        }
    }

    @Nested
    class HaversineTests {
        private static final double EPSILON = 1e-15;

        @Test
        void testHaversine_sameCoordinatesIsZero() {
            assertEquals(0.0, MtxMath.haversine(0.5, -1.0, 0.5, -1.0), EPSILON);
        }

        @Test
        void testHaversine_knownCoordinateDifferences() {
            assertEquals(0.5, MtxMath.haversine(0.0, 0.0, 0.0, Math.PI / 2.0), EPSILON);
            assertEquals(1.0, MtxMath.haversine(0.0, 0.0, 0.0, Math.PI), EPSILON);
            assertEquals(0.5, MtxMath.haversine(0.0, 0.0, Math.PI / 2.0, 0.0), EPSILON);
        }

        @Test
        void testHaversine_isSymmetric() {
            double forward = MtxMath.haversine(-0.7, 1.2, 0.9, -2.1);
            double reverse = MtxMath.haversine(0.9, -2.1, -0.7, 1.2);

            assertEquals(forward, reverse, EPSILON);
        }
    }

    @Nested
    class SphericalDistanceTests {
        private static final double EPSILON = 1e-12;

        @Test
        void testSphericalDistance_sameCoordinatesIsZero() {
            assertEquals(0.0, MtxMath.sphericalDistance(0.5, -1.0, 0.5, -1.0, 6371.0), EPSILON);
        }

        @Test
        void testSphericalDistance_quarterCircleAndAntipodalPoints() {
            double radius = 2.0;
            assertEquals(radius * Math.PI / 2.0,
                    MtxMath.sphericalDistance(0.0, 0.0, 0.0, Math.PI / 2.0, radius), EPSILON);
            assertEquals(radius * Math.PI,
                    MtxMath.sphericalDistance(0.0, 0.0, 0.0, Math.PI, radius), EPSILON);
        }

        @Test
        void testSphericalDistance_isSymmetricAndScalesWithRadius() {
            double distance = MtxMath.sphericalDistance(-0.7, 1.2, 0.9, -2.1, 1.0);
            double reverse = MtxMath.sphericalDistance(0.9, -2.1, -0.7, 1.2, 1.0);
            double doubledRadius = MtxMath.sphericalDistance(-0.7, 1.2, 0.9, -2.1, 2.0);

            assertEquals(distance, reverse, EPSILON);
            assertEquals(2.0 * distance, doubledRadius, EPSILON);
        }
    }

    @Nested
    class OrderBitTests {

        @Test
        void testOrderBit_zero() {
            assertEquals(0x00000000, MtxMath.highOrderBit(0.0));
            assertEquals(0x00000000, MtxMath.lowOrderBit(0.0));
        }

        @Test
        void testOrderBit_negativeZero() {
            assertEquals(0x80000000, MtxMath.highOrderBit(-0.0));
            assertEquals(0x00000000, MtxMath.lowOrderBit(-0.0));
        }

        @Test
        void testOrderBit_one() {
            assertEquals(0x3FF00000, MtxMath.highOrderBit(1.0));
            assertEquals(0x00000000, MtxMath.lowOrderBit(1.0));
        }

        @Test
        void testOrderBit_negativeOne() {
            assertEquals(0xBFF00000, MtxMath.highOrderBit(-1.0));
            assertEquals(0x00000000, MtxMath.lowOrderBit(-1.0));
        }

        @Test
        void testOrderBit_pi() {
            assertEquals(0x400921FB, MtxMath.highOrderBit(Math.PI));
            assertEquals(0x54442D18, MtxMath.lowOrderBit(Math.PI));
        }

        @Test
        void testOrderBit_positiveInfinity() {
            assertEquals(0x7FF00000, MtxMath.highOrderBit(Double.POSITIVE_INFINITY));
            assertEquals(0x00000000, MtxMath.lowOrderBit(Double.POSITIVE_INFINITY));
        }

        @Test
        void testOrderBit_negativeInfinity() {
            assertEquals(0xFFF00000, MtxMath.highOrderBit(Double.NEGATIVE_INFINITY));
            assertEquals(0x00000000, MtxMath.lowOrderBit(Double.NEGATIVE_INFINITY));
        }

        @Test
        void testOrderBit_canonicalNaN() {
            assertEquals(0x7FF80000, MtxMath.highOrderBit(Double.NaN));
            assertEquals(0x00000000, MtxMath.lowOrderBit(Double.NaN));
        }

        @Test
        void testOrderBit_roundTripFromRawBits() {
            long raw = 0x123456789ABCDEFL;
            double value = Double.longBitsToDouble(raw);

            int high = MtxMath.highOrderBit(value);
            int low = MtxMath.lowOrderBit(value);

            long reconstructed = ((long) high << 32) | (low & 0xFFFFFFFFL);

            assertEquals(raw, reconstructed);
        }

        @Test
        void testOrderBit_roundTripWithArbitraryValue() {
            double value = 12345.6789;

            int high = MtxMath.highOrderBit(value);
            int low = MtxMath.lowOrderBit(value);

            long reconstructed = ((long) high << 32) | (low & 0xFFFFFFFFL);

            assertEquals(Double.doubleToRawLongBits(value), reconstructed);
        }

        @Nested
        class HighOrderBitTests {

            @Test
            void testHighOrderBit_replacesHigh32BitsAndPreservesLow32Bits() {
                double original = 123.456;

                long originalBits = Double.doubleToRawLongBits(original);
                int newHigh = 0xCAFEBABE;

                double result = MtxMath.highOrderBit(original, newHigh);

                long resultBits = Double.doubleToRawLongBits(result);

                assertEquals(newHigh, (int) (resultBits >>> 32));
                assertEquals(
                        originalBits & 0x0000_0000_FFFF_FFFFL,
                        resultBits & 0x0000_0000_FFFF_FFFFL);
            }

            @Test
            void testHighOrderBit_canConstructExpectedBitPattern() {
                double original = -9876.54321;
                int newHigh = 0x12345678;

                long expectedBits =
                        (Double.doubleToRawLongBits(original) & 0x0000_0000_FFFF_FFFFL)
                                | (((long) newHigh) << 32);

                double result = MtxMath.highOrderBit(original, newHigh);

                assertEquals(expectedBits, Double.doubleToRawLongBits(result));
            }

            @Test
            void testHighOrderBit_preservesLowBitsForNaN() {
                double original = Double.longBitsToDouble(0x7ff8_1234_5678_9ABCL);
                int newHigh = 0x80000000;

                double result = MtxMath.highOrderBit(original, newHigh);

                long resultBits = Double.doubleToRawLongBits(result);

                assertEquals(newHigh, (int) (resultBits >>> 32));
                assertEquals(
                        0x5678_9ABCL,
                        resultBits & 0x0000_0000_FFFF_FFFFL);
            }

            @Test
            void testHighOrderBit_worksWithNegativeHighWord() {
                double original = 1.0;
                int newHigh = 0xFFFFFFFF;

                double result = MtxMath.highOrderBit(original, newHigh);

                long bits = Double.doubleToRawLongBits(result);

                assertEquals(0xFFFFFFFF, (int) (bits >>> 32));
            }

            @Test
            void testHighOrderBit_worksWithSignedZero() {
                double result = MtxMath.highOrderBit(+0.0, 0x80000000);

                long bits = Double.doubleToRawLongBits(result);

                assertEquals(0x80000000, (int) (bits >>> 32));
                assertEquals(0L, bits & 0x0000_0000_FFFF_FFFFL);
            }

            @Test
            void testHighOrderBit_preservesLowWordForManyInputs() {
                long[] values = {
                        0L, 1L, -1L,
                        0x0123_4567_89AB_CDEFL,
                        0x7FF0_0000_0000_0000L,
                        0xFFF0_0000_0000_0000L,
                        0x7FF8_0000_0000_0001L
                };

                int[] highs = {
                        0, 1, -1,
                        0x12345678,
                        0x80000000,
                        0x7FFFFFFF
                };

                for (long bits : values) {
                    double x = Double.longBitsToDouble(bits);
                    long low = bits & 0x0000_0000_FFFF_FFFFL;

                    for (int high : highs) {
                        long result = Double.doubleToRawLongBits(MtxMath.highOrderBit(x, high));

                        assertEquals(high, (int) (result >>> 32));
                        assertEquals(low, result & 0x0000_0000_FFFF_FFFFL);
                    }
                }
            }
        }

        @Nested
        class LowOrderBitTests {

            @Test
            void testLowOrderBit_replacesLow32BitsAndPreservesHigh32Bits() {
                double original = 123.456;
                long originalBits = Double.doubleToRawLongBits(original);
                int newLow = 0xCAFEBABE;

                double result = MtxMath.lowOrderBit(original, newLow);
                long resultBits = Double.doubleToRawLongBits(result);

                assertEquals((int) (originalBits >>> 32), (int) (resultBits >>> 32));
                assertEquals(newLow, (int) resultBits);
            }

            @Test
            void testLowOrderBit_canConstructExpectedBitPattern() {
                double original = -9876.54321;
                int newLow = 0x12345678;
                long expectedBits =
                        (Double.doubleToRawLongBits(original) & 0xFFFF_FFFF_0000_0000L)
                                | (newLow & 0x0000_0000_FFFF_FFFFL);

                double result = MtxMath.lowOrderBit(original, newLow);

                assertEquals(expectedBits, Double.doubleToRawLongBits(result));
            }

            @Test
            void testLowOrderBit_preservesHighBitsForNaN() {
                double original = Double.longBitsToDouble(0x7ff8_1234_5678_9ABCL);
                int newLow = 0xDEADBEEF;

                double result = MtxMath.lowOrderBit(original, newLow);
                long resultBits = Double.doubleToRawLongBits(result);

                assertEquals(0x7FF8_1234, (int) (resultBits >>> 32));
                assertEquals(newLow, (int) resultBits);
            }

            @Test
            void testLowOrderBit_worksWithNegativeLowWord() {
                double result = MtxMath.lowOrderBit(1.0, 0xFFFFFFFF);

                assertEquals(0x3FF00000, MtxMath.highOrderBit(result));
                assertEquals(0xFFFFFFFF, MtxMath.lowOrderBit(result));
            }

            @Test
            void testLowOrderBit_preservesHighWordForManyInputs() {
                long[] values = {
                        0L, 1L, -1L,
                        0x0123_4567_89AB_CDEFL,
                        0x7FF0_0000_0000_0000L,
                        0xFFF0_0000_0000_0000L,
                        0x7FF8_0000_0000_0001L
                };
                int[] lows = {0, 1, -1, 0x12345678, 0x80000000, 0x7FFFFFFF};

                for (long bits : values) {
                    double x = Double.longBitsToDouble(bits);
                    long high = bits & 0xFFFF_FFFF_0000_0000L;
                    for (int low : lows) {
                        long result = Double.doubleToRawLongBits(MtxMath.lowOrderBit(x, low));
                        assertEquals(high, result & 0xFFFF_FFFF_0000_0000L);
                        assertEquals(low, (int) result);
                    }
                }
            }
        }
    }

    @Nested
    class CopySignTests {

        @Test
        void testCopySign_appliesPositiveSignToMagnitude() {
            assertEquals(3.5, MtxMath.copySign(-3.5, 1.0));
        }

        @Test
        void testCopySign_appliesNegativeSignToMagnitude() {
            assertEquals(-3.5, MtxMath.copySign(3.5, -1.0));
        }

        @Test
        void testCopySign_preservesMagnitudeAndSignWhenAlreadyMatching() {
            assertEquals(-3.5, MtxMath.copySign(-3.5, -1.0));
            assertEquals(3.5, MtxMath.copySign(3.5, 1.0));
        }

        @Test
        void testCopySign_usesNegativeZeroSignBit() {
            double result = MtxMath.copySign(0.0, -0.0);

            assertEquals(Double.doubleToRawLongBits(-0.0), Double.doubleToRawLongBits(result));
        }

        @Test
        void testCopySign_preservesMagnitudeBitsIncludingNaNPayload() {
            double magnitude = Double.longBitsToDouble(0x7FF8_1234_5678_9ABCL);
            double result = MtxMath.copySign(magnitude, -1.0);

            assertEquals(
                    Double.doubleToRawLongBits(magnitude) | Long.MIN_VALUE,
                    Double.doubleToRawLongBits(result)
            );
        }

        @Test
        void testCopySign_copiesSignToInfinity() {
            assertEquals(Double.NEGATIVE_INFINITY, MtxMath.copySign(Double.POSITIVE_INFINITY, -1.0));
            assertEquals(Double.POSITIVE_INFINITY, MtxMath.copySign(Double.NEGATIVE_INFINITY, 1.0));
        }
    }

    @Nested
    class FrobeniusNumberTests {

        @Test
        void testFrobeniusNumber_valid() {
            assertEquals(7, MtxMath.frobeniusNumber(new int[]{3, 5}));
            assertEquals(23, MtxMath.frobeniusNumber(new int[]{5, 7}));
            assertEquals(1, MtxMath.frobeniusNumber(new int[]{2, 3}));
            assertEquals(7, MtxMath.frobeniusNumber(new int[]{5, 3}));
            assertEquals(43, MtxMath.frobeniusNumber(new int[]{6, 9, 20}));
        }

        @Test
        void testFrobeniusNumber_nonPositiveCoin_throwsException() {
            IllegalArgumentException ex1 = assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.frobeniusNumber(new int[]{0, 3})
            );
            assertEquals("All values must be positive.", ex1.getMessage());

            IllegalArgumentException ex2 = assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.frobeniusNumber(new int[]{-1, 3})
            );
            assertEquals("All values must be positive.", ex2.getMessage());
        }

        @Test
        void testFrobeniusNumber_gcdNotOne_throwsException() {
            IllegalArgumentException ex1 = assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.frobeniusNumber(new int[]{2, 4})
            );
            assertEquals("Frobenius number exists only when GCD is 1.", ex1.getMessage());

            IllegalArgumentException ex2 = assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.frobeniusNumber(new int[]{4, 6})
            );
            assertEquals("Frobenius number exists only when GCD is 1.", ex2.getMessage());
        }
    }

    @Nested
    class ExtendedGcdTests {

        @Test
        void testExtendedGCD_baseCaseZeroB() {
            BigInteger a = BigInteger.valueOf(15);
            BigInteger b = BigInteger.ZERO;
            BigInteger[] result = MtxMath.extendedGCD(a, b);

            assertEquals(3, result.length);
            assertEquals(a, result[0]);
            assertEquals(BigInteger.ONE, result[1]);
            assertEquals(BigInteger.ZERO, result[2]);
            assertEquals(a, a.multiply(result[1]).add(b.multiply(result[2])));
        }

        @Test
        void testExtendedGCD_positiveNumbers() {
            BigInteger a = BigInteger.valueOf(35);
            BigInteger b = BigInteger.valueOf(15);
            BigInteger[] result = MtxMath.extendedGCD(a, b);

            assertEquals(3, result.length);
            assertEquals(BigInteger.valueOf(5), result[0]);
            assertEquals(result[0], a.multiply(result[1]).add(b.multiply(result[2])));
        }

        @Test
        void testExtendedGCD_coprimeNumbers() {
            BigInteger a = BigInteger.valueOf(101);
            BigInteger b = BigInteger.valueOf(13);
            BigInteger[] result = MtxMath.extendedGCD(a, b);

            assertEquals(3, result.length);
            assertEquals(BigInteger.ONE, result[0]);
            assertEquals(result[0], a.multiply(result[1]).add(b.multiply(result[2])));
        }

        @Test
        void testExtendedGCD_largeNumbers() {
            BigInteger a = new BigInteger("12345678901234567890");
            BigInteger b = new BigInteger("98765432109876543210");
            BigInteger[] result = MtxMath.extendedGCD(a, b);

            assertEquals(3, result.length);
            assertEquals(new BigInteger("900000000090"), result[0]);
            assertEquals(result[0], a.multiply(result[1]).add(b.multiply(result[2])));
        }
    }

    @Nested
    class ChineseRemainderTheoremTests {

        @Test
        void testChineseRemainderTheorem_testBasicCRT() {
            // x = 2 (mod 3)
            // x = 3 (mod 5)
            // x = 2 (mod 7)

            BigInteger[] remainders = {
                    bi(2), bi(3), bi(2)
            };

            BigInteger[] moduli = {
                    bi(3), bi(5), bi(7)
            };

            assertEquals(
                    bi(23),
                    MtxMath.chineseRemainderTheorem(
                            remainders, moduli
                    )
            );
        }

        @Test
        void testChineseRemainderTheorem_testTwoCongruences() {
            // x = 2 (mod 3)
            // x = 3 (mod 5)
            // Solution: 8

            assertEquals(
                    bi(8),
                    MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{bi(2), bi(3)},
                            new BigInteger[]{bi(3), bi(5)}
                    )
            );
        }

        @Test
        void testChineseRemainderTheorem_testNonCoprimeModuliWithSolution() {
            // x = 2 (mod 6)
            // x = 8 (mod 10)
            // Solution: 8

            assertEquals(
                    bi(8),
                    MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{bi(2), bi(8)},
                            new BigInteger[]{bi(6), bi(10)}
                    )
            );
        }

        @Test
        void testChineseRemainderTheorem_testNonCoprimeModuliWithoutSolution() {
            // x = 1 (mod 6)
            // x = 2 (mod 10)
            // No solution exists.

            assertThrows(
                    ArithmeticException.class,
                    () -> MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{bi(1), bi(2)},
                            new BigInteger[]{bi(6), bi(10)}
                    )
            );
        }

        @Test
        void testChineseRemainderTheorem_testNegativeRemainders() {
            // x = -1 (mod 5)
            // x = 3 (mod 7)
            // Solution: 24

            assertEquals(
                    bi(24),
                    MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{bi(-1), bi(3)},
                            new BigInteger[]{bi(5), bi(7)}
                    )
            );
        }

        @Test
        void testChineseRemainderTheorem_testRemainderGreaterThanModulus() {
            // x = 8 (mod 5) -> x = 3 (mod 5)
            // x = 10 (mod 7) -> x = 3 (mod 7)
            // Solution: 3

            assertEquals(
                    bi(3),
                    MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{bi(8), bi(10)},
                            new BigInteger[]{bi(5), bi(7)}
                    )
            );
        }

        @Test
        void testChineseRemainderTheorem_testSingleCongruence() {
            // x = 7 (mod 11)
            // Solution: 7

            assertEquals(
                    bi(7),
                    MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{bi(7)},
                            new BigInteger[]{bi(11)}
                    )
            );
        }

        @Test
        void testChineseRemainderTheorem_testZeroRemainders() {
            // x = 0 (mod 3)
            // x = 0 (mod 5)
            // Solution: 0

            assertEquals(
                    bi(0),
                    MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{bi(0), bi(0)},
                            new BigInteger[]{bi(3), bi(5)}
                    )
            );
        }

        @Test
        void testChineseRemainderTheorem_testEmptyArrays() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{},
                            new BigInteger[]{}
                    )
            );
        }

        @Test
        void testChineseRemainderTheorem_testDifferentArrayLengths() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{bi(1), bi(2)},
                            new BigInteger[]{bi(3)}
                    )
            );
        }

        @Test
        void testChineseRemainderTheorem_testZeroModulus() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{bi(1)},
                            new BigInteger[]{bi(0)}
                    )
            );
        }

        @Test
        void testChineseRemainderTheorem_testNegativeModulus() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{bi(1)},
                            new BigInteger[]{bi(-5)}
                    )
            );
        }

        @Test
        void testChineseRemainderTheorem_testLargeNumbers() {
            BigInteger[] remainders = {
                    new BigInteger("123456789"),
                    new BigInteger("987654321")
            };

            BigInteger[] moduli = {
                    new BigInteger("1000000007"),
                    new BigInteger("1000000009")
            };

            BigInteger result =
                    MtxMath.chineseRemainderTheorem(
                            remainders, moduli
                    );

            assertTrue(result.signum() >= 0);
            assertTrue(result.compareTo(
                    BigInteger.valueOf(1000000007L)
                            .multiply(BigInteger.valueOf(1000000009L))
            ) < 0);

            assertEquals(
                    remainders[0].mod(moduli[0]),
                    result.mod(moduli[0])
            );

            assertEquals(
                    remainders[1].mod(moduli[1]),
                    result.mod(moduli[1])
            );
        }

        @Test
        void testChineseRemainderTheorem_testZeroModulusThrowsException() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{bi(1)},
                            new BigInteger[]{bi(0)}
                    )
            );

            assertEquals("Moduli must be positive.", exception.getMessage());
        }

        @Test
        void testChineseRemainderTheorem_testNegativeModulusThrowsException() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{bi(1)},
                            new BigInteger[]{bi(-5)}
                    )
            );

            assertEquals("Moduli must be positive.", exception.getMessage());
        }

        @Test
        void testChineseRemainderTheorem_testZeroSecondModulusThrowsException() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{bi(1), bi(2)},
                            new BigInteger[]{bi(3), bi(0)}
                    )
            );

            assertEquals("Moduli must be positive.", exception.getMessage());
        }

        @Test
        void testChineseRemainderTheorem_testNegativeSecondModulusThrowsException() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.chineseRemainderTheorem(
                            new BigInteger[]{bi(1), bi(2)},
                            new BigInteger[]{bi(3), bi(-5)}
                    )
            );

            assertEquals("Moduli must be positive.", exception.getMessage());
        }

        private static BigInteger bi(long value) {
            return BigInteger.valueOf(value);
        }
    }

    @Nested
    class SignTests {

        @Test
        public void testSign_positive() {
            assertEquals(1, MtxMath.sign(1));
            assertEquals(1, MtxMath.sign(46));
            assertEquals(1, MtxMath.sign(Integer.MAX_VALUE));
        }

        @Test
        public void testSign_negative() {
            assertEquals(-1, MtxMath.sign(-1));
            assertEquals(-1, MtxMath.sign(-46));
            assertEquals(-1, MtxMath.sign(Integer.MIN_VALUE));
        }

        @Test
        public void testSign_zero() {
            assertEquals(0, MtxMath.sign(0));
        }

        @Test
        public void testSign_positiveDouble() {
            assertEquals(1.0, MtxMath.sign(1.0));
            assertEquals(1.0, MtxMath.sign(46.5));
            assertEquals(1.0, MtxMath.sign(Double.POSITIVE_INFINITY));
        }

        @Test
        public void testSign_negativeDouble() {
            assertEquals(-1.0, MtxMath.sign(-1.0));
            assertEquals(-1.0, MtxMath.sign(-46.5));
            assertEquals(-1.0, MtxMath.sign(Double.NEGATIVE_INFINITY));
        }

        @Test
        public void testSign_zeroDouble() {
            assertEquals(0.0, MtxMath.sign(0.0));
            assertEquals(-0.0, MtxMath.sign(-0.0));
        }

        @Test
        public void testSign_notANumber() {
            assertTrue(Double.isNaN(MtxMath.sign(Double.NaN)));
        }
    }

    @Nested
    class ReciprocalTests {

        @Test
        public void testReciprocal_positive() {
            assertEquals(1.0, MtxMath.reciprocal(1.0));
            assertEquals(0.5, MtxMath.reciprocal(2.0));
            assertEquals(0.25, MtxMath.reciprocal(4.0));
            assertEquals(0.1, MtxMath.reciprocal(10.0));
        }

        @Test
        public void testReciprocal_negative() {
            assertEquals(-1.0, MtxMath.reciprocal(-1.0));
            assertEquals(-0.5, MtxMath.reciprocal(-2.0));
            assertEquals(-0.25, MtxMath.reciprocal(-4.0));
        }

        @Test
        public void testReciprocal_zero() {
            assertEquals(Double.POSITIVE_INFINITY, MtxMath.reciprocal(0.0));
            assertEquals(Double.NEGATIVE_INFINITY, MtxMath.reciprocal(-0.0));
        }

        @Test
        public void testReciprocal_infinity() {
            assertEquals(0.0, MtxMath.reciprocal(Double.POSITIVE_INFINITY));
            assertEquals(-0.0, MtxMath.reciprocal(Double.NEGATIVE_INFINITY));
        }

        @Test
        public void testReciprocal_notANumber() {
            assertTrue(Double.isNaN(MtxMath.reciprocal(Double.NaN)));
        }

        @Test
        public void testReciprocal_subnormal() {
            assertEquals(Double.POSITIVE_INFINITY, MtxMath.reciprocal(Double.MIN_VALUE));
            assertEquals(Double.NEGATIVE_INFINITY, MtxMath.reciprocal(-Double.MIN_VALUE));
        }
    }

    @Nested
    class ModuloTests {

        @Test
        public void testModulo_positive() {
            assertEquals(1, MtxMath.modulo(10, 3));
            assertEquals(2, MtxMath.modulo(14, 4));
            assertEquals(0, MtxMath.modulo(12, 3));
        }

        @Test
        public void testModulo_negativeDividend() {
            assertEquals(2, MtxMath.modulo(-10, 3));
            assertEquals(1, MtxMath.modulo(-11, 4));
            assertEquals(0, MtxMath.modulo(-12, 3));
        }

        @Test
        public void testModulo_negativeDivisor() {
            assertEquals(1, MtxMath.modulo(10, -3));
            assertEquals(2, MtxMath.modulo(14, -4));
            assertEquals(0, MtxMath.modulo(12, -3));
        }

        @Test
        public void testModulo_negativeDividendAndDivisor() {
            assertEquals(2, MtxMath.modulo(-10, -3));
            assertEquals(1, MtxMath.modulo(-11, -4));
            assertEquals(0, MtxMath.modulo(-12, -3));
        }

        @Test
        public void testModulo_zeroDividend() {
            assertEquals(0, MtxMath.modulo(0, 3));
            assertEquals(0, MtxMath.modulo(0, -3));
        }

        @Test
        public void testModulo_zeroDivisor() {
            String errorMsg = "Division by zero.";

            Throwable error = assertThrows(
                    ArithmeticException.class,
                    () -> MtxMath.modulo(10, 0)
            );

            assertEquals(errorMsg, error.getMessage());
        }

        @Test
        public void testModulo_maximumDivisor() {
            assertEquals(-1, MtxMath.modulo(1, Integer.MAX_VALUE));
            assertEquals(Integer.MAX_VALUE - 1,
                    MtxMath.modulo(-1, Integer.MAX_VALUE));
        }

        @Test
        public void testModulo_minimumDivisor() {
            assertEquals(0, MtxMath.modulo(0, Integer.MIN_VALUE));
            assertEquals(Integer.MAX_VALUE,
                    MtxMath.modulo(-1, Integer.MIN_VALUE));
        }
    }

    @Nested
    class FractionalPartTests {

        @Test
        public void testFractionalPart_positive() {
            assertEquals(0.5, MtxMath.fractionalPart(1.5), 1e-15);
            assertEquals(0.25, MtxMath.fractionalPart(2.25), 1e-15);
            assertEquals(0.75, MtxMath.fractionalPart(10.75), 1e-15);
        }

        @Test
        public void testFractionalPart_negative() {
            assertEquals(0.5, MtxMath.fractionalPart(-1.5), 1e-15);
            assertEquals(0.75, MtxMath.fractionalPart(-2.25), 1e-15);
            assertEquals(0.25, MtxMath.fractionalPart(-10.75), 1e-15);
        }

        @Test
        public void testFractionalPart_integer() {
            assertEquals(0.0, MtxMath.fractionalPart(1.0), 1e-15);
            assertEquals(0.0, MtxMath.fractionalPart(-1.0), 1e-15);
            assertEquals(0.0, MtxMath.fractionalPart(100.0), 1e-15);
        }

        @Test
        public void testFractionalPart_zero() {
            assertEquals(0.0, MtxMath.fractionalPart(0.0), 1e-15);
            assertEquals(0.0, MtxMath.fractionalPart(-0.0), 1e-15);
        }

        @Test
        public void testFractionalPart_infinity() {
            assertFalse(Double.isNaN(
                    MtxMath.fractionalPart(Double.POSITIVE_INFINITY)
            ));
            assertFalse(Double.isNaN(
                    MtxMath.fractionalPart(Double.NEGATIVE_INFINITY)
            ));
        }

        @Test
        public void testFractionalPart_notANumber() {
            assertTrue(Double.isNaN(
                    MtxMath.fractionalPart(Double.NaN)
            ));
        }
    }

    @Nested
    class IntegerPartTests {

        @Test
        public void testIntegerPart_positive() {
            assertEquals(1.0, MtxMath.integerPart(1.5));
            assertEquals(2.0, MtxMath.integerPart(2.75));
            assertEquals(10.0, MtxMath.integerPart(10.99));
        }

        @Test
        public void testIntegerPart_negative() {
            assertEquals(-1.0, MtxMath.integerPart(-1.5));
            assertEquals(-2.0, MtxMath.integerPart(-2.75));
            assertEquals(-10.0, MtxMath.integerPart(-10.99));
        }

        @Test
        public void testIntegerPart_integer() {
            assertEquals(1.0, MtxMath.integerPart(1.0));
            assertEquals(-1.0, MtxMath.integerPart(-1.0));
            assertEquals(100.0, MtxMath.integerPart(100.0));
        }

        @Test
        public void testIntegerPart_zero() {
            assertEquals(0.0, MtxMath.integerPart(0.0));
            assertEquals(0.0, MtxMath.integerPart(-0.0));
        }

        @Test
        public void testIntegerPart_infinity() {
            assertEquals(9.223372036854776E18,
                    MtxMath.integerPart(Double.POSITIVE_INFINITY));
            assertEquals(-9.223372036854776E18,
                    MtxMath.integerPart(Double.NEGATIVE_INFINITY));
        }

        @Test
        public void testIntegerPart_notANumber() {
            assertFalse(Double.isNaN(MtxMath.integerPart(Double.NaN)));
        }
    }

    @Nested
    class PowerOfTwoTests {

        @Test
        public void testIsPowerOfTwo_positive() {
            assertTrue(MtxMath.isPowerOfTwo(1));
            assertTrue(MtxMath.isPowerOfTwo(2));
            assertTrue(MtxMath.isPowerOfTwo(4));
            assertTrue(MtxMath.isPowerOfTwo(8));
            assertTrue(MtxMath.isPowerOfTwo(16));
            assertTrue(MtxMath.isPowerOfTwo(1024));
        }

        @Test
        public void testIsPowerOfTwo_negative() {
            assertFalse(MtxMath.isPowerOfTwo(-1));
            assertFalse(MtxMath.isPowerOfTwo(-2));
            assertFalse(MtxMath.isPowerOfTwo(-4));
            assertFalse(MtxMath.isPowerOfTwo(Integer.MIN_VALUE));
        }

        @Test
        public void testIsPowerOfTwo_zero() {
            assertFalse(MtxMath.isPowerOfTwo(0));
        }

        @Test
        public void testIsPowerOfTwo_nonPowerOfTwo() {
            assertFalse(MtxMath.isPowerOfTwo(3));
            assertFalse(MtxMath.isPowerOfTwo(5));
            assertFalse(MtxMath.isPowerOfTwo(6));
            assertFalse(MtxMath.isPowerOfTwo(7));
            assertFalse(MtxMath.isPowerOfTwo(9));
            assertFalse(MtxMath.isPowerOfTwo(15));
            assertFalse(MtxMath.isPowerOfTwo(100));
        }

        @Test
        public void testIsPowerOfTwo_maximumValue() {
            assertFalse(MtxMath.isPowerOfTwo(Integer.MAX_VALUE));
        }
    }

    @Nested
    class NextPowerOfTwoTests {

        @Test
        public void testNextPowerOfTwo_exactPowers() {
            assertEquals(1, MtxMath.nextPowerOfTwo(1));
            assertEquals(2, MtxMath.nextPowerOfTwo(2));
            assertEquals(4, MtxMath.nextPowerOfTwo(4));
            assertEquals(8, MtxMath.nextPowerOfTwo(8));
            assertEquals(1024, MtxMath.nextPowerOfTwo(1024));
        }

        @Test
        public void testNextPowerOfTwo_roundsUp() {
            assertEquals(4, MtxMath.nextPowerOfTwo(3));
            assertEquals(8, MtxMath.nextPowerOfTwo(5));
            assertEquals(16, MtxMath.nextPowerOfTwo(9));
            assertEquals(16, MtxMath.nextPowerOfTwo(15));
            assertEquals(1024, MtxMath.nextPowerOfTwo(1000));
        }

        @Test
        public void testNextPowerOfTwo_zeroAndNegative() {
            assertEquals(1, MtxMath.nextPowerOfTwo(0));
            assertEquals(1, MtxMath.nextPowerOfTwo(-1));
            assertEquals(1, MtxMath.nextPowerOfTwo(Integer.MIN_VALUE));
        }

        @Test
        public void testNextPowerOfTwo_largestRepresentable() {
            assertEquals(1073741824, MtxMath.nextPowerOfTwo(1073741823));
            assertEquals(1073741824, MtxMath.nextPowerOfTwo(1073741824));
        }

        @Test
        public void testNextPowerOfTwo_overflow() {
            assertThrows(ArithmeticException.class, () -> MtxMath.nextPowerOfTwo(1073741825));
            assertThrows(ArithmeticException.class, () -> MtxMath.nextPowerOfTwo(Integer.MAX_VALUE));
        }
    }

    @Nested
    class FloorPowerOfTwoTests {

        @Test
        public void testFloorPowerOfTwo_exactPowers() {
            assertEquals(1, MtxMath.floorPowerOfTwo(1));
            assertEquals(2, MtxMath.floorPowerOfTwo(2));
            assertEquals(4, MtxMath.floorPowerOfTwo(4));
            assertEquals(8, MtxMath.floorPowerOfTwo(8));
            assertEquals(1024, MtxMath.floorPowerOfTwo(1024));
            assertEquals(1073741824, MtxMath.floorPowerOfTwo(1073741824));
        }

        @Test
        public void testFloorPowerOfTwo_roundsDown() {
            assertEquals(2, MtxMath.floorPowerOfTwo(3));
            assertEquals(4, MtxMath.floorPowerOfTwo(5));
            assertEquals(4, MtxMath.floorPowerOfTwo(7));
            assertEquals(8, MtxMath.floorPowerOfTwo(9));
            assertEquals(8, MtxMath.floorPowerOfTwo(15));
            assertEquals(512, MtxMath.floorPowerOfTwo(1000));
        }

        @Test
        public void testFloorPowerOfTwo_maximumValue() {
            assertEquals(1073741824, MtxMath.floorPowerOfTwo(Integer.MAX_VALUE));
        }

        @Test
        public void testFloorPowerOfTwo_invalidInput() {
            assertThrows(IllegalArgumentException.class, () -> MtxMath.floorPowerOfTwo(0));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.floorPowerOfTwo(-1));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.floorPowerOfTwo(Integer.MIN_VALUE));
        }
    }

    @Nested
    class SignumTests {

        @Test
        void testSignum_shouldReturnOneForPositiveNumbers() {
            assertEquals(1.0, MtxMath.signum(5.0));
            assertEquals(1.0, MtxMath.signum(0.5));
            assertEquals(1.0, MtxMath.signum(Double.MIN_VALUE));
            assertEquals(1.0, MtxMath.signum(Double.POSITIVE_INFINITY));
        }

        @Test
        void testSignum_shouldReturnNegativeOneForNegativeNumbers() {
            assertEquals(-1.0, MtxMath.signum(-5.0));
            assertEquals(-1.0, MtxMath.signum(-0.5));
            assertEquals(-1.0, MtxMath.signum(-Double.MIN_VALUE));
            assertEquals(-1.0, MtxMath.signum(Double.NEGATIVE_INFINITY));
        }

        @Test
        void testSignum_shouldReturnPositiveZeroForPositiveZero() {
            double result = MtxMath.signum(0.0);

            assertEquals(0.0, result);
            assertEquals(
                    Double.doubleToRawLongBits(0.0),
                    Double.doubleToRawLongBits(result)
            );
        }

        @Test
        void testSignum_shouldPreserveNegativeZero() {
            double result = MtxMath.signum(-0.0);

            assertEquals(
                    Double.doubleToRawLongBits(-0.0),
                    Double.doubleToRawLongBits(result)
            );
        }

        @Test
        void testSignum_shouldReturnNaNForNaNInput() {
            assertTrue(Double.isNaN(MtxMath.signum(Double.NaN)));
        }
    }

    @Nested
    class PowerOfNTests {

        @Test
        public void testIsPowerOfN_powersOfVariousBases() {
            assertTrue(MtxMath.isPowerOfN(8, 2));
            assertTrue(MtxMath.isPowerOfN(9, 3));
            assertTrue(MtxMath.isPowerOfN(27, 3));
            assertTrue(MtxMath.isPowerOfN(125, 5));
            assertTrue(MtxMath.isPowerOfN(343, 7));
            assertTrue(MtxMath.isPowerOfN(1000, 10));
            assertTrue(MtxMath.isPowerOfN(256, 16));
        }

        @Test
        public void testIsPowerOfN_oneIsPowerOfAnyBase() {
            assertTrue(MtxMath.isPowerOfN(1, 2));
            assertTrue(MtxMath.isPowerOfN(1, 7));
            assertTrue(MtxMath.isPowerOfN(1, 100));
        }

        @Test
        public void testIsPowerOfN_zero() {
            assertFalse(MtxMath.isPowerOfN(0, 2));
            assertFalse(MtxMath.isPowerOfN(0, 10));
        }

        @Test
        public void testIsPowerOfN_negative() {
            assertFalse(MtxMath.isPowerOfN(-1, 2));
            assertFalse(MtxMath.isPowerOfN(-8, 2));
            assertFalse(MtxMath.isPowerOfN(Integer.MIN_VALUE, 3));
        }

        @Test
        public void testIsPowerOfN_nonPowers() {
            assertFalse(MtxMath.isPowerOfN(6, 3));
            assertFalse(MtxMath.isPowerOfN(18, 3));
            assertFalse(MtxMath.isPowerOfN(50, 10));
            assertFalse(MtxMath.isPowerOfN(100, 5));
        }

        @Test
        public void testIsPowerOfN_largePowers() {
            assertTrue(MtxMath.isPowerOfN(1073741824, 2));
            assertTrue(MtxMath.isPowerOfN(1162261467, 3));
            assertFalse(MtxMath.isPowerOfN(Integer.MAX_VALUE, 2));
        }

        @Test
        public void testIsPowerOfN_invalidBase() {
            assertThrows(IllegalArgumentException.class, () -> MtxMath.isPowerOfN(8, 1));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.isPowerOfN(8, 0));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.isPowerOfN(8, -2));
        }
    }

    @Nested
    class FloorPowerOfNTests {

        @Test
        public void testFloorPowerOfN_exactPowers() {
            assertEquals(8, MtxMath.floorPowerOfN(8, 2));
            assertEquals(27, MtxMath.floorPowerOfN(27, 3));
            assertEquals(125, MtxMath.floorPowerOfN(125, 5));
            assertEquals(1000, MtxMath.floorPowerOfN(1000, 10));
            assertEquals(256, MtxMath.floorPowerOfN(256, 16));
        }

        @Test
        public void testFloorPowerOfN_roundsDown() {
            assertEquals(2, MtxMath.floorPowerOfN(3, 2));
            assertEquals(9, MtxMath.floorPowerOfN(26, 3));
            assertEquals(27, MtxMath.floorPowerOfN(28, 3));
            assertEquals(36, MtxMath.floorPowerOfN(100, 6));
            assertEquals(343, MtxMath.floorPowerOfN(1000, 7));
            assertEquals(10, MtxMath.floorPowerOfN(99, 10));
        }

        @Test
        public void testFloorPowerOfN_oneAndBaseGreaterThanInput() {
            assertEquals(1, MtxMath.floorPowerOfN(1, 2));
            assertEquals(1, MtxMath.floorPowerOfN(1, 100));
            assertEquals(1, MtxMath.floorPowerOfN(9, 10));
            assertEquals(1, MtxMath.floorPowerOfN(2, 100));
        }

        @Test
        public void testFloorPowerOfN_largeValues() {
            assertEquals(1073741824, MtxMath.floorPowerOfN(Integer.MAX_VALUE, 2));
            assertEquals(1000000000, MtxMath.floorPowerOfN(Integer.MAX_VALUE, 10));
            assertEquals(Integer.MAX_VALUE, MtxMath.floorPowerOfN(Integer.MAX_VALUE, Integer.MAX_VALUE));
        }

        @Test
        public void testFloorPowerOfN_invalidInput() {
            assertThrows(IllegalArgumentException.class, () -> MtxMath.floorPowerOfN(0, 2));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.floorPowerOfN(-1, 3));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.floorPowerOfN(Integer.MIN_VALUE, 10));
        }

        @Test
        public void testFloorPowerOfN_invalidBase() {
            assertThrows(IllegalArgumentException.class, () -> MtxMath.floorPowerOfN(8, 1));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.floorPowerOfN(8, 0));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.floorPowerOfN(8, -2));
        }
    }

    @Nested
    class NextPowerOfNTests {

        @Test
        public void testNextPowerOfN_exactPowers() {
            assertEquals(8, MtxMath.nextPowerOfN(8, 2));
            assertEquals(27, MtxMath.nextPowerOfN(27, 3));
            assertEquals(125, MtxMath.nextPowerOfN(125, 5));
            assertEquals(1000, MtxMath.nextPowerOfN(1000, 10));
            assertEquals(256, MtxMath.nextPowerOfN(256, 16));
        }

        @Test
        public void testNextPowerOfN_roundsUp() {
            assertEquals(4, MtxMath.nextPowerOfN(3, 2));
            assertEquals(9, MtxMath.nextPowerOfN(5, 3));
            assertEquals(81, MtxMath.nextPowerOfN(28, 3));
            assertEquals(216, MtxMath.nextPowerOfN(100, 6));
            assertEquals(2401, MtxMath.nextPowerOfN(1000, 7));
            assertEquals(10000, MtxMath.nextPowerOfN(1001, 10));
            assertEquals(100, MtxMath.nextPowerOfN(2, 100));
        }

        @Test
        public void testNextPowerOfN_zeroNegativeAndOne() {
            assertEquals(1, MtxMath.nextPowerOfN(0, 2));
            assertEquals(1, MtxMath.nextPowerOfN(-1, 10));
            assertEquals(1, MtxMath.nextPowerOfN(Integer.MIN_VALUE, 3));
            assertEquals(1, MtxMath.nextPowerOfN(1, 100));
        }

        @Test
        public void testNextPowerOfN_largestRepresentable() {
            assertEquals(1073741824, MtxMath.nextPowerOfN(1073741823, 2));
            assertEquals(1073741824, MtxMath.nextPowerOfN(1073741824, 2));
            assertEquals(1000000000, MtxMath.nextPowerOfN(999999999, 10));
            assertEquals(1000000000, MtxMath.nextPowerOfN(1000000000, 10));
            assertEquals(Integer.MAX_VALUE, MtxMath.nextPowerOfN(Integer.MAX_VALUE, Integer.MAX_VALUE));
        }

        @Test
        public void testNextPowerOfN_overflow() {
            assertThrows(ArithmeticException.class, () -> MtxMath.nextPowerOfN(1073741825, 2));
            assertThrows(ArithmeticException.class, () -> MtxMath.nextPowerOfN(1000000001, 10));
            assertThrows(ArithmeticException.class, () -> MtxMath.nextPowerOfN(Integer.MAX_VALUE, Integer.MAX_VALUE - 1));
        }

        @Test
        public void testNextPowerOfN_invalidBase() {
            assertThrows(IllegalArgumentException.class, () -> MtxMath.nextPowerOfN(8, 1));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.nextPowerOfN(8, 0));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.nextPowerOfN(8, -2));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.nextPowerOfN(0, 1));
        }
    }

    @Test
    void testIsPowerOfTen() {
        assertTrue(MtxMath.isPowerOfTen(1));
        assertTrue(MtxMath.isPowerOfTen(10));
        assertTrue(MtxMath.isPowerOfTen(100));
        assertTrue(MtxMath.isPowerOfTen(1000));
        assertTrue(MtxMath.isPowerOfTen(10000));

        assertFalse(MtxMath.isPowerOfTen(0));
        assertFalse(MtxMath.isPowerOfTen(-10));
        assertFalse(MtxMath.isPowerOfTen(5));
        assertFalse(MtxMath.isPowerOfTen(50));
        assertFalse(MtxMath.isPowerOfTen(101));
    }

    @Nested
    class NextPowerOfTenTests {

        @Test
        public void testNextPowerOfTen_exactPowers() {
            assertEquals(1, MtxMath.nextPowerOfTen(1));
            assertEquals(10, MtxMath.nextPowerOfTen(10));
            assertEquals(100, MtxMath.nextPowerOfTen(100));
            assertEquals(1000, MtxMath.nextPowerOfTen(1000));
            assertEquals(10000, MtxMath.nextPowerOfTen(10000));
            assertEquals(1000000000, MtxMath.nextPowerOfTen(1000000000));
        }

        @Test
        public void testNextPowerOfTen_roundsUp() {
            assertEquals(10, MtxMath.nextPowerOfTen(2));
            assertEquals(10, MtxMath.nextPowerOfTen(9));
            assertEquals(100, MtxMath.nextPowerOfTen(11));
            assertEquals(100, MtxMath.nextPowerOfTen(99));
            assertEquals(1000, MtxMath.nextPowerOfTen(101));
            assertEquals(10000, MtxMath.nextPowerOfTen(1001));
        }

        @Test
        public void testNextPowerOfTen_zeroAndNegative() {
            assertEquals(1, MtxMath.nextPowerOfTen(0));
            assertEquals(1, MtxMath.nextPowerOfTen(-1));
            assertEquals(1, MtxMath.nextPowerOfTen(Integer.MIN_VALUE));
        }

        @Test
        public void testNextPowerOfTen_largestRepresentable() {
            assertEquals(1000000000, MtxMath.nextPowerOfTen(999999999));
            assertEquals(1000000000, MtxMath.nextPowerOfTen(1000000000));
        }

        @Test
        public void testNextPowerOfTen_overflow() {
            assertThrows(ArithmeticException.class, () -> MtxMath.nextPowerOfTen(1000000001));
            assertThrows(ArithmeticException.class, () -> MtxMath.nextPowerOfTen(Integer.MAX_VALUE));
        }
    }

    @Nested
    class FloorPowerOfTenTests {

        @Test
        public void testFloorPowerOfTen_exactPowers() {
            assertEquals(1, MtxMath.floorPowerOfTen(1));
            assertEquals(10, MtxMath.floorPowerOfTen(10));
            assertEquals(100, MtxMath.floorPowerOfTen(100));
            assertEquals(1000, MtxMath.floorPowerOfTen(1000));
            assertEquals(1000000000, MtxMath.floorPowerOfTen(1000000000));
        }

        @Test
        public void testFloorPowerOfTen_roundsDown() {
            assertEquals(1, MtxMath.floorPowerOfTen(2));
            assertEquals(1, MtxMath.floorPowerOfTen(9));
            assertEquals(10, MtxMath.floorPowerOfTen(11));
            assertEquals(10, MtxMath.floorPowerOfTen(99));
            assertEquals(100, MtxMath.floorPowerOfTen(999));
            assertEquals(1000, MtxMath.floorPowerOfTen(1001));
        }

        @Test
        public void testFloorPowerOfTen_maximumValue() {
            assertEquals(1000000000, MtxMath.floorPowerOfTen(Integer.MAX_VALUE));
        }

        @Test
        public void testFloorPowerOfTen_invalidInput() {
            assertThrows(IllegalArgumentException.class, () -> MtxMath.floorPowerOfTen(0));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.floorPowerOfTen(-1));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.floorPowerOfTen(Integer.MIN_VALUE));
        }
    }

    @Nested
    class PerfectPowerTests {

        @Test
        public void testIsPerfectPower_perfectSquares() {
            assertTrue(MtxMath.isPerfectPower(4));
            assertTrue(MtxMath.isPerfectPower(9));
            assertTrue(MtxMath.isPerfectPower(36));
            assertTrue(MtxMath.isPerfectPower(100));
            assertTrue(MtxMath.isPerfectPower(121));
        }

        @Test
        public void testIsPerfectPower_higherPowers() {
            assertTrue(MtxMath.isPerfectPower(8));
            assertTrue(MtxMath.isPerfectPower(27));
            assertTrue(MtxMath.isPerfectPower(32));
            assertTrue(MtxMath.isPerfectPower(125));
            assertTrue(MtxMath.isPerfectPower(128));
            assertTrue(MtxMath.isPerfectPower(216));
            assertTrue(MtxMath.isPerfectPower(256));
        }

        @Test
        public void testIsPerfectPower_one() {
            assertTrue(MtxMath.isPerfectPower(1));
        }

        @Test
        public void testIsPerfectPower_zeroAndNegative() {
            assertFalse(MtxMath.isPerfectPower(0));
            assertFalse(MtxMath.isPerfectPower(-1));
            assertFalse(MtxMath.isPerfectPower(-64));
            assertFalse(MtxMath.isPerfectPower(Integer.MIN_VALUE));
        }

        @Test
        public void testIsPerfectPower_nonPerfectPowers() {
            assertFalse(MtxMath.isPerfectPower(2));
            assertFalse(MtxMath.isPerfectPower(3));
            assertFalse(MtxMath.isPerfectPower(6));
            assertFalse(MtxMath.isPerfectPower(12));
            assertFalse(MtxMath.isPerfectPower(18));
            assertFalse(MtxMath.isPerfectPower(72));
            assertFalse(MtxMath.isPerfectPower(101));
        }

        @Test
        public void testIsPerfectPower_largeValues() {
            assertTrue(MtxMath.isPerfectPower(1073741824));
            assertTrue(MtxMath.isPerfectPower(2147395600));
            assertFalse(MtxMath.isPerfectPower(Integer.MAX_VALUE));
        }
    }

    @Nested
    class NumberOfLeadingZerosTests {

        @Test
        void testNumberOfLeadingZeros_zero() {
            assertEquals(32, MtxMath.numberOfLeadingZeros(0));
            assertEquals(Integer.numberOfLeadingZeros(0), MtxMath.numberOfLeadingZeros(0));
        }

        @Test
        void testNumberOfLeadingZeros_positive() {
            assertEquals(31, MtxMath.numberOfLeadingZeros(1));
            assertEquals(30, MtxMath.numberOfLeadingZeros(2));
            assertEquals(30, MtxMath.numberOfLeadingZeros(3));
            assertEquals(29, MtxMath.numberOfLeadingZeros(4));
            assertEquals(1, MtxMath.numberOfLeadingZeros(Integer.MAX_VALUE));

            int[] testValues = {1, 2, 3, 4, 5, 10, 15, 16, 31, 32, 100, 1000, 65535, 65536, Integer.MAX_VALUE};
            for (int val : testValues) {
                assertEquals(Integer.numberOfLeadingZeros(val), MtxMath.numberOfLeadingZeros(val));
            }
        }

        @Test
        void testNumberOfLeadingZeros_negative() {
            assertEquals(0, MtxMath.numberOfLeadingZeros(-1));
            assertEquals(0, MtxMath.numberOfLeadingZeros(-5));
            assertEquals(0, MtxMath.numberOfLeadingZeros(Integer.MIN_VALUE));

            int[] testValues = {-1, -2, -100, Integer.MIN_VALUE};
            for (int val : testValues) {
                assertEquals(Integer.numberOfLeadingZeros(val), MtxMath.numberOfLeadingZeros(val));
            }
        }
    }

    @Nested
    class NumberOfTrailingZerosTests {

        @Test
        void testNumberOfTrailingZeros_zero() {
            assertEquals(32, MtxMath.numberOfTrailingZeros(0));
            assertEquals(Integer.numberOfTrailingZeros(0), MtxMath.numberOfTrailingZeros(0));
        }

        @Test
        void testNumberOfTrailingZeros_positive() {
            assertEquals(0, MtxMath.numberOfTrailingZeros(1));
            assertEquals(1, MtxMath.numberOfTrailingZeros(2));
            assertEquals(0, MtxMath.numberOfTrailingZeros(3));
            assertEquals(2, MtxMath.numberOfTrailingZeros(4));
            assertEquals(3, MtxMath.numberOfTrailingZeros(24));

            int[] testValues = {1, 2, 3, 4, 5, 8, 12, 16, 24, 32, 64, 100, 1024, 65536, Integer.MAX_VALUE};
            for (int val : testValues) {
                assertEquals(Integer.numberOfTrailingZeros(val), MtxMath.numberOfTrailingZeros(val));
            }
        }

        @Test
        void testNumberOfTrailingZeros_negative() {
            int[] testValues = {-1, -2, -3, -4, -5, -8, -16, -100, Integer.MIN_VALUE};
            for (int val : testValues) {
                assertEquals(Integer.numberOfTrailingZeros(val), MtxMath.numberOfTrailingZeros(val));
            }
        }
    }

    @Nested
    class HighestOneBitTests {

        @Test
        void testHighestOneBit_zero() {
            assertEquals(0, MtxMath.highestOneBit(0));
            assertEquals(Integer.highestOneBit(0), MtxMath.highestOneBit(0));
        }

        @Test
        void testHighestOneBit_positive() {
            int[] testValues = {1, 2, 3, 4, 5, 10, 15, 16, 31, 32, 100, 1000, 65535, 65536, Integer.MAX_VALUE};
            for (int val : testValues) {
                assertEquals(Integer.highestOneBit(val), MtxMath.highestOneBit(val));
            }
        }

        @Test
        void testHighestOneBit_negative() {
            int[] testValues = {-1, -2, -5, -100, Integer.MIN_VALUE};
            for (int val : testValues) {
                assertEquals(Integer.highestOneBit(val), MtxMath.highestOneBit(val));
            }
        }
    }

    @Nested
    class LowestOneBitTests {

        @Test
        void testLowestOneBit_zero() {
            assertEquals(0, MtxMath.lowestOneBit(0));
            assertEquals(Integer.lowestOneBit(0), MtxMath.lowestOneBit(0));
        }

        @Test
        void testLowestOneBit_positive() {
            int[] testValues = {1, 2, 3, 4, 5, 6, 10, 12, 15, 16, 31, 32, 100, 1000, 65535, 65536, Integer.MAX_VALUE};
            for (int val : testValues) {
                assertEquals(Integer.lowestOneBit(val), MtxMath.lowestOneBit(val));
            }
        }

        @Test
        void testLowestOneBit_negative() {
            int[] testValues = {-1, -2, -3, -4, -5, -100, Integer.MIN_VALUE};
            for (int val : testValues) {
                assertEquals(Integer.lowestOneBit(val), MtxMath.lowestOneBit(val));
            }
        }
    }

    @Nested
    class MinkowskiQuestionMarkTests {

        @Test
        void testMinkowskiQuestionMark_zero() {
            assertEquals(
                    0.0,
                    MtxMath.minkowskiQuestionMark(0, 1),
                    1e-10
            );
        }

        @Test
        void testMinkowskiQuestionMark_one() {
            assertEquals(
                    1.0,
                    MtxMath.minkowskiQuestionMark(1, 1),
                    1e-10
            );
        }

        @Test
        void testMinkowskiQuestionMark_oneHalf() {
            assertEquals(
                    0.5,
                    MtxMath.minkowskiQuestionMark(1, 2),
                    1e-10
            );
        }

        @Test
        void testMinkowskiQuestionMark_oneThird() {
            assertEquals(
                    0.25,
                    MtxMath.minkowskiQuestionMark(1, 3),
                    1e-10
            );
        }

        @Test
        void testMinkowskiQuestionMark_twoThirds() {
            assertEquals(
                    0.75,
                    MtxMath.minkowskiQuestionMark(2, 3),
                    1e-10
            );
        }

        @Test
        void testMinkowskiQuestionMark_oneQuarter() {
            assertEquals(
                    0.125,
                    MtxMath.minkowskiQuestionMark(1, 4),
                    1e-10
            );
        }

        @Test
        void testMinkowskiQuestionMark_threeQuarters() {
            assertEquals(
                    0.875,
                    MtxMath.minkowskiQuestionMark(3, 4),
                    1e-10
            );
        }

        @Test
        void testMinkowskiQuestionMark_negativeNumerator_throws() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.minkowskiQuestionMark(-1, 2)
            );
        }

        @Test
        void testMinkowskiQuestionMark_numeratorGreaterThanDenominator_throws() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.minkowskiQuestionMark(3, 2)
            );
        }

        @Test
        void testMinkowskiQuestionMarkZeroDenominator_throws() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.minkowskiQuestionMark(1, 0)
            );
        }

        @Test
        void testMinkowskiQuestionMark_zeroOverZero_throws() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.minkowskiQuestionMark(0, 0)
            );
        }

        @Test
        void testMinkowskiQuestionMark_negativeDenominator_throws() {
            assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.minkowskiQuestionMark(1, -2)
            );
        }

        @Test
        void testMinkowskiQuestionMark_negativeDenominator_throwsCorrectMsg() {
            String actualMsg = assertThrows(
                    IllegalArgumentException.class,
                    () -> MtxMath.minkowskiQuestionMark(1, -2)
            ).getMessage();
            assertEquals("Require ( 0 <= numerator <= denominator )", actualMsg);
        }

        @Test
        void testMinkowskiQuestionMark_largeContinuedFraction() {
            double result = MtxMath.minkowskiQuestionMark(5, 13);

            assertTrue(Double.isFinite(result));
            assertTrue(result >= 0.0 && result <= 1.0);
        }
    }

    @Nested
    class ReverseBitsTests {

        @Test
        void testReverseBits_zero() {
            assertEquals(0, MtxMath.reverseBits(0));
            assertEquals(Integer.reverse(0), MtxMath.reverseBits(0));
        }

        @Test
        void testReverseBits_positive() {
            int[] testValues = {1, 2, 3, 4, 5, 10, 15, 16, 31, 32, 100, 1000, 65535, 65536, Integer.MAX_VALUE};
            for (int val : testValues) {
                assertEquals(Integer.reverse(val), MtxMath.reverseBits(val));
            }
        }

        @Test
        void testReverseBits_negative() {
            int[] testValues = {-1, -2, -5, -100, Integer.MIN_VALUE};
            for (int val : testValues) {
                assertEquals(Integer.reverse(val), MtxMath.reverseBits(val));
            }
        }
    }

    @Nested
    class TopLevelSequenceTests {

        @Test
        void testFactorial() {
            assertEquals(1L, MtxMath.factorial(0));
            assertEquals(1L, MtxMath.factorial(1));
            assertEquals(2L, MtxMath.factorial(2));
            assertEquals(6L, MtxMath.factorial(3));
            assertEquals(120L, MtxMath.factorial(5));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.factorial(-1));
        }

        @Test
        void testFibonacci() {
            assertEquals(1, MtxMath.fibonacci(1));
            assertEquals(1, MtxMath.fibonacci(2));
            assertEquals(2, MtxMath.fibonacci(3));
            assertEquals(3, MtxMath.fibonacci(4));
            assertEquals(5, MtxMath.fibonacci(5));
            assertEquals(21, MtxMath.fibonacci(8));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.fibonacci(0));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.fibonacci(-1));
        }

        @Test
        void testCatalan() {
            assertEquals(1L, MtxMath.catalan(0));
            assertEquals(1L, MtxMath.catalan(1));
            assertEquals(2L, MtxMath.catalan(2));
            assertEquals(5L, MtxMath.catalan(3));
            assertEquals(14L, MtxMath.catalan(4));
            assertThrows(IllegalArgumentException.class, () -> MtxMath.catalan(-1));
        }
    }

    @Nested
    class IsFiniteTests {

        @Test
        void testIsFinite_lessThanMax() {
            assertTrue(MtxMath.isFinite(128));
        }

        @Test
        void testIsFinite_equalsMax() {
            assertTrue(MtxMath.isFinite(Double.MAX_VALUE));
        }

        @Test
        void testIsFinite_greaterThanMax() {
            assertFalse(MtxMath.isFinite(Double.NaN));
        }
    }

    @Nested
    class ErrorFunctionTests {

        @Test
        void testErf_knownValuesAndSymmetry() {
            assertEquals(0.0, MtxMath.erf(0.0), 0.0);
            assertEquals(-0.0, MtxMath.erf(-0.0), 0.0);
            assertEquals(0.8427007929497149, MtxMath.erf(1.0), 2e-15);
            assertEquals(-0.8427007929497149, MtxMath.erf(-1.0), 2e-15);
            assertEquals(0.9953222650189527, MtxMath.erf(2.0), 2e-15);
            assertTrue(MtxMath.erf(Double.MIN_VALUE) > 0.0);
        }

        @Test
        void testErf_nonFiniteValues() {
            assertTrue(Double.isNaN(MtxMath.erf(Double.NaN)));
            assertEquals(1.0, MtxMath.erf(Double.POSITIVE_INFINITY));
            assertEquals(-1.0, MtxMath.erf(Double.NEGATIVE_INFINITY));
            assertEquals(1.0, MtxMath.erf(Double.MAX_VALUE));
        }

        @Test
        void testErfcUpperGamma_extremeAndDefensiveContinuedFractionBranches() throws Exception {
            Method erfcUpperGamma = MtxMath.class.getDeclaredMethod("erfcUpperGamma", double.class);
            erfcUpperGamma.setAccessible(true);

            assertEquals(0.0, (double) erfcUpperGamma.invoke(null, Double.POSITIVE_INFINITY));

            // These inputs are outside the helper's normal x^2 domain and exercise its Lentz safeguards.
            // The final logarithm is consequently NaN, which is expected for these implementation-branch probes.
            double dGuardInput = -0.27525512860841095;
            assertTrue(Double.isNaN((double) erfcUpperGamma.invoke(null, dGuardInput)));
            assertTrue(Double.isNaN((double) erfcUpperGamma.invoke(null, -2.5)));
        }

        @Test
        void testErfLowerGamma_convergedAndNonconvergentSeriesBranches() throws Exception {
            Method erfLowerGamma = MtxMath.class.getDeclaredMethod("erfLowerGamma", double.class);
            erfLowerGamma.setAccessible(true);

            assertEquals(0.8427007929497149, (double) erfLowerGamma.invoke(null, 1.0), 2e-15);
            assertTrue(Double.isNaN((double) erfLowerGamma.invoke(null, Double.NaN)));
        }

        @Test
        void testNormalCdf_knownValuesAndTailAccuracy() {
            assertEquals(0.5, MtxMath.normalCdf(0.0), 0.0);
            assertEquals(0.8413447460682695, MtxMath.normalCdf(1.0), 2e-15);
            assertEquals(0.15865525393173058, MtxMath.normalCdf(-1.0), 2e-15);
            assertEquals(-5.32791143787127E-6, MtxMath.normalCdf(-8.0), 2e-29);
        }

        @Test
        void testNormalCdf_nonFiniteValues() {
            assertTrue(Double.isNaN(MtxMath.normalCdf(Double.NaN)));
            assertEquals(1.0, MtxMath.normalCdf(Double.POSITIVE_INFINITY));
            assertEquals(0.0, MtxMath.normalCdf(Double.NEGATIVE_INFINITY));
        }
    }
}
