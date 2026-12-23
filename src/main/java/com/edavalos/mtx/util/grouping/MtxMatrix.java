package com.edavalos.mtx.util.grouping;

import com.edavalos.mtx.util.math.MtxMath;
import com.edavalos.mtx.util.string.MtxStringUtil;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.HashMap;
import java.util.function.IntUnaryOperator;
import java.util.regex.Pattern;

public class MtxMatrix implements Cloneable {
    protected static final String ERROR_IDX_OOB = "Index %d out of bounds for length %d";
    protected static final String ERROR_DIFFERING_ROWS = "Cannot %s matrices with differing number of rows!";
    protected static final String ERROR_DIFFERING_COLS = "Cannot %s matrices with differing number of columns!";
    protected static final String ERROR_DIFFERING_ROWS_COLS = "The number of columns in the first matrix must be the " +
                                                               "same as the number of rows in the second matrix! " +
                                                               "First matrix's columns: %d, second matrix's rows: %d";
    protected static final String ERROR_NOT_SQUARE = "Matrix must be square! (rows == cols)";

    private static final HashMap<Integer, MtxMatrix> identityMatrices = new HashMap<>();

    private final int rows;
    private final int cols;
    private int[][] matrix;


    // ----------------------- Constructors ------------------------

    public MtxMatrix(int rows, int columns) {
        this.matrix = new int[rows][columns];
        this.rows = rows;
        this.cols = columns;
    }

    public MtxMatrix(int[]... rows) {
        int columns = 0;
        for (int[] row : rows) {
            if (row.length > columns) {
                columns = row.length;
            }
        }
        for (int i = 0; i < rows.length; i++) {
            int[] newRow = new int[columns];
            for (int j = 0; j < rows[i].length; j++) {
                newRow[j] = rows[i][j];
            }
            rows[i] = newRow;
        }

        this.matrix = rows;
        this.rows = rows.length;
        this.cols = columns;
    }


    // ---------------------- Private Methods ----------------------

    private void validateIndices(int row, int column) {
        if (row < 0 || row >= this.rows) {
            throw new IndexOutOfBoundsException(String.format(ERROR_IDX_OOB, row, this.rows));
        }
        if (column < 0 || column >= this.cols) {
            throw new IndexOutOfBoundsException(String.format(ERROR_IDX_OOB, column, this.cols));
        }
    }

    private MtxMatrix rotate(boolean clockwise, int times) {
        if (times < 0) {
            throw new IllegalArgumentException("Times must be nonnegative");
        }
        if (!this.isSquare()) {
            throw new IllegalArgumentException(ERROR_NOT_SQUARE);
        }

        int turns = times % 4;
        if (turns == 0) {
            return copy();
        }
        MtxMatrix rotated = this.rotate(clockwise);
        for (int i = 1; i < turns; i++) {
            rotated = rotated.rotate(clockwise);
        }
        return rotated;
    }

