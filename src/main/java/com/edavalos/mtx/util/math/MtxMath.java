package com.edavalos.mtx.util.math;

import com.edavalos.mtx.util.list.MtxArrayList;
import com.edavalos.mtx.util.list.MtxList;
import com.edavalos.mtx.util.math.collection.MtxSort;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class MtxMath {
    private static final int DEFAULT_SIZE = 8;
    public static final int POSITIVE_INFINITY = (int) Double.POSITIVE_INFINITY;
    public static final int NEGATIVE_INFINITY = (int) Double.NEGATIVE_INFINITY;

    /**
     * Pi (π) to the 32nd decimal place
     */
    public static final double PI  = 3.14159265358979323846264338327950;
    /**
     * Pi * 2, or Tau (τ) to the 32nd decimal place
     */
    public static final double TAU = 6.28318530717958647692528676655901;
    /**
     * Euler's number (e) to the 32nd decimal place
     */
    public static final double E   = 2.71828182845904523536028747135266;
    /**
     * Euler's constant, or the Euler-Mascheroni constant (γ) to the 32nd decimal place
     */
    public static final double Y   = 0.57721566490153286060651209008240;
    /**
     * The golden ratio, or Phi (𝜑) to the 32nd decimal place
     */
    public static final double PHI = 1.61803398874989484820458683436564;
    /**
     * The natural logarithm of 2
     */
    public static final double LN2 = 0.69314718055994530941723212145818;
    /**
     * The natural logarithm of 3
     */
    public static final double LN3 = 1.09861228866810969139524523692205;
    /**
     * The natural logarithm of 10
     */
    public static final double LN10 = 2.30258509299404568401799145468436;

    public static class MtxFactorial implements Iterable<Integer> {
        private static final String NEGATIVE_SIZE_ERR = "Factorial is not defined for negative numbers.";

        private final int iteratorLength;

        public MtxFactorial(int size) {
            if (size < 0) {
                throw new IllegalArgumentException(NEGATIVE_SIZE_ERR);
            }

            this.iteratorLength = size;
        }

        public MtxFactorial() {
            this(DEFAULT_SIZE);
        }

        @Override
        public Iterator<Integer> iterator() {
            return new Iterator<>() {
                private int iterations = 0;

                @Override
                public boolean hasNext() {
                    return this.iterations <= iteratorLength;
                }

                @Override
                public Integer next() {
                    long currentVal = factorial(this.iterations);
                    this.iterations++;
                    return ((int) currentVal);
                }
            };
        }

        public static long factorial(int n) {
            if (n < 0) {
                throw new IllegalArgumentException(NEGATIVE_SIZE_ERR);
            }

            long factorial = 1;
            for (int i = 2; i <= n; i++) {
                factorial *= i;
            }

            return factorial;
        }
    }

    public static class MtxFibonacci implements Iterable<Integer> {
        private static final String NEGATIVE_SIZE_ERR = "Invalid input. Fibonacci sequence starts from index 1.";

        private final int iteratorLength;

        public MtxFibonacci(int size) {
            if (size <= 0) {
                throw new IllegalArgumentException(NEGATIVE_SIZE_ERR);
            }

            this.iteratorLength = size;
        }

        public MtxFibonacci() {
            this(DEFAULT_SIZE);
        }

        @Override
        public Iterator<Integer> iterator() {
            return new Iterator<>() {
                private int iterations = 1;

                @Override
                public boolean hasNext() {
                    return this.iterations <= iteratorLength;
                }

                @Override
                public Integer next() {
                    int currentVal = fibonacci(this.iterations);
                    this.iterations++;
                    return currentVal;
                }
            };
        }

        public static int fibonacci(int n) {
            if (n <= 0) {
                throw new IllegalArgumentException(NEGATIVE_SIZE_ERR);
            }

            if (n == 1 || n == 2) {
                return 1;
            }

            int fib1 = 1;
            int fib2 = 1;
            int fibonacci = 0;

            for (int i = 3; i <= n; i++) {
                fibonacci = fib1 + fib2;
                fib1 = fib2;
                fib2 = fibonacci;
            }

            return fibonacci;
        }
    }

    public static class MtxCatalan implements Iterable<Integer> {
        private static final String NEGATIVE_SIZE_ERR = "No Catalan number exists for negative numbers.";

        private final int iteratorLength;

        public MtxCatalan(int size) {
            if (size < 0) {
                throw new IllegalArgumentException(NEGATIVE_SIZE_ERR);
            }

            this.iteratorLength = size;
        }

        public MtxCatalan() {
            this(DEFAULT_SIZE);
        }

        @Override
        public Iterator<Integer> iterator() {
            return new Iterator<>() {
                private int iterations = 1;

                @Override
                public boolean hasNext() {
                    return this.iterations <= iteratorLength;
                }

                @Override
                public Integer next() {
                    long currentVal = catalan(this.iterations);
                    this.iterations++;
                    return ((int) currentVal);
                }
            };
        }

        public static long catalan(int n) {
            if (n < 0) {
                throw new IllegalArgumentException(NEGATIVE_SIZE_ERR);
            }

            if (n == 0 || n == 1) {
                return 1;
            }

            long catalanNum = 0;
            for (int i = 0; i < n; i++) {
                catalanNum += catalan(i) * catalan(n - i - 1);
            }
            return catalanNum;
        }
    }

    public static long factorial(int n) {
        return MtxFactorial.factorial(n);
    }

    public static int fibonacci(int n) {
        return MtxFibonacci.fibonacci(n);
    }

    public static long catalan(int n) {
        return MtxCatalan.catalan(n);
    }

    public static class MtxStats {
        private final ArrayList<Double> contents;

        public MtxStats() {
            this.contents = new ArrayList<>();
        }

        public MtxStats(double[] values) {
            this();
            for (double value : values) {
                this.contents.add(value);
            }
        }

        public MtxStats(int[] values) {
            this();
            for (int value : values) {
                this.contents.add((double) value);
            }
        }

        public boolean clearContents() {
            boolean isEmpty = this.contents.isEmpty();
            this.contents.clear();
            return !isEmpty;
        }

        public void add(double value) {
            this.contents.add(value);
        }

        public void add(int value) {
            this.contents.add((double) value);
        }

        public List<Double> getContents() {
            return this.contents;
        }

        // Source: https://www.baeldung.com/java-calculate-standard-deviation#calculate-the-standard-deviation
        public double getStandardDeviation() {
            double mean = this.getMean();
            double stdDev = 0.0;
            for (double j : this.contents) {
                stdDev += power(j - mean, 2);
            }

            return sqrt(stdDev / this.contents.size());
        }

        public double getMean() {
            return this.getTotal() / this.contents.size();
        }

        public double getMedian() {
            List<Double> localCopy = new ArrayList<>(List.copyOf(this.contents));
            localCopy.sort(Comparator.naturalOrder());

            int length = localCopy.size();
            int middleIdx = length / 2;

            if (length % 2 == 0) {
                // If array length is even, average the two middle values
                return (localCopy.get(middleIdx - 1) + localCopy.get(middleIdx)) / 2.0;
            } else {
                // array length is odd, return the middle value
                return localCopy.get(middleIdx);
            }
        }

        public double getMode() {
            Map<Double, Integer> frequencyMap = new HashMap<>();
            for (double i : this.contents) {
                frequencyMap.put(i, frequencyMap.getOrDefault(i, 0) + 1);
            }

            double mode = 0.0;
            int maxFrequency = 0;

            for (Map.Entry<Double, Integer> entry : frequencyMap.entrySet()) {
                double number = entry.getKey();
                int frequency = entry.getValue();

                if (frequency > maxFrequency) {
                    mode = number;
                    maxFrequency = frequency;
                }
            }

            return mode;
        }

        public double getVariance() {
            double mean = this.getMean();
            double sumOfSquaredDifferences = 0;

            for (double number : this.contents) {
                double difference = number - mean;
                sumOfSquaredDifferences += difference * difference;
            }

            return sumOfSquaredDifferences / this.contents.size();
        }

        private double getTotal() {
            double sum = 0.0;
            for (double i : this.contents) {
                sum += i;
            }
            return sum;
        }
    }

    public static int sqrt(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Negative numbers do not have real square roots.");
        }

        if (n == 0 || n == 1) {
            return n;
        }

        int left = 1, right = n;
        int ans = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if ((long) mid * mid == n) {
                return mid;
            } else if ((long) mid * mid < n) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    public static double sqrt(double n) {
        if (n < 0) {
            throw new IllegalArgumentException("Negative numbers do not have real square roots.");
        }

        if (n == 0) {
            return 0;
        }

        double x = n;
        double precision = 1e-10;
        while (abs(x - n / x) > precision) {
            x = (x + n / x) / 2;
        }

        return x;
    }

    public static double ln(double n) {
        if (Double.isNaN(n) || n < 0.0) {
            return Double.NaN;
        }
        if (n == 0.0) {
            return Double.NEGATIVE_INFINITY;
        }
        if (n == Double.POSITIVE_INFINITY) {
            return Double.POSITIVE_INFINITY;
        }

        // Preloaded values
        if (n == 2.0) {
            return LN2;
        }
        if (n == 3.0) {
            return LN3;
        }
        if (n == 10.0) {
            return LN10;
        }

        long bits = Double.doubleToRawLongBits(n);
        int encodedExponent = (int) ((bits >>> 52) & 0x7ffL);
        int exponentAdjustment = 0;

        // Scale subnormal values into the normal range before extracting the
        // exponent. The adjustment restores the original exponent below.
        if (encodedExponent == 0) {
            n *= 0x1.0p52;
            bits = Double.doubleToRawLongBits(n);
            encodedExponent = (int) ((bits >>> 52) & 0x7ffL);
            exponentAdjustment = -52;
        }

        int exponent = encodedExponent - 1023 + exponentAdjustment;
        double mantissa = Double.longBitsToDouble(
                (bits & 0x000f_ffff_ffff_ffffL) | 0x3ff0_0000_0000_0000L);
        double y = (mantissa - 1.0) / (mantissa + 1.0);
        double ySquared = y * y;
        double term = y;
        double result = 0.0;

        // ln(m) = 2 * (y + y^3/3 + y^5/5 + ...), y=(m-1)/(m+1).
        for (int denominator = 1; denominator <= 127; denominator += 2) {
            result += term / denominator;
            term *= ySquared;
        }

        return exponent * LN2 + 2.0 * result;
    }

    public static double log10(double n) {
        return ln(n) / LN10;
    }

    public static double logN(double base, double value) {
        if (Double.isNaN(base) || Double.isNaN(value) || base <= 0.0 || base == 1.0 || value < 0.0) {
            return Double.NaN;
        }

        return ln(value) / ln(base);
    }

    public static boolean isPrime(int i) {
        if (i <= 1) {
            return false;
        }

        for (int j = 2; j < i; j++) {
            if (i % j == 0) {
                return false;
            }
        }
        return true;
    }

    public static double[] quadraticFormulaSolver(int a, int b, int c) {
        double[] x = new double[2];

        double rootOfDeterminant = sqrt(power(b, 2) - (4 * a * c));
        double positiveDeterminant = (-1 * b) + rootOfDeterminant;
        double negativeDeterminant = (-1 * b) - rootOfDeterminant;

        x[0] = positiveDeterminant / (2 * a);
        x[1] = negativeDeterminant / (2 * a);
        return x;
    }

    public static void twoDimensionArrayCopy(int[][] source, int[][] destination) {
        for (int i = 0; i < destination.length; i++) {
            System.arraycopy(source[i], 0, destination[i], 0, destination[i].length);
        }
    }

    public static int min(int... val) {
        int smallest = val.length == 0 ? 0 : val[0];
        for (int i : val) {
            if (i < smallest) {
                smallest = i;
            }
        }
        return smallest;
    }

    public static int min(List<Integer> val) {
        return min(val.stream().mapToInt(Integer::intValue).toArray());
    }

    public static double min(double... val) {
        double smallest = val.length == 0 ? 0 : val[0];
        for (double i : val) {
            if (i < smallest) {
                smallest = i;
            }
        }
        return smallest;
    }

    public static double minFromList(List<Double> val) {
        return min(val.stream().mapToDouble(Double::doubleValue).toArray());
    }

    public static int max(int... val) {
        int biggest = val.length == 0 ? 0 : val[0];
        for (int i : val) {
            if (i > biggest) {
                biggest = i;
            }
        }
        return biggest;
    }

    public static int max(List<Integer> val) {
        return max(val.stream().mapToInt(Integer::intValue).toArray());
    }

    public static double max(double... val) {
        double biggest = val.length == 0 ? 0 : val[0];
        for (double i : val) {
            if (i > biggest) {
                biggest = i;
            }
        }
        return biggest;
    }

    public static double maxFromList(List<Double> val) {
        return max(val.stream().mapToDouble(Double::doubleValue).toArray());
    }

    public static boolean hasRemainder(int xDiv, int yDev) {
        return xDiv % yDev != 0;
    }

    public static boolean dividesEvenlyEitherWay(int a, int b) {
        if (a == 0 || b == 0) {
            return false;
        }

        return a % b == 0 || b % a == 0;
    }

    public static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public static int lcm(int a, int b) {
        return abs(a * b) / gcd(a, b);
    }

    public static boolean coprime(int a, int b) {
        return gcd(a, b) == 1;
    }

    public static int power(int base, int exponent) {
        if (exponent < 0) {
            throw new IllegalArgumentException("Exponent must be non-negative");
        }

        int result = 1;

        for (int i = 0; i < exponent; i++) {
            result *= base;
        }

        return result;
    }

    public static double power(double base, int exponent) {
        if (exponent == 0) {
            return 1.0;
        }

        long exp = exponent;
        if (exp < 0) {
            base = 1.0 / base;
            exp = -exp;
        }

        double result = 1.0;
        while (exp > 0) {
            if ((exp & 1) == 1) {
                result *= base;
            }
            base *= base;
            exp >>= 1;
        }
        return result;
    }

    public static double power(double base, double exponent) {
        if (base == 0) {
            if (exponent > 0) {
                return 0;
            }
            throw new ArithmeticException("Undefined result");
        }

        if (base < 0) {
            if (exponent != (long) exponent) {
                throw new ArithmeticException(
                        "Negative base with fractional exponent"
                );
            }

            return power(-base, exponent) * ((long) exponent % 2 == 0 ? 1 : -1);
        }

        return exp(exponent * ln(base));
    }

    public static double exp(double x) {
        // Taylor series: e^x = 1 + x + x²/2! + ...
        double sum = 1;
        double term = 1;

        for (int i = 1; i <= 200; i++) {
            term *= x / i;
            sum += term;

            if (abs(term) < 1e-15) {
                break;
            }
        }

        return sum;
    }

    public static int modPow(int base, int exponent, int modulus) {
        if (exponent < 0) {
            throw new IllegalArgumentException("Exponent must be non-negative");
        }
        if (modulus == 0) {
            throw new ArithmeticException("Division by zero.");
        }

        long m = abs((long) modulus);
        long result = 1 % m;
        long b = ((base % m) + m) % m;
        long exp = exponent;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                result = (result * b) % m;
            }
            b = (b * b) % m;
            exp >>= 1;
        }

        return (int) result;
    }

    public static int modInverse(int a, int modulus) {
        if (modulus == 0) {
            throw new ArithmeticException("Division by zero.");
        }

        long m = abs((long) modulus);
        long b = ((a % m) + m) % m;

        // Iterative extended Euclidean algorithm
        long oldR = b, r = m;
        long oldS = 1, s = 0;
        while (r != 0) {
            long quotient = oldR / r;

            long tmp = r;
            r = oldR - quotient * r;
            oldR = tmp;

            tmp = s;
            s = oldS - quotient * s;
            oldS = tmp;
        }

        if (oldR != 1) {
            throw new ArithmeticException("Modular inverse exists only when GCD is 1.");
        }

        return (int) (((oldS % m) + m) % m);
    }

    public static double powerOfTwo(int n) {
        if (n < Double.MIN_EXPONENT || n > Double.MAX_EXPONENT) {
            throw new IllegalArgumentException("Result must fit in a double");
        }
        return Double.longBitsToDouble((long) (n + Double.MAX_EXPONENT) << 52);
    }

    public static int abs(int n) {
        if (n < 0) {
            return -n;
        }
        return n;
    }

    public static double abs(double n) {
        if (n < 0) {
            return -n;
        }
        return n;
    }

    public static long abs(long n) {
        if (n < 0) {
            return -n;
        }
        return n;
    }

    public static int sumOfDigits(int n) {
        int sum = 0;
        n = abs(n);

        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    public static int reverseNumber(int n) {
        int reversed = 0;
        int num = abs(n);

        while (num > 0) {
            reversed = reversed * 10 + (num % 10);
            num /= 10;
        }

        return (n < 0 ? -1 : 1) * reversed;
    }

    public static int countDigits(int n) {
        if (n == 0) {
            return 1;
        }

        int count = 0;
        int num = abs(n);

        while (num > 0) {
            count++;
            num /= 10;
        }

        return count;
    }

    public static boolean isEven(int n) {
        if (n == 0) {
            return true;
        }

        return n % 2 == 0;
    }

    public static boolean isOdd(int n) {
        if (n == 0) {
            return false;
        }

        return n % 2 != 0;
    }

    public static int nextPrime(int n) {
        if (n <= 2) {
            return 2;
        }

        int candidate = n;
        while (!isPrime(candidate)) {
            candidate++;
        }

        return candidate;
    }

    public static List<Integer> primeFactors(int n) {
        List<Integer> factors = new ArrayList<>();
        int num = abs(n);

        if (num <= 1) {
            return factors;
        }

        for (int factor = 2; factor <= num / factor; factor++) {
            while (num % factor == 0) {
                factors.add(factor);
                num /= factor;
            }
        }

        if (num > 1) {
            factors.add(num);
        }

        return factors;
    }

    public static boolean isComposite(int n) {
        return n > 1 && !isPrime(n);
    }

    public static boolean isDivisibleBy(int n, int divisor) {
        if (divisor == 0) {
            return false;
        }

        return n % divisor == 0;
    }

    public static boolean isPalindromeNumber(int n) {
        if (n < 0) {
            return false;
        }

        return n == reverseNumber(n);
    }

    public static boolean isArmstrongNumber(int n) {
        if (n < 0) {
            return false;
        }

        int digits = countDigits(n);
        int num = n;
        int sum = 0;

        while (num > 0) {
            int digit = num % 10;
            sum += power(digit, digits);
            num /= 10;
        }

        return sum == n;
    }

    public static int digitalRoot(int n) {
        int root = abs(n);

        while (root >= 10) {
            root = sumOfDigits(root);
        }

        return root;
    }

    public static int clamp(int value, int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("Minimum cannot be greater than maximum.");
        }

        if (value < min) {
            return min;
        }

        if (value > max) {
            return max;
        }

        return value;
    }

    public static double clamp(double value, double min, double max) {
        if (min > max) {
            throw new IllegalArgumentException("Minimum cannot be greater than maximum.");
        }

        if (value < min) {
            return min;
        }

        if (value > max) {
            return max;
        }

        return value;
    }

    public static boolean isBetween(int value, int min, int max) {
        return value >= min && value <= max;
    }

    public static boolean isPerfectSquare(int n) {
        if (n < 0) {
            return false;
        }

        long root = sqrt(n);
        return root * root == n;
    }

    public static int countSetBits(int n) {
        int count = 0;

        while (n != 0) {
            count++;
            n &= (n - 1);
        }

        return count;
    }

    public static double lerp(double a, double b, double t) {
        t = max(0.0, min(1.0, t));
        return a + (b - a) * t;
    }

    public static double lanczos(double x, int radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Lanczos radius must be positive.");
        }
        if (Double.isNaN(x)) {
            return Double.NaN;
        }
        if (abs(x) >= radius) {
            return 0.0;
        }
        return MtxTrig.sincPi(x) * MtxTrig.sincPi(x / radius);
    }

    public static int[] sieveOfEratosthenes(int limit) {
        if (limit < 2) {
            return new int[0];
        }

        boolean[] isPrime = new boolean[limit + 1];
        for (int i = 2; i <= limit; i++) {
            isPrime[i] = true;
        }

        for (int i = 2; i * i <= limit; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= limit; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        MtxList<Integer> primes = new MtxArrayList<>();
        for (int i = 2; i <= limit; i++) {
            if (isPrime[i]) {
                primes.add(i);
            }
        }

        int[] result = new int[primes.size()];
        for (int i = 0; i < primes.size(); i++) {
            result[i] = primes.get(i);
        }
        return result;
    }

    public static double roundToDecimals(double value, int decimals) {
        if (decimals < 0) {
            throw new IllegalArgumentException("Decimal places must be non-negative.");
        }

        double factor = power(10, decimals);
        return round(value * factor) / factor;
    }

    public static double cardinalCosinePi(double x) {
        return MtxTrig.coscPi(x);
    }

    public static double versinePi(double x) {
        return (x * cardinalCosinePi(x)) * PI;
    }

    public static double pythagoreanTheorem(double a, double b) {
        return sqrt(a * a + b * b);
    }

    public static double hypotenuse(double a, double b) {
        return MtxHypot.compute(a, b);
    }

    public static double floor(double x) {
        long i = (long) x;
        if (x >= 0 || x == i) {
            return i;
        }
        return i - 1;
    }

    public static double ceil(double x) {
        long i = (long) x;
        if (x <= 0 || x == i) {
            return i;
        }
        return i + 1;
    }

    public static long round(double x) {
        return (long) floor(x + 0.5);
    }

    public static double distanceBetweenPoints(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        return hypotenuse(dx, dy);
    }

    public static double haversine(double latitude1, double longitude1, double latitude2, double longitude2) {
        double sinHalfLatitudeDifference = MtxTrig.sin((latitude2 - latitude1) / 2.0);
        double sinHalfLongitudeDifference = MtxTrig.sin((longitude2 - longitude1) / 2.0);
        return (sinHalfLatitudeDifference * sinHalfLatitudeDifference) +
               (MtxTrig.cos(latitude1) * MtxTrig.cos(latitude2) * power(sinHalfLongitudeDifference, 2));
    }

    public static double sphericalDistance(
            double latitude1,
            double longitude1,
            double latitude2,
            double longitude2,
            double radius
    ) {
        double haversine = clamp(haversine(latitude1, longitude1, latitude2, longitude2), 0.0, 1.0);
        double centralAngle = 2.0 * MtxTrig.atan2(sqrt(haversine), sqrt(1.0 - haversine));
        return radius * centralAngle;
    }

    public static int highOrderBit(double x) {
        long transducer = Double.doubleToRawLongBits(x);
        return (int) (transducer >> 32);
    }

    public static double highOrderBit(double x, int high) {
        long transX = Double.doubleToRawLongBits(x);
        return Double.longBitsToDouble( (transX & 0x0000_0000_FFFF_FFFFL) | ((((long)high)) << 32) );
    }

    public static int lowOrderBit(double x) {
        long transducer = Double.doubleToRawLongBits(x);
        return (int) transducer;
    }

    public static double lowOrderBit(double x, int low) {
        long transX = Double.doubleToRawLongBits(x);
        return Double.longBitsToDouble((transX & 0xFFFF_FFFF_0000_0000L) | (low & 0x0000_0000_FFFF_FFFFL));
    }

    public static double copySign(double magnitude, double sign) {
        return Double.longBitsToDouble(
                (Double.doubleToRawLongBits(sign) & (1L << (Double.SIZE - 1)))
              | (Double.doubleToRawLongBits(magnitude)
                & (((1L << (Double.SIZE - 53)) - 1) << (53 - 1) | ((1L << (53 - 1)) - 1))
                )
        );
    }

    public static int frobeniusNumber(int[] values) {
        MtxSort.sort(values);
        int gcd = values[0];
        for (int coin : values) {
            if (coin <= 0) {
                throw new IllegalArgumentException("All values must be positive.");
            }
            gcd = gcd(gcd, coin);
        }

        if (gcd != 1) {
            throw new IllegalArgumentException("Frobenius number exists only when GCD is 1.");
        }

        int max = values[values.length - 1];
        boolean[] dp = new boolean[max * max + 1];
        dp[0] = true;

        int largestImpossible = -1;
        for (int amount = 1; amount < dp.length; amount++) {
            for (int coin : values) {
                if (amount >= coin && dp[amount - coin]) {
                    dp[amount] = true;
                    break;
                }
            }
            if (!dp[amount]) {
                largestImpossible = amount;
            }
        }
        return largestImpossible;
    }

    /**
     * Returns { gcd, x, y } Such that <code> a*x + b*y = gcd(a,b) </code>
     * @param a
     * @param b
     * @return <code> BigInteger[]{gcd, x, y} </code>
     */
    public static BigInteger[] extendedGCD(BigInteger a, BigInteger b) {
        if (b.equals(BigInteger.ZERO)) {
            return new BigInteger[] {
                    a, BigInteger.ONE, BigInteger.ZERO
            };
        }

        BigInteger[] result = extendedGCD(b, a.mod(b));

        BigInteger gcd = result[0];
        BigInteger x = result[2];
        BigInteger y = result[1].subtract(
                a.divide(b).multiply(result[2])
        );

        return new BigInteger[] { gcd, x, y };
    }

    public static BigInteger chineseRemainderTheorem(BigInteger[] remainders, BigInteger[] moduli) {
        if (remainders.length == 0 || remainders.length != moduli.length) {
            throw new IllegalArgumentException("Invalid input.");
        }

        BigInteger x = remainders[0];
        BigInteger m = moduli[0];
        if (m.signum() <= 0) {
            throw new IllegalArgumentException("Moduli must be positive.");
        }

        x = x.mod(m);
        for (int i = 1; i < remainders.length; i++) {
            BigInteger a = remainders[i];
            BigInteger n = moduli[i];
            if (n.signum() <= 0) {
                throw new IllegalArgumentException("Moduli must be positive.");
            }

            BigInteger[] extGCD = extendedGCD(m, n);
            BigInteger gcd = extGCD[0];
            BigInteger inverse = extGCD[1];

            a = a.mod(n);
            BigInteger difference = a.subtract(x);
            if (!difference.remainder(gcd).equals(BigInteger.ZERO)) {
                throw new ArithmeticException("No solution exists.");
            }

            BigInteger mReduced = m.divide(gcd);
            BigInteger nReduced = n.divide(gcd);
            BigInteger k = difference.divide(gcd)
                    .multiply(inverse)
                    .mod(nReduced);

            x = x.add(m.multiply(k));
            m = m.multiply(nReduced);
            x = x.mod(m);
        }

        return x;
    }

    public static int sign(int n) {
        return Integer.compare(n, 0);
    }

    public static double sign(double n) {
        return Math.signum(n);
    }

    public static double reciprocal(double n) {
        return 1.0 / n;
    }

    public static int modulo(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero.");
        }

        return ((a % b) + abs(b)) % abs(b);
    }

    public static double fractionalPart(double n) {
        return n - floor(n);
    }

    public static double integerPart(double n) {
        return n < 0 ? ceil(n) : floor(n);
    }

    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static int nextPowerOfTwo(int n) {
        if (n <= 0) {
            return 1;
        }
        if (n > (1 << 30)) {
            throw new ArithmeticException("Overflow: next power of two exceeds int range.");
        }

        n--;
        n |= n >> 1;
        n |= n >> 2;
        n |= n >> 4;
        n |= n >> 8;
        n |= n >> 16;

        return n + 1;
    }

    public static int floorPowerOfTwo(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("Input must be at least 1.");
        }

        return highestOneBit(n);
    }

    public static double signum(double d) {
        return (d == 0.0 || Double.isNaN(d)) ? d : copySign(1.0, d);
    }

    public static boolean isPowerOfN(int n, int base) {
        if (base < 2) {
            throw new IllegalArgumentException("Base must be at least 2.");
        }
        if (n < 1) {
            return false;
        }

        while (n % base == 0) {
            n /= base;
        }

        return n == 1;
    }

    public static int floorPowerOfN(int n, int base) {
        if (base < 2) {
            throw new IllegalArgumentException("Base must be at least 2.");
        }
        if (n < 1) {
            throw new IllegalArgumentException("Input must be at least 1.");
        }

        int power = 1;
        while (power <= n / base) {
            power *= base;
        }

        return power;
    }

    public static int nextPowerOfN(int n, int base) {
        if (base < 2) {
            throw new IllegalArgumentException("Base must be at least 2.");
        }
        if (n <= 1) {
            return 1;
        }

        int power = 1;
        while (power < n) {
            if (power > Integer.MAX_VALUE / base) {
                throw new ArithmeticException("Overflow: next power exceeds int range.");
            }
            power *= base;
        }

        return power;
    }

    public static boolean isPowerOfTen(int n) {
        return isPowerOfN(n, 10);
    }

    public static int nextPowerOfTen(int n) {
        if (n <= 1) {
            return 1;
        }
        if (n > 1000000000) {
            throw new ArithmeticException("Overflow: next power of ten exceeds int range.");
        }

        int power = 1;
        while (power < n) {
            power *= 10;
        }

        return power;
    }

    public static int floorPowerOfTen(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("Input must be at least 1.");
        }

        int power = 1;
        while (power <= n / 10) {
            power *= 10;
        }

        return power;
    }

    public static boolean isPerfectPower(int n) {
        if (n == 1) {
            return true;
        }
        if (n < 1) {
            return false;
        }

        for (int base = 2; base <= n / base; base++) {
            if (isPowerOfN(n, base)) {
                return true;
            }
        }

        return false;
    }

    public static int numberOfLeadingZeros(int i) {
        if (i <= 0) {
            return i == 0 ? 32 : 0;
        }

        int n = 31;
        if (i >= 1 << 16) {
            n -= 16;
            i >>>= 16;
        }
        if (i >= 1 <<  8) {
            n -=  8;
            i >>>=  8;
        }
        if (i >= 1 <<  4) {
            n -=  4;
            i >>>=  4;
        }
        if (i >= 1 <<  2) {
            n -=  2;
            i >>>=  2;
        }
        return n - (i >>> 1);
    }

    public static int numberOfTrailingZeros(int i) {
        i = ~i & (i - 1);
        if (i <= 0) {
            return i & 32;
        }

        int n = 1;
        if (i > 1 << 16) {
            n += 16;
            i >>>= 16;
        }
        if (i > 1 <<  8) {
            n +=  8;
            i >>>=  8;
        }
        if (i > 1 <<  4) {
            n +=  4;
            i >>>=  4;
        }
        if (i > 1 <<  2) {
            n +=  2;
            i >>>=  2;
        }
        return n + (i >>> 1);
    }

    public static int highestOneBit(int i) {
        return i & (0x80000000 >>> numberOfLeadingZeros(i));
    }

    public static int lowestOneBit(int i) {
        return i & -i;
    }

    public static int reverseBits(int i) {
        i = ((i & 0x55555555) << 1) | ((i >>> 1) & 0x55555555);
        i = ((i & 0x33333333) << 2) | ((i >>> 2) & 0x33333333);
        i = ((i & 0x0f0f0f0f) << 4) | ((i >>> 4) & 0x0f0f0f0f);
        i = ((i & 0x00ff00ff) << 8) | ((i >>> 8) & 0x00ff00ff);
        return (i << 16) | (i >>> 16);
    }

    public static double minkowskiQuestionMark(int numerator, int denominator) {
        if (denominator == 0 || numerator < 0 || numerator > denominator) {
            throw new IllegalArgumentException("Require ( 0 <= numerator <= denominator )");
        }

        double result = 0.0;
        int cumulative = 0;
        int sign = 1;

        while (true) {
            int a = numerator == 0 ? 0 : denominator / numerator;

            if (numerator == 0) {
                break;
            }

            cumulative += a;
            result += sign * Math.pow(2.0, 1 - cumulative);

            sign = -sign;

            int remainder = denominator % numerator;
            denominator = numerator;
            numerator = remainder;
        }

        return result;
    }

    public static boolean isFinite(double d) {
        return abs(d) <= Double.MAX_VALUE;
    }

    public static double erf(double x) {
        if (Double.isNaN(x)) {
            return Double.NaN;
        }
        if (x == 0.0) {
            return x;
        }
        if (x == Double.POSITIVE_INFINITY) {
            return 1.0;
        }
        if (x == Double.NEGATIVE_INFINITY) {
            return -1.0;
        }

        double magnitude = abs(x);
        if (magnitude < 1e-150) {
            return x * (2.0 / sqrt(PI));
        }
        double squared = magnitude * magnitude;
        double result = squared < 1.5 ? erfLowerGamma(squared) : 1.0 - erfcUpperGamma(squared);
        return x < 0.0 ? -result : result;
    }

    public static double normalCdf(double z) {
        if (Double.isNaN(z)) {
            return Double.NaN;
        }
        if (z == Double.POSITIVE_INFINITY) {
            return 1.0;
        }
        if (z == Double.NEGATIVE_INFINITY) {
            return 0.0;
        }

        double scaled = abs(z) / sqrt(2.0);
        double tail = 0.5 * erfcPositive(scaled);
        return z < 0.0 ? tail : 1.0 - tail;
    }

    private static double erfLowerGamma(double squared) {
        // P(1/2, x^2) = exp(-x^2) * 2|x|/sqrt(pi) * sum.
        double term = 1.0;
        double sum = 1.0;
        for (int n = 1; n < 1000; n++) {
            term *= squared / (n + 0.5);
            sum += term;
            if (term <= sum * 1e-16) {
                break;
            }
        }
        return exp(-squared) * (2.0 * sqrt(squared) / sqrt(PI)) * sum;
    }

    private static double erfcPositive(double x) {
        if (x == 0.0) {
            return 1.0;
        }
        return erfcUpperGamma(x * x);
    }

    private static double erfcUpperGamma(double squared) {
        if (Double.isInfinite(squared)) {
            return 0.0;
        }

        // Continued fraction for Q(1/2, x^2), evaluated with Lentz's method.
        final double tiny = 1e-300;
        double b = squared + 0.5;
        double c = 1.0 / tiny;
        double d = 1.0 / b;
        double fraction = d;
        for (int i = 1; i < 1000; i++) {
            double a = -i * (i - 0.5);
            b += 2.0;
            d = a * d + b;
            if (abs(d) < tiny) {
                d = tiny;
            }
            c = b + a / c;
            if (abs(c) < tiny) {
                c = tiny;
            }
            d = 1.0 / d;
            double delta = d * c;
            fraction *= delta;
            if (abs(delta - 1.0) < 1e-15) {
                break;
            }
        }

        return exp(-squared + 0.5 * ln(squared) - 0.5 * ln(PI)) * fraction;
    }
}