    private static BigInteger[][] multiplyBigIntegerMatrices(BigInteger[][] left, BigInteger[][] right) {
        int n = left.length;
        BigInteger[][] product = new BigInteger[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                BigInteger sum = BigInteger.ZERO;
                for (int k = 0; k < n; k++) {
                    sum = sum.add(left[r][k].multiply(right[k][c]));
                }
                product[r][c] = sum;
            }
        }
        return product;
    }


    // ------------------------- Getters --------------------------

    public int getValueAt(int row, int column) {
        validateIndices(row, column);
        return this.matrix[row][column];
    }

    public int[][] getRows() {
        int[][] rowsCopy = new int[this.rows][this.cols];
        for (int r = 0; r < this.rows; r++) {
            rowsCopy[r] = this.matrix[r].clone();
        }
        return rowsCopy;
    }

    public int[] getRow(int row) {
        if (row < 0 || row >= this.rows) {
            throw new IndexOutOfBoundsException(String.format(ERROR_IDX_OOB, row, this.rows));
        }
        return this.matrix[row].clone();
    }

    public int[][] getColumns() {
        int[][] columnsCopy = new int[this.cols][this.rows];
        for (int c = 0; c < this.cols; c++) {
            for (int r = 0; r < this.rows; r++) {
                columnsCopy[c][r] = this.matrix[r][c];
            }
        }
        return columnsCopy;
    }

    public int[] getColumn(int column) {
        if (column < 0 || column >= this.cols) {
            throw new IndexOutOfBoundsException(String.format(ERROR_IDX_OOB, column, this.cols));
        }
        int[] columnCopy = new int[this.rows];
        for (int r = 0; r < this.rows; r++) {
            columnCopy[r] = this.matrix[r][column];
        }
        return columnCopy;
    }

    @Override
    public String toString() {
        if (this.rows == 0) {
            return "[ ]";
        }

        int maxLen = 0;
        int maxEnd = 0;
        for (int i = 0; i < this.rows; i++) {
            int intLen;
            for (int j = 0; j < this.cols; j++) {
                intLen = String.valueOf(this.matrix[i][j]).length();
                if (intLen > maxLen) {
                    maxLen = intLen;
                }
            }
            intLen = String.valueOf(this.matrix[i][this.cols - 1]).length();
            if (intLen > maxEnd) {
                maxEnd = intLen;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.rows; i++) {
            sb.append("  [");
            for (int j = 0; j < this.cols - 1; j++) {
                sb.append(MtxStringUtil.rightPad(this.matrix[i][j] + ", ", maxLen + 2));
            }
            sb.append(MtxStringUtil.rightPad(String.valueOf(this.matrix[i][this.cols - 1]), maxEnd));
            sb.append("],\n");
        }
        sb.append("eod");

        return sb.toString()
                 .replaceFirst(Pattern.quote("  ["), "[ [")
                 .replace("],\neod", "] ]");
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) {
            return false;
        }
        if (!(o instanceof MtxMatrix otherMatrix)) {
            return false;
        }

        if (this.rows != otherMatrix.rows) {
            return false;
        }
        if (this.cols != otherMatrix.cols) {
            return false;
        }

        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                if (this.matrix[r][c] != otherMatrix.matrix[r][c]) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public MtxMatrix clone() {
        try {
            MtxMatrix clone = shallowClone();
            clone.matrix = this.matrix.clone();
            for (int r = 0; r < this.rows; r++) {
                clone.matrix[r] = this.matrix[r].clone();
            }
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    MtxMatrix shallowClone() throws CloneNotSupportedException {
        return (MtxMatrix) super.clone();
    }

    public MtxMatrix copy() {
        int r = this.rows;
        int c = this.cols;
        MtxMatrix copy = new MtxMatrix(r, c);
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                copy.setValueAt(i, j, this.matrix[i][j]);
            }
        }
        return copy;
    }

    public MtxMatrix submatrix(int startRow, int startColumn, int endRow, int endColumn) {
        if (startRow < 0 || startRow > endRow || endRow > this.rows ||
            startColumn < 0 || startColumn > endColumn || endColumn > this.cols) {
            throw new IndexOutOfBoundsException("Invalid submatrix range");
        }

        MtxMatrix result = new MtxMatrix(endRow - startRow, endColumn - startColumn);
        for (int r = startRow; r < endRow; r++) {
            System.arraycopy(this.matrix[r], startColumn, result.matrix[r - startRow], 0, endColumn - startColumn);
        }
        return result;
    }

    public MtxMatrix transpose() {
        MtxMatrix t = new MtxMatrix(this.cols, this.rows);
        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                t.setValueAt(c, r, this.matrix[r][c]);
            }
        }
        return t;
    }

    public MtxMatrix hadamardProduct(MtxMatrix other) {
        if (this.rows != other.rows) {
            throw new IndexOutOfBoundsException(String.format(ERROR_DIFFERING_ROWS, "multiply"));
        }
        if (this.cols != other.cols) {
            throw new IndexOutOfBoundsException(String.format(ERROR_DIFFERING_COLS, "multiply"));
        }

        MtxMatrix product = new MtxMatrix(this.rows, this.cols);
        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                product.matrix[r][c] = this.matrix[r][c] * other.matrix[r][c];
            }
        }
        return product;
    }

    public MtxMatrix map(IntUnaryOperator operator) {
        if (operator == null) {
            throw new NullPointerException("operator");
        }
        MtxMatrix mapped = new MtxMatrix(this.rows, this.cols);
        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                mapped.matrix[r][c] = operator.applyAsInt(this.matrix[r][c]);
            }
        }
        return mapped;
    }

    public MtxMatrix rotate(boolean clockwise) {
        if (!this.isSquare()) {
            throw new IllegalArgumentException(ERROR_NOT_SQUARE);
        }
        int n = this.rows;
        MtxMatrix rot = new MtxMatrix(n, n);
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (clockwise) {
                    rot.setValueAt(c, n - 1 - r, this.matrix[r][c]);
                } else {
                    rot.setValueAt(n - 1 - c, r, this.matrix[r][c]);
                }
            }
        }
        return rot;
    }

    public MtxMatrix rotateClockwise() {
        return this.rotateClockwise(1);
    }

    public MtxMatrix rotateClockwise(int times) {
        return this.rotate(true, times);
    }

    public MtxMatrix rotateCounterclockwise() {
        return this.rotateCounterclockwise(1);
    }

    public MtxMatrix rotateCounterclockwise(int times) {
        return this.rotate(false, times);
    }

    public MtxMatrix rotate180() {
        return this.rotate(true, 2);
    }

    public boolean isSquare() {
        return this.rows == this.cols;
    }

    public boolean isSymmetric() {
        if (!this.isSquare()) {
            return false;
        }
        int n = this.rows;
        for (int r = 0; r < n; r++) {
            for (int c = r + 1; c < n; c++) {
                if (this.matrix[r][c] != this.matrix[c][r]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isHankel() {
        if (this.rows == 0 || this.cols == 0) {
            return false;
        }
        for (int r = 1; r < this.rows; r++) {
            for (int c = 0; c < this.cols - 1; c++) {
                if (this.matrix[r][c] != this.matrix[r - 1][c + 1]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isToeplitz() {
        if (this.rows == 0 || this.cols == 0) {
            return false;
        }
        for (int r = 1; r < this.rows; r++) {
            for (int c = 1; c < this.cols; c++) {
                if (this.matrix[r][c] != this.matrix[r - 1][c - 1]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isCentrosymmetric() {
        if (!this.isSquare() || this.rows == 0) {
            return false;
        }
        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                if (this.matrix[r][c] != this.matrix[this.rows - 1 - r][this.cols - 1 - c]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isPersymmetric() {
        if (!this.isSquare() || this.rows == 0) {
            return false;
        }
        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols - 1 - r; c++) {
                if (this.matrix[r][c] != this.matrix[this.rows - 1 - c][this.cols - 1 - r]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isIdentity() {
        if (!this.isSquare() || this.rows == 0) {
            return false;
        }
        int n = this.rows;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int expected = (r == c) ? 1 : 0;
                if (this.matrix[r][c] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isZero() {
        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                if (this.matrix[r][c] != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isDiagonal() {
        if (!this.isSquare() || this.rows == 0) {
            return false;
        }
        int n = this.rows;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (r != c && this.matrix[r][c] != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isInvertible() {
        return this.isSquare() && this.determinant() != 0;
    }

    public boolean isIdempotent() {
        if (!this.isSquare() || this.rows == 0) {
            return false;
        }
        int n = this.rows;
        BigInteger[][] values = new BigInteger[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                values[r][c] = BigInteger.valueOf(this.matrix[r][c]);
            }
        }
        BigInteger[][] squared = multiplyBigIntegerMatrices(values, values);
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                if (!squared[r][c].equals(values[r][c])) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isNilpotent() {
        if (!this.isSquare() || this.rows == 0) {
            return false;
        }
        int n = this.rows;
        BigInteger[][] base = new BigInteger[n][n];
        BigInteger[][] power = new BigInteger[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                base[r][c] = BigInteger.valueOf(this.matrix[r][c]);
                power[r][c] = r == c ? BigInteger.ONE : BigInteger.ZERO;
            }
        }
        // A nilpotent n by n matrix always satisfies A^n = 0.
        int exponent = n;
        while (exponent > 0) {
            if ((exponent & 1) != 0) {
                power = multiplyBigIntegerMatrices(power, base);
            }
            exponent /= 2;
            if (exponent > 0) {
                base = multiplyBigIntegerMatrices(base, base);
            }
        }
        for (BigInteger[] row : power) {
            for (BigInteger value : row) {
                if (value.signum() != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isUpperTriangular() {
        if (!this.isSquare() || this.rows == 0) {
            return false;
        }
        for (int r = 1; r < this.rows; r++) {
            for (int c = 0; c < r; c++) {
                if (this.matrix[r][c] != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isLowerTriangular() {
        if (!this.isSquare() || this.rows == 0) {
            return false;
        }
        for (int r = 0; r < this.rows; r++) {
            for (int c = r + 1; c < this.cols; c++) {
                if (this.matrix[r][c] != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public int trace() {
        if (!this.isSquare()) {
            throw new IllegalArgumentException(ERROR_NOT_SQUARE);
        }
        int traceVal = 0;
        for (int i = 0; i < this.rows; i++) {
            traceVal += this.matrix[i][i];
        }
        return traceVal;
    }

    public MtxMatrix minor(int rowToRemove, int colToRemove) {
        int n = this.rows;
        MtxMatrix sub = new MtxMatrix(n - 1, n - 1);
        int subR = 0;
        for (int r = 0; r < n; r++) {
            if (r == rowToRemove) {
                continue;
            }
            int subC = 0;
            for (int c = 0; c < n; c++) {
                if (c == colToRemove) {
                    continue;
                }
                sub.setValueAt(subR, subC, this.matrix[r][c]);
                subC++;
            }
            subR++;
        }
        return sub;
    }

    public int determinant() {
        if (!this.isSquare()) {
            throw new IllegalArgumentException(ERROR_NOT_SQUARE);
        }
        if (this.rows == 0) {
            return 1;
        }
        if (this.rows == 1) {
            return this.matrix[0][0];
        }
        if (this.rows == 2) {
            return this.matrix[0][0] * this.matrix[1][1] - this.matrix[0][1] * this.matrix[1][0];
        }

        int n = this.rows;
        BigInteger[][] values = new BigInteger[n][n];
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                values[r][c] = BigInteger.valueOf(this.matrix[r][c]);
            }
        }

        // Bareiss elimination keeps intermediate values integral.
        BigInteger previousPivot = BigInteger.ONE;
        boolean negate = false;
        for (int k = 0; k < n - 1; k++) {
            if (values[k][k].signum() == 0) {
                int pivotRow = k + 1;
                while (pivotRow < n && values[pivotRow][k].signum() == 0) {
                    pivotRow++;
                }
                if (pivotRow == n) {
                    return 0;
                }
                BigInteger[] temp = values[k];
                values[k] = values[pivotRow];
                values[pivotRow] = temp;
                negate = !negate;
            }

            BigInteger pivot = values[k][k];
            for (int r = k + 1; r < n; r++) {
                for (int c = k + 1; c < n; c++) {
                    values[r][c] = values[r][c].multiply(pivot)
                            .subtract(values[r][k].multiply(values[k][c]))
                            .divide(previousPivot);
                }
                values[r][k] = BigInteger.ZERO;
            }
            previousPivot = pivot;
        }

        BigInteger determinant = values[n - 1][n - 1];
        return (negate ? determinant.negate() : determinant).intValue();
    }


    // ------------------------- Mutators --------------------------

    public void setValueAt(int row, int column, int newValue) {
        validateIndices(row, column);
        this.matrix[row][column] = newValue;
    }

    public void add(MtxMatrix otherMatrix) {
        MtxMath.twoDimensionArrayCopy(
                MtxMatrix.addTogether(this, otherMatrix).matrix,
                this.matrix
        );
    }

    public void subtract(MtxMatrix otherMatrix) {
        MtxMath.twoDimensionArrayCopy(
                MtxMatrix.subtractSecondFromFirst(this, otherMatrix).matrix,
                this.matrix
        );
    }

    public void scale(int scalar) {
        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                this.matrix[r][c] *= scalar;
            }
        }
    }

    public void pow(int n) {
        if (!this.isSquare()) {
            throw new IllegalArgumentException(ERROR_NOT_SQUARE);
        }
        if (n < 0) {
            throw new IllegalArgumentException("Matrix power must be non-negative!");
        }
        if (n == 0) {
            for (int i = 0; i < this.rows; i++) {
                Arrays.fill(this.matrix[i], 0);
                this.matrix[i][i] = 1;
            }
            return;
        }
        if (n == 1) {
            return;
        }

        MtxMatrix result = new MtxMatrix(this.rows, this.rows);
        for (int i = 0; i < this.rows; i++) {
            result.setValueAt(i, i, 1);
        }
        MtxMatrix base = this.copy();

        int exp = n;
        while (exp > 0) {
            if (exp % 2 == 1) {
                result = dotProduct(result, base);
            }
            exp /= 2;
            if (exp > 0) {
                base = dotProduct(base, base);
            }
        }
        MtxMath.twoDimensionArrayCopy(result.matrix, this.matrix);
    }


    // ------------------------- Utilities -------------------------

    public static MtxMatrix pow(MtxMatrix m, int n) {
        m = m.copy();
        m.pow(n);
        return m;
    }

    public static MtxMatrix addTogether(MtxMatrix m1, MtxMatrix m2) {
        return MtxMatrix.addOrSubtract(m1, m2, true);
    }

    public static MtxMatrix subtractSecondFromFirst(MtxMatrix m1, MtxMatrix m2) {
        return MtxMatrix.addOrSubtract(m1, m2, false);
    }

    private static MtxMatrix addOrSubtract(MtxMatrix m1, MtxMatrix m2, boolean isAddition) {
        String action = isAddition ? "add" : "subtract";
        if (m1.rows != m2.rows) {
            throw new IndexOutOfBoundsException(String.format(ERROR_DIFFERING_ROWS, action));
        }
        if (m1.cols != m2.cols) {
            throw new IndexOutOfBoundsException(String.format(ERROR_DIFFERING_COLS, action));
        }

        MtxMatrix newMatrix = new MtxMatrix(m1.rows, m2.cols);
        for (int r = 0; r < m1.rows; r++) {
            for (int c = 0; c < m1.cols; c++) {
                int newVal = m1.getValueAt(r, c);
                if (isAddition) {
                    newVal += m2.getValueAt(r, c);
                } else {
                    newVal -= m2.getValueAt(r, c);
                }
                newMatrix.setValueAt(r, c, newVal);
            }
        }
        return newMatrix;
    }

    public static MtxMatrix dotProduct(MtxMatrix m1, MtxMatrix m2) {
        if (m1.cols != m2.rows) {
            throw new IllegalArgumentException(String.format(ERROR_DIFFERING_ROWS_COLS, m1.cols, m2.rows));
        }

        MtxMatrix product = new MtxMatrix(m1.rows, m2.cols);
        for (int r = 0; r < m1.rows; r++) {
            int[] leftRow = m1.matrix[r];
            int[] productRow = product.matrix[r];
            for (int k = 0; k < m1.cols; k++) {
                int leftValue = leftRow[k];
                int[] rightRow = m2.matrix[k];
                for (int c = 0; c < m2.cols; c++) {
                    productRow[c] += leftValue * rightRow[c];
                }
            }
        }
        return product;
    }

    public static MtxMatrix getIdentityMatrix(int size) {
        if (identityMatrices.containsKey(size)) {
            return identityMatrices.get(size);
        }

        MtxMatrix I = new MtxMatrix(size, size);
        for (int i = 0; i < size; i++) {
            I.setValueAt(i, i, 1);
        }
        identityMatrices.put(size, I);
        return I;
    }

    public static int trace(MtxMatrix m) {
        return m.trace();
    }

    public static int determinant(MtxMatrix m) {
        return m.determinant();
    }

    public static MtxMatrix transpose(MtxMatrix m) {
        return m.transpose();
    }

    // @TODO: Add static methods (utilities) for other getters
}
