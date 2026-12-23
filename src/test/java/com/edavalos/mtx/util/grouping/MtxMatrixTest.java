package com.edavalos.mtx.util.grouping;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MtxMatrixTest {
    private MtxMatrix mtxMatrix;

    @BeforeEach
    public void setUp() {
        mtxMatrix = new MtxMatrix(
                new int[]{1,2,3},
                new int[]{4,5,6},
                new int[]{7,8,9}
        );
    }

    @Nested
    public class ToStringTests {

        @Test
        public void testToString_sameLengths() {
            String expected = "[ [1, 2, 3],\n" +
                              "  [4, 5, 6],\n" +
                              "  [7, 8, 9] ]";
            assertEquals(expected, mtxMatrix.toString());
        }

        @Test
        public void testToString_differentLengths() {
            String expected = "[ [1,   25,  3 ],\n" +
                              "  [487, 5,   62],\n" +
                              "  [70,  812, 9 ] ]";
            assertEquals(expected, new MtxMatrix(
                    new int[]{1,25,3},
                    new int[]{487,5,62},
                    new int[]{70,812,9}
            ).toString());
        }

        @Test
        public void testToString_negatives() {
            String expected = "[ [1,   -25, 3 ],\n" +
                              "  [487, 5,   62],\n" +
                              "  [-70, 812, -9] ]";
            assertEquals(expected, new MtxMatrix(
                    new int[]{1,-25,3},
                    new int[]{487,5,62},
                    new int[]{-70,812,-9}
            ).toString());
        }

        @Test
        public void testToString_empty() {
            String expected = "[ [0, 0, 0],\n" +
                              "  [0, 0, 0],\n" +
                              "  [0, 0, 0] ]";
            assertEquals(expected, new MtxMatrix(3, 3).toString());
        }

        @Test
        public void testToString_blank() {
            String expected = "[ ]";
            assertEquals(expected, new MtxMatrix(0, 0).toString());
        }
    }

    @Nested
    public class SetAndGetValueAtTests {
        private static final int[][] EQUIVALENT_MATRIX = new int[][]{
                new int[]{1, 2, 3},
                new int[]{4, 5, 6},
                new int[]{7, 8, 9}
        };

        @Test
        public void testGetValueAt() {
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    assertEquals(EQUIVALENT_MATRIX[r][c], mtxMatrix.getValueAt(r, c));
                }
            }
        }

        @Test
        public void testSetValueAt() {
            MtxMatrix otherMatrix = new MtxMatrix(3, 3);
            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    otherMatrix.setValueAt(r, c, EQUIVALENT_MATRIX[r][c]);
                }
            }

            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    assertEquals(EQUIVALENT_MATRIX[r][c], otherMatrix.getValueAt(r, c));
                }
            }
        }

        @Test
        public void testValidateIndices_negativeIndex() {
            IndexOutOfBoundsException negativeRowEx = assertThrows(
                    IndexOutOfBoundsException.class,
                    () -> mtxMatrix.getValueAt(-1, 1)
            );
            IndexOutOfBoundsException negativeColEx = assertThrows(
                    IndexOutOfBoundsException.class,
                    () -> mtxMatrix.getValueAt(1, -1)
            );

            assertEquals("Index -1 out of bounds for length 3", negativeRowEx.getMessage());
            assertEquals("Index -1 out of bounds for length 3", negativeColEx.getMessage());
        }

        @Test
        public void testValidateIndices_outOfBoundsIndex() {
            IndexOutOfBoundsException rowTooBig = assertThrows(
                    IndexOutOfBoundsException.class,
                    () -> mtxMatrix.getValueAt(3, 1)
            );
            IndexOutOfBoundsException colTooBig = assertThrows(
                    IndexOutOfBoundsException.class,
                    () -> mtxMatrix.getValueAt(1, 3)
            );

            assertEquals("Index 3 out of bounds for length 3", rowTooBig.getMessage());
            assertEquals("Index 3 out of bounds for length 3", colTooBig.getMessage());
        }
    }

    @Nested
    public class GetRowsAndColumnsTests {

        @Test
        public void testGetRow_returnsIndependentArray() {
            int[] row = mtxMatrix.getRow(1);

            assertArrayEquals(new int[]{4, 5, 6}, row);
            row[0] = 100;
            assertEquals(4, mtxMatrix.getValueAt(1, 0));
        }

        @Test
        public void testGetColumn_returnsIndependentArray() {
            int[] column = mtxMatrix.getColumn(1);

            assertArrayEquals(new int[]{2, 5, 8}, column);
            column[0] = 100;
            assertEquals(2, mtxMatrix.getValueAt(0, 1));
        }

        @Test
        public void testGetRow_outOfBounds() {
            assertEquals("Index -1 out of bounds for length 3", assertThrows(
                    IndexOutOfBoundsException.class,
                    () -> mtxMatrix.getRow(-1)
            ).getMessage());
            assertEquals("Index 3 out of bounds for length 3", assertThrows(
                    IndexOutOfBoundsException.class,
                    () -> mtxMatrix.getRow(3)
            ).getMessage());
        }

        @Test
        public void testGetColumn_outOfBounds() {
            assertEquals("Index -1 out of bounds for length 3", assertThrows(
                    IndexOutOfBoundsException.class,
                    () -> mtxMatrix.getColumn(-1)
            ).getMessage());
            assertEquals("Index 3 out of bounds for length 3", assertThrows(
                    IndexOutOfBoundsException.class,
                    () -> mtxMatrix.getColumn(3)
            ).getMessage());
        }

        @Test
        public void testGetRows_returnsIndependentArrays() {
            int[][] rows = mtxMatrix.getRows();

            assertArrayEquals(new int[]{1, 2, 3}, rows[0]);
            assertArrayEquals(new int[]{4, 5, 6}, rows[1]);
            assertArrayEquals(new int[]{7, 8, 9}, rows[2]);

            rows[0][0] = 100;
            rows[1] = new int[]{100, 100, 100};
            assertEquals(1, mtxMatrix.getValueAt(0, 0));
            assertEquals(4, mtxMatrix.getValueAt(1, 0));
        }

        @Test
        public void testGetColumns_returnsIndependentArrays() {
            int[][] columns = mtxMatrix.getColumns();

            assertArrayEquals(new int[]{1, 4, 7}, columns[0]);
            assertArrayEquals(new int[]{2, 5, 8}, columns[1]);
            assertArrayEquals(new int[]{3, 6, 9}, columns[2]);

            columns[0][0] = 100;
            columns[1] = new int[]{100, 100, 100};
            assertEquals(1, mtxMatrix.getValueAt(0, 0));
            assertEquals(2, mtxMatrix.getValueAt(0, 1));
        }
    }

    @Nested
    public class AddSubtractTests {
        private static final int[][] OTHER_MATRIX = new int[][]{
                new int[]{9, 8, 7},
                new int[]{6, 5, 4},
                new int[]{3, 2, 1}
        };
        private static final int[][] SUM_MATRIX = new int[][]{
                new int[]{10, 10, 10},
                new int[]{10, 10, 10},
                new int[]{10, 10, 10}
        };
        private static final int[][] DIFFERENCE_MATRIX = new int[][]{
                new int[]{-8, -6, -4},
                new int[]{-2, 0, 2},
                new int[]{4, 6, 8}
        };

        @Test
        public void testAdd() {
            mtxMatrix.add(new MtxMatrix(OTHER_MATRIX));

            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    assertEquals(SUM_MATRIX[r][c], mtxMatrix.getValueAt(r, c));
                }
            }
        }

        @Test
        public void testSubtract() {
            mtxMatrix.subtract(new MtxMatrix(OTHER_MATRIX));

            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    assertEquals(DIFFERENCE_MATRIX[r][c], mtxMatrix.getValueAt(r, c));
                }
            }
        }

        @Test
        public void testAddAndSubtractTogether() {
            MtxMatrix m = new MtxMatrix(OTHER_MATRIX);
            MtxMatrix mPlusSum = MtxMatrix.addTogether(
                    m,
                    new MtxMatrix(SUM_MATRIX)
            );
            MtxMatrix mPlusSumMinusSum = MtxMatrix.subtractSecondFromFirst(
                    mPlusSum,
                    new MtxMatrix(SUM_MATRIX)
            );

            for (int r = 0; r < 3; r++) {
                for (int c = 0; c < 3; c++) {
                    assertEquals(m.getValueAt(r, c), mPlusSumMinusSum.getValueAt(r, c));
                }
            }
        }

        @Test
        public void testAddOrSubtract_differentRowsAndCols() {
            MtxMatrix moreRows = new MtxMatrix(
                    new int[]{1,2,3},
                    new int[]{4,5,6},
                    new int[]{7,8,9},
                    new int[]{10,11,12}
            );
            MtxMatrix moreCols = new MtxMatrix(
                    new int[]{1,2,3,4},
                    new int[]{4,5,6,7},
                    new int[]{7,8,9,10}
            );

            IndexOutOfBoundsException rowTooBig = assertThrows(
                    IndexOutOfBoundsException.class,
                    () -> mtxMatrix.add(moreRows)
            );
            IndexOutOfBoundsException colTooBig = assertThrows(
                    IndexOutOfBoundsException.class,
                    () -> mtxMatrix.subtract(moreCols)
            );

            assertEquals(String.format(MtxMatrix.ERROR_DIFFERING_ROWS, "add"), rowTooBig.getMessage());
            assertEquals(String.format(MtxMatrix.ERROR_DIFFERING_COLS, "subtract"), colTooBig.getMessage());
        }
    }

    @Test
    public void testScale() {
        int scalar = 2;
        MtxMatrix product = new MtxMatrix(
                new int[]{2, 4, 6},
                new int[]{8, 10, 12},
                new int[]{14, 16, 18}
        );

        mtxMatrix.scale(scalar);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                assertEquals(product.getValueAt(r, c), mtxMatrix.getValueAt(r, c));
            }
        }
    }

    @Nested
    public class PowTests {

        @Test
        public void testPow() {
            MtxMatrix m = new MtxMatrix(
                    new int[]{1, 2},
                    new int[]{3, 4}
            );
            MtxMatrix expectedPow0 = new MtxMatrix(
                    new int[]{1, 0},
                    new int[]{0, 1}
            );
            assertEquals(expectedPow0, MtxMatrix.pow(m, 0));
            assertEquals(m, MtxMatrix.pow(m, 1));

            MtxMatrix expectedPow2 = new MtxMatrix(
                    new int[]{7, 10},
                    new int[]{15, 22}
            );
            assertEquals(expectedPow2, MtxMatrix.pow(m, 2));
        }

        @Test
        public void testPow_zeroAndOneInPlace() {
            MtxMatrix m = new MtxMatrix(new int[]{2, 3}, new int[]{4, 5});
            m.pow(1);
            assertEquals(new MtxMatrix(new int[]{2, 3}, new int[]{4, 5}), m);
            m.pow(0);
            assertEquals(new MtxMatrix(new int[]{1, 0}, new int[]{0, 1}), m);

            MtxMatrix empty = new MtxMatrix(0, 0);
            empty.pow(0);
            empty.pow(1);
            assertEquals(new MtxMatrix(0, 0), empty);
        }

        @Test
        public void testPow_oddAndEvenExponents() {
            MtxMatrix m = new MtxMatrix(new int[]{1, 1}, new int[]{1, 0});
            assertEquals(new MtxMatrix(new int[]{3, 2}, new int[]{2, 1}), MtxMatrix.pow(m, 3));
            assertEquals(new MtxMatrix(new int[]{5, 3}, new int[]{3, 2}), MtxMatrix.pow(m, 4));
            m.pow(5);
            assertEquals(new MtxMatrix(new int[]{8, 5}, new int[]{5, 3}), m);
        }

        @Test
        public void testPow_oneReturnsIndependentCopy() {
            MtxMatrix original = new MtxMatrix(new int[]{2, 3}, new int[]{4, 5});
            MtxMatrix result = MtxMatrix.pow(original, 1);
            result.setValueAt(0, 0, 9);
            assertEquals(2, original.getValueAt(0, 0));
        }

        @Test
        public void testPow_negativePower_throwsException() {
            assertThrows(IllegalArgumentException.class, () -> mtxMatrix.pow(-1));
            assertThrows(IllegalArgumentException.class, () -> MtxMatrix.pow(mtxMatrix, -1));
        }

        @Test
        public void testPow_nonSquare_throwsException() {
            MtxMatrix nonSquare = new MtxMatrix(2, 3);
            assertThrows(IllegalArgumentException.class, () -> nonSquare.pow(2));
            assertThrows(IllegalArgumentException.class, () -> MtxMatrix.pow(nonSquare, 2));
        }
    }

    @Nested
    public class EqualsTests {
        private static final MtxMatrix MATRIX_DIFFERING_ROWS = new MtxMatrix(
                new int[]{1,2,3},
                new int[]{4,5,6},
                new int[]{7,8,9},
                new int[]{10,11,12}
        );
        private static final MtxMatrix MATRIX_DIFFERING_COLS = new MtxMatrix(
                new int[]{1,2,3,4},
                new int[]{4,5,6,7},
                new int[]{7,8,9,10}
        );
        private static final MtxMatrix MATRIX_ALMOST_EQ = new MtxMatrix(
                new int[]{1,2,3},
                new int[]{4,5,7},
                new int[]{7,8,9}
        );
        private static final MtxMatrix MATRIX_EQ = new MtxMatrix(
                new int[]{1,2,3},
                new int[]{4,5,6},
                new int[]{7,8,9}
        );

        @Test
        public void testEquals_notAnMtxMatrix() {
            assertFalse(mtxMatrix.equals(null));
            assertFalse(mtxMatrix.equals(new int[3][3]));
        }

        @Test
        public void testEquals_differentRowsAndCols() {
            assertFalse(mtxMatrix.equals(MATRIX_DIFFERING_ROWS));
            assertFalse(mtxMatrix.equals(MATRIX_DIFFERING_COLS));
        }

        @Test
        public void testEquals_notEqual() {
            assertFalse(mtxMatrix.equals(MATRIX_ALMOST_EQ));
        }

        @Test
        public void testEquals_equal() {
            assertTrue(mtxMatrix.equals(MATRIX_EQ));
        }
    }


    @Test
    public void testCopy() {
        MtxMatrix copy = mtxMatrix.copy();
        assertEquals(mtxMatrix, copy);
        copy.setValueAt(0, 0, 99);
        assertFalse(mtxMatrix.equals(copy));

        MtxMatrix m = new MtxMatrix(
                new int[]{1, 2, 3},
                new int[]{4, 5, 6}
        );
        MtxMatrix expected = new MtxMatrix(
                new int[]{1, 2, 3},
                new int[]{4, 5, 6}
        );
        assertEquals(expected, m.copy());
    }

    @Test
    public void testClone() {
        MtxMatrix clone = mtxMatrix.clone();
        assertEquals(mtxMatrix, clone);

        clone.setValueAt(0, 0, 99);
        assertFalse(mtxMatrix.equals(clone));
        assertEquals(1, mtxMatrix.getValueAt(0, 0));
    }

    @Test
    public void testClone_emptyMatrix() {
        MtxMatrix emptyMatrix = new MtxMatrix(0, 0);
        assertEquals(emptyMatrix, emptyMatrix.clone());
    }

    @Test
    public void testClone_cloneNotSupported() {
        MtxMatrix matrix = new MtxMatrix(1, 1) {
            @Override
            MtxMatrix shallowClone() throws CloneNotSupportedException {
                throw new CloneNotSupportedException();
            }
        };

        AssertionError error = assertThrows(AssertionError.class, matrix::clone);
        assertTrue(error.getCause() instanceof CloneNotSupportedException);
    }

    @Test
    public void testTranspose() {
        MtxMatrix m = new MtxMatrix(
                new int[]{1, 2, 3},
                new int[]{4, 5, 6}
        );
        MtxMatrix expectedT = new MtxMatrix(
                new int[]{1, 4},
                new int[]{2, 5},
                new int[]{3, 6}
        );
        assertEquals(expectedT, m.transpose());
        assertEquals(expectedT, MtxMatrix.transpose(m));
    }

    @Test
    public void testTranspose_nonSquare() {
        MtxMatrix m = new MtxMatrix(
                new int[]{1, 2, 3},
                new int[]{4, 5, 6}
        );
        MtxMatrix t = m.transpose();
        assertEquals(1, t.getValueAt(0, 0));
        assertEquals(4, t.getValueAt(0, 1));
        assertEquals(2, t.getValueAt(1, 0));
        assertEquals(5, t.getValueAt(1, 1));
        assertEquals(3, t.getValueAt(2, 0));
        assertEquals(6, t.getValueAt(2, 1));
        assertEquals(t, MtxMatrix.transpose(m));
    }

    @Nested
    public class RotateTests {

        @Test
        public void testRotate() {
            MtxMatrix m = new MtxMatrix(
                    new int[]{1, 2},
                    new int[]{3, 4}
            );
            MtxMatrix expected90 = new MtxMatrix(
                    new int[]{3, 1},
                    new int[]{4, 2}
            );
            assertEquals(expected90, m.rotate(true));
            assertEquals(expected90, m.rotate(false).rotate(false).rotate(false));

            MtxMatrix expectedCCW = new MtxMatrix(
                    new int[]{2, 4},
                    new int[]{1, 3}
            );
            assertEquals(expectedCCW, m.rotate(false));
            assertEquals(expectedCCW, m.rotate(true).rotate(true).rotate(true));

            assertEquals(MtxMatrix.ERROR_NOT_SQUARE, assertThrows(
                    IllegalArgumentException.class,
                    () -> new MtxMatrix(new int[]{2, 4}).rotate(true)
            ).getMessage());
        }

        @Test
        public void testRotateClockwise_returnsIndependentCopy() {
            MtxMatrix rotated = mtxMatrix.rotateClockwise();

            assertEquals(new MtxMatrix(
                    new int[]{7, 4, 1},
                    new int[]{8, 5, 2},
                    new int[]{9, 6, 3}
            ), rotated);
            assertEquals(new MtxMatrix(
                    new int[]{1, 2, 3},
                    new int[]{4, 5, 6},
                    new int[]{7, 8, 9}
            ), mtxMatrix);

            rotated.setValueAt(0, 0, 100);
            assertEquals(7, mtxMatrix.getValueAt(2, 0));
            mtxMatrix.setValueAt(0, 0, 200);
            assertEquals(1, rotated.getValueAt(0, 2));
        }

        @Test
        public void testRotateClockwise_nonSquare() {
            assertEquals(MtxMatrix.ERROR_NOT_SQUARE, assertThrows(
                    IllegalArgumentException.class,
                    () -> new MtxMatrix(new int[]{2, 4}).rotateClockwise()
            ).getMessage());
        }

        @Test
        public void testRotateClockwise_times() {
            MtxMatrix once = new MtxMatrix(
                    new int[]{7, 4, 1},
                    new int[]{8, 5, 2},
                    new int[]{9, 6, 3}
            );
            MtxMatrix twice = new MtxMatrix(
                    new int[]{9, 8, 7},
                    new int[]{6, 5, 4},
                    new int[]{3, 2, 1}
            );
            MtxMatrix threeTimes = new MtxMatrix(
                    new int[]{3, 6, 9},
                    new int[]{2, 5, 8},
                    new int[]{1, 4, 7}
            );

            assertEquals(mtxMatrix, mtxMatrix.rotateClockwise(0));
            assertEquals(once, mtxMatrix.rotateClockwise(1));
            assertEquals(twice, mtxMatrix.rotateClockwise(2));
            assertEquals(threeTimes, mtxMatrix.rotateClockwise(3));
            assertEquals(mtxMatrix, mtxMatrix.rotateClockwise(4));
            assertEquals(once, mtxMatrix.rotateClockwise(5));
            assertEquals(threeTimes, mtxMatrix.rotateClockwise(Integer.MAX_VALUE));
            assertEquals(new MtxMatrix(
                    new int[]{1, 2, 3},
                    new int[]{4, 5, 6},
                    new int[]{7, 8, 9}
            ), mtxMatrix);
        }

        @Test
        public void testRotateClockwise_zeroTurns_returnsIndependentCopy() {
            MtxMatrix rotated = mtxMatrix.rotateClockwise(0);
            rotated.setValueAt(0, 0, 100);
            assertEquals(1, mtxMatrix.getValueAt(0, 0));
            mtxMatrix.setValueAt(1, 1, 200);
            assertEquals(5, rotated.getValueAt(1, 1));
        }

        @Test
        public void testRotateClockwise_negativeTimes() {
            assertThrows(IllegalArgumentException.class, () -> mtxMatrix.rotateClockwise(-1));
        }

        @Test
        public void testRotateClockwise_times_nonSquare() {
            assertEquals(MtxMatrix.ERROR_NOT_SQUARE, assertThrows(
                    IllegalArgumentException.class,
                    () -> new MtxMatrix(new int[]{2, 4}).rotateClockwise(0)
            ).getMessage());
        }

        @Test
        public void testRotateCounterclockwise_returnsIndependentCopy() {
            MtxMatrix rotated = mtxMatrix.rotateCounterclockwise();

            assertEquals(new MtxMatrix(
                    new int[]{3, 6, 9},
                    new int[]{2, 5, 8},
                    new int[]{1, 4, 7}
            ), rotated);
            assertEquals(mtxMatrix.rotateCounterclockwise(1), rotated);
            rotated.setValueAt(0, 0, 100);
            assertEquals(3, mtxMatrix.getValueAt(0, 2));
            mtxMatrix.setValueAt(0, 0, 200);
            assertEquals(1, rotated.getValueAt(2, 0));
        }

        @Test
        public void testRotateCounterclockwise_times() {
            MtxMatrix once = new MtxMatrix(
                    new int[]{3, 6, 9},
                    new int[]{2, 5, 8},
                    new int[]{1, 4, 7}
            );
            MtxMatrix twice = new MtxMatrix(
                    new int[]{9, 8, 7},
                    new int[]{6, 5, 4},
                    new int[]{3, 2, 1}
            );
            MtxMatrix threeTimes = new MtxMatrix(
                    new int[]{7, 4, 1},
                    new int[]{8, 5, 2},
                    new int[]{9, 6, 3}
            );

            assertEquals(mtxMatrix, mtxMatrix.rotateCounterclockwise(0));
            assertEquals(once, mtxMatrix.rotateCounterclockwise(1));
            assertEquals(twice, mtxMatrix.rotateCounterclockwise(2));
            assertEquals(threeTimes, mtxMatrix.rotateCounterclockwise(3));
            assertEquals(mtxMatrix, mtxMatrix.rotateCounterclockwise(4));
            assertEquals(once, mtxMatrix.rotateCounterclockwise(5));
            assertEquals(threeTimes, mtxMatrix.rotateCounterclockwise(Integer.MAX_VALUE));
            assertEquals(new MtxMatrix(
                    new int[]{1, 2, 3},
                    new int[]{4, 5, 6},
                    new int[]{7, 8, 9}
            ), mtxMatrix);
        }

        @Test
        public void testRotateCounterclockwise_zeroTurns_returnsIndependentCopy() {
            MtxMatrix rotated = mtxMatrix.rotateCounterclockwise(0);
            rotated.setValueAt(0, 0, 100);
            assertEquals(1, mtxMatrix.getValueAt(0, 0));
            mtxMatrix.setValueAt(1, 1, 200);
            assertEquals(5, rotated.getValueAt(1, 1));
        }

        @Test
        public void testRotateCounterclockwise_negativeTimes() {
            assertThrows(IllegalArgumentException.class, () -> mtxMatrix.rotateCounterclockwise(-1));
        }

        @Test
        public void testRotateCounterclockwise_nonSquare() {
            MtxMatrix matrix = new MtxMatrix(new int[]{2, 4});
            assertEquals(MtxMatrix.ERROR_NOT_SQUARE, assertThrows(
                    IllegalArgumentException.class, matrix::rotateCounterclockwise
            ).getMessage());
            assertEquals(MtxMatrix.ERROR_NOT_SQUARE, assertThrows(
                    IllegalArgumentException.class, () -> matrix.rotateCounterclockwise(0)
            ).getMessage());
        }

        @Test
        public void testRotate180_returnsIndependentCopy() {
            MtxMatrix rotated = mtxMatrix.rotate180();

            assertEquals(new MtxMatrix(
                    new int[]{9, 8, 7},
                    new int[]{6, 5, 4},
                    new int[]{3, 2, 1}
            ), rotated);
            assertEquals(new MtxMatrix(
                    new int[]{1, 2, 3},
                    new int[]{4, 5, 6},
                    new int[]{7, 8, 9}
            ), mtxMatrix);
            rotated.setValueAt(0, 0, 100);
            assertEquals(9, mtxMatrix.getValueAt(2, 2));
            mtxMatrix.setValueAt(0, 0, 200);
            assertEquals(1, rotated.getValueAt(2, 2));
        }

        @Test
        public void testRotate180_nonSquare() {
            assertEquals(MtxMatrix.ERROR_NOT_SQUARE, assertThrows(
                    IllegalArgumentException.class,
                    () -> new MtxMatrix(new int[]{2, 4}).rotate180()
            ).getMessage());
        }
    }

    @Test
    public void testSubmatrix_returnsIndependentCopy() {
        MtxMatrix slice = mtxMatrix.submatrix(0, 1, 2, 3);

        assertEquals(new MtxMatrix(
                new int[]{2, 3},
                new int[]{5, 6}
        ), slice);
        slice.setValueAt(0, 0, 100);
        assertEquals(2, mtxMatrix.getValueAt(0, 1));
        mtxMatrix.setValueAt(1, 2, 200);
        assertEquals(6, slice.getValueAt(1, 1));
    }

    @Test
    public void testSubmatrix_emptyRanges() {
        MtxMatrix noRows = mtxMatrix.submatrix(3, 1, 3, 3);
        assertEquals(0, noRows.getRows().length);
        assertEquals(2, noRows.getColumns().length);

        MtxMatrix noColumns = mtxMatrix.submatrix(1, 2, 3, 2);
        assertEquals(2, noColumns.getRows().length);
        assertEquals(0, noColumns.getColumns().length);
    }

    @Test
    public void testSubmatrix_invalidRanges() {
        assertThrows(IndexOutOfBoundsException.class, () -> mtxMatrix.submatrix(-1, 0, 1, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> mtxMatrix.submatrix(0, -1, 1, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> mtxMatrix.submatrix(0, 0, 4, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> mtxMatrix.submatrix(0, 0, 1, 4));
        assertThrows(IndexOutOfBoundsException.class, () -> mtxMatrix.submatrix(2, 0, 1, 1));
        assertThrows(IndexOutOfBoundsException.class, () -> mtxMatrix.submatrix(0, 2, 1, 1));
    }

    @Test
    public void testSubmatrix_columnEndAtAndBeyondBoundary() {
        MtxMatrix rectangular = new MtxMatrix(
                new int[]{1, 2, 3},
                new int[]{4, 5, 6}
        );

        assertEquals(new MtxMatrix(
                new int[]{3},
                new int[]{6}
        ), rectangular.submatrix(0, 2, 2, 3));
        assertThrows(IndexOutOfBoundsException.class, () -> rectangular.submatrix(0, 2, 2, 4));
    }

    @Test
    public void testHadamardProduct() {
        MtxMatrix first = new MtxMatrix(
                new int[]{1, 2, 3},
                new int[]{4, 5, 6}
        );
        MtxMatrix second = new MtxMatrix(
                new int[]{7, 8, 9},
                new int[]{10, 11, 12}
        );

        MtxMatrix product = first.hadamardProduct(second);

        assertEquals(new MtxMatrix(
                new int[]{7, 16, 27},
                new int[]{40, 55, 72}
        ), product);
        assertEquals(1, first.getValueAt(0, 0));
        assertEquals(7, second.getValueAt(0, 0));
    }

    @Test
    public void testHadamardProduct_differingDimensions() {
        IndexOutOfBoundsException exception = assertThrows(
                IndexOutOfBoundsException.class,
                () -> new MtxMatrix(2, 3).hadamardProduct(new MtxMatrix(3, 2))
        );
        assertEquals(String.format(MtxMatrix.ERROR_DIFFERING_ROWS, "multiply"), exception.getMessage());

        IndexOutOfBoundsException columnException = assertThrows(
                IndexOutOfBoundsException.class,
                () -> new MtxMatrix(2, 3).hadamardProduct(new MtxMatrix(2, 2))
        );
        assertEquals(String.format(MtxMatrix.ERROR_DIFFERING_COLS, "multiply"), columnException.getMessage());
    }

    @Nested
    public class MapTests {

        @Test
        public void testMap_returnsTransformedCopy() {
            MtxMatrix mapped = mtxMatrix.map(value -> value * 2);

            assertEquals(new MtxMatrix(
                    new int[]{2, 4, 6},
                    new int[]{8, 10, 12},
                    new int[]{14, 16, 18}
            ), mapped);
            assertEquals(1, mtxMatrix.getValueAt(0, 0));
        }

        @Test
        public void testMap_nullOperator() {
            NullPointerException exception = assertThrows(NullPointerException.class, () -> mtxMatrix.map(null));
            assertEquals("operator", exception.getMessage());
            assertThrows(NullPointerException.class, () -> new MtxMatrix(0, 0).map(null));
        }
    }

    @Nested
    public class DotProductTests {
        @Test
        public void testDotProduct() {
            MtxMatrix m1 = new MtxMatrix(
                    new int[]{1,2,3},
                    new int[]{4,5,6}
            );
            MtxMatrix m2 = new MtxMatrix(
                    new int[]{7,8},
                    new int[]{9,10},
                    new int[]{11,12}
            );

            MtxMatrix expectedProduct = new MtxMatrix(
                    new int[]{58,64},
                    new int[]{139,154}
            );
            MtxMatrix realProduct = MtxMatrix.dotProduct(m1, m2);

            assertEquals(expectedProduct, realProduct);
        }

        @Test
        public void testDotProduct_differingRowsAndColumns() {
            IllegalArgumentException iae = assertThrows(IllegalArgumentException.class, () -> MtxMatrix.dotProduct(
                    new MtxMatrix(2, 4),
                    new MtxMatrix(3, 3)
            ));
            assertEquals(String.format(MtxMatrix.ERROR_DIFFERING_ROWS_COLS, 4, 3), iae.getMessage());
        }

        @Test
        public void testDotProduct_emptyDimensions() {
            assertEquals(new MtxMatrix(2, 3), MtxMatrix.dotProduct(new MtxMatrix(2, 0), new MtxMatrix(0, 3)));
            assertEquals(new MtxMatrix(0, 4), MtxMatrix.dotProduct(new MtxMatrix(0, 2), new MtxMatrix(2, 4)));
            assertEquals(new MtxMatrix(2, 0), MtxMatrix.dotProduct(new MtxMatrix(2, 3), new MtxMatrix(3, 0)));
        }

        @Test
        public void testDotProduct_negativeValuesAndOverflow() {
            MtxMatrix left = new MtxMatrix(new int[]{Integer.MAX_VALUE, -2});
            MtxMatrix right = new MtxMatrix(new int[]{2, 1}, new int[]{3, -4});

            assertEquals(new MtxMatrix(new int[]{-8, Integer.MIN_VALUE + 7}), MtxMatrix.dotProduct(left, right));
            assertEquals(new MtxMatrix(new int[]{Integer.MAX_VALUE, -2}), left);
            assertEquals(new MtxMatrix(new int[]{2, 1}, new int[]{3, -4}), right);
        }
    }

    @Test
    public void testGetIdentityMatrix() {
        MtxMatrix i1 = new MtxMatrix(
                new int[]{1}
        );
        MtxMatrix i2 = new MtxMatrix(
                new int[]{1,0},
                new int[]{0,1}
        );
        MtxMatrix i3 = new MtxMatrix(
                new int[]{1,0,0},
                new int[]{0,1,0},
                new int[]{0,0,1}
        );
        MtxMatrix i4 = new MtxMatrix(
                new int[]{1,0,0,0},
                new int[]{0,1,0,0},
                new int[]{0,0,1,0},
                new int[]{0,0,0,1}
        );

        // test new results
        assertEquals(i1, MtxMatrix.getIdentityMatrix(1));
        assertEquals(i2, MtxMatrix.getIdentityMatrix(2));
        assertEquals(i3, MtxMatrix.getIdentityMatrix(3));
        assertEquals(i4, MtxMatrix.getIdentityMatrix(4));

        // test cached results
        assertEquals(i1, MtxMatrix.getIdentityMatrix(1));
        assertEquals(i2, MtxMatrix.getIdentityMatrix(2));
        assertEquals(i3, MtxMatrix.getIdentityMatrix(3));
        assertEquals(i4, MtxMatrix.getIdentityMatrix(4));
    }

    @Test
    public void testIsSquare_true() {
        assertTrue(mtxMatrix.isSquare());
        assertTrue(new MtxMatrix(2, 2).isSquare());
    }

    @Test
    public void testIsSquare_false() {
        assertFalse(new MtxMatrix(2, 3).isSquare());
    }

    @Test
    public void testIsSymmetric() {
        MtxMatrix sym = new MtxMatrix(
                new int[]{1, 2, 3},
                new int[]{2, 5, 6},
                new int[]{3, 6, 9}
        );
        assertTrue(sym.isSymmetric());
        assertFalse(mtxMatrix.isSymmetric());
    }

    @Test
    public void testIsSymmetric_notSquare() {
        MtxMatrix nonSym = new MtxMatrix(
                new int[]{1, 2, 3}
        );
        assertFalse(nonSym.isSymmetric());
    }

    @Test
    public void testIsHankel_rectangular() {
        assertTrue(new MtxMatrix(
                new int[]{1, 2, 3, 4},
                new int[]{2, 3, 4, 5},
                new int[]{3, 4, 5, 6}
        ).isHankel());
        assertTrue(new MtxMatrix(
                new int[]{1, 2},
                new int[]{2, 3},
                new int[]{3, 4},
                new int[]{4, 5}
        ).isHankel());
        assertFalse(new MtxMatrix(
                new int[]{1, 2, 3},
                new int[]{2, 3, 4},
                new int[]{3, 9, 5}
        ).isHankel());
    }

    @Test
    public void testIsHankel_singleDimensionAndEmpty() {
        assertTrue(new MtxMatrix(new int[]{1, 2, 3}).isHankel());
        assertTrue(new MtxMatrix(new int[]{1}, new int[]{2}, new int[]{3}).isHankel());
        assertFalse(new MtxMatrix(0, 0).isHankel());
        assertFalse(new MtxMatrix(0, 3).isHankel());
        assertFalse(new MtxMatrix(3, 0).isHankel());
    }

    @Test
    public void testIsToeplitz_rectangular() {
        assertTrue(new MtxMatrix(
                new int[]{1, 2, 3, 4},
                new int[]{5, 1, 2, 3},
                new int[]{6, 5, 1, 2}
        ).isToeplitz());
        assertTrue(new MtxMatrix(
                new int[]{1, 2},
                new int[]{3, 1},
                new int[]{4, 3},
                new int[]{5, 4}
        ).isToeplitz());
        assertFalse(new MtxMatrix(
                new int[]{1, 2, 3},
                new int[]{4, 1, 2},
                new int[]{5, 4, 9}
        ).isToeplitz());
    }

    @Test
    public void testIsToeplitz_singleDimensionAndEmpty() {
        assertTrue(new MtxMatrix(new int[]{1, 2, 3}).isToeplitz());
        assertTrue(new MtxMatrix(new int[]{1}, new int[]{2}, new int[]{3}).isToeplitz());
        assertFalse(new MtxMatrix(0, 0).isToeplitz());
        assertFalse(new MtxMatrix(0, 3).isToeplitz());
        assertFalse(new MtxMatrix(3, 0).isToeplitz());
    }

    @Test
    public void testIsCentrosymmetric() {
        assertTrue(new MtxMatrix(
                new int[]{1, 2, 3},
                new int[]{4, 5, 4},
                new int[]{3, 2, 1}
        ).isCentrosymmetric());
        assertTrue(new MtxMatrix(
                new int[]{1, 2},
                new int[]{2, 1}
        ).isCentrosymmetric());
        assertFalse(new MtxMatrix(
                new int[]{1, 2, 3},
                new int[]{4, 5, 6},
                new int[]{3, 2, 1}
        ).isCentrosymmetric());
        assertFalse(mtxMatrix.isCentrosymmetric());
    }

    @Test
    public void testIsCentrosymmetric_dimensions() {
        assertTrue(new MtxMatrix(new int[]{7}).isCentrosymmetric());
        assertFalse(new MtxMatrix(0, 0).isCentrosymmetric());
        assertFalse(new MtxMatrix(2, 3).isCentrosymmetric());
    }

    @Test
    public void testIsPersymmetric() {
        assertTrue(new MtxMatrix(
                new int[]{1, 2, 3},
                new int[]{4, 5, 2},
                new int[]{6, 4, 1}
        ).isPersymmetric());
        assertTrue(new MtxMatrix(
                new int[]{1, 2},
                new int[]{3, 1}
        ).isPersymmetric());
        assertFalse(new MtxMatrix(
                new int[]{1, 2, 3},
                new int[]{4, 5, 2},
                new int[]{6, 9, 1}
        ).isPersymmetric());
    }

    @Test
    public void testIsPersymmetric_dimensions() {
        assertTrue(new MtxMatrix(new int[]{7}).isPersymmetric());
        assertFalse(new MtxMatrix(0, 0).isPersymmetric());
        assertFalse(new MtxMatrix(2, 3).isPersymmetric());
    }

    @Test
    public void testIsIdentity() {
        MtxMatrix id = MtxMatrix.getIdentityMatrix(3);
        assertTrue(id.isIdentity());
        assertFalse(mtxMatrix.isIdentity());
        assertFalse(new MtxMatrix(0, 0).isIdentity());
        assertFalse(new MtxMatrix(0, 1).isIdentity());
    }

    @Test
    public void testIsZero() {
        MtxMatrix zero = new MtxMatrix(3, 3);
        assertTrue(zero.isZero());
        assertFalse(mtxMatrix.isZero());
    }

    @Test
    public void testIsDiagonal() {
        MtxMatrix diag = new MtxMatrix(
                new int[]{1, 0, 0},
                new int[]{0, 5, 0},
                new int[]{0, 0, 9}
        );
        assertTrue(diag.isDiagonal());
        assertFalse(mtxMatrix.isDiagonal());
        assertFalse(new MtxMatrix(0, 0).isDiagonal());
        assertFalse(new MtxMatrix(0, 1).isDiagonal());
    }

    @Test
    public void testIsIdempotent() {
        assertTrue(new MtxMatrix(3, 3).isIdempotent());
        assertTrue(new MtxMatrix(
                new int[]{1, 2},
                new int[]{0, 0}
        ).isIdempotent());
        assertTrue(MtxMatrix.getIdentityMatrix(3).isIdempotent());
        assertFalse(new MtxMatrix(
                new int[]{2, 0},
                new int[]{0, 1}
        ).isIdempotent());
    }

    @Test
    public void testIsIdempotent_dimensionsAndOverflow() {
        assertTrue(new MtxMatrix(new int[]{1}).isIdempotent());
        assertFalse(new MtxMatrix(0, 0).isIdempotent());
        assertFalse(new MtxMatrix(2, 3).isIdempotent());
        assertFalse(new MtxMatrix(
                new int[]{1, 65536},
                new int[]{65536, 0}
        ).isIdempotent());
    }

    @Test
    public void testIsNilpotent() {
        assertTrue(new MtxMatrix(3, 3).isNilpotent());
        assertTrue(new MtxMatrix(
                new int[]{0, 1, 0},
                new int[]{0, 0, 1},
                new int[]{0, 0, 0}
        ).isNilpotent());
        assertTrue(new MtxMatrix(
                new int[]{65536, 65536},
                new int[]{-65536, -65536}
        ).isNilpotent());
        assertFalse(new MtxMatrix(
                new int[]{65536, 0},
                new int[]{0, 0}
        ).isNilpotent());
        assertFalse(MtxMatrix.getIdentityMatrix(3).isNilpotent());
    }

    @Test
    public void testIsNilpotent_dimensions() {
        assertTrue(new MtxMatrix(new int[]{0}).isNilpotent());
        assertFalse(new MtxMatrix(new int[]{1}).isNilpotent());
        assertFalse(new MtxMatrix(0, 0).isNilpotent());
        assertFalse(new MtxMatrix(2, 3).isNilpotent());
    }

    @Test
    public void testIsInvertible() {
        MtxMatrix invertible = new MtxMatrix(
                new int[]{1, 2},
                new int[]{3, 5}
        );
        MtxMatrix singular = new MtxMatrix(
                new int[]{1, 2},
                new int[]{2, 4}
        );

        assertTrue(invertible.isInvertible());
        assertFalse(singular.isInvertible());
        assertFalse(new MtxMatrix(2, 3).isInvertible());
        assertTrue(new MtxMatrix(0, 0).isInvertible());
    }

    @Test
    public void testIsUpperTriangular() {
        MtxMatrix upperTriangular = new MtxMatrix(
                new int[]{1, 2, 3},
                new int[]{0, 5, 6},
                new int[]{0, 0, 9}
        );
        assertTrue(upperTriangular.isUpperTriangular());
        assertFalse(mtxMatrix.isUpperTriangular());
        assertFalse(new MtxMatrix(0, 0).isUpperTriangular());
        assertFalse(new MtxMatrix(2, 3).isUpperTriangular());
    }

    @Test
    public void testIsLowerTriangular() {
        MtxMatrix lowerTriangular = new MtxMatrix(
                new int[]{1, 0, 0},
                new int[]{2, 5, 0},
                new int[]{3, 6, 9}
        );
        assertTrue(lowerTriangular.isLowerTriangular());
        assertFalse(mtxMatrix.isLowerTriangular());
        assertFalse(new MtxMatrix(0, 0).isLowerTriangular());
        assertFalse(new MtxMatrix(2, 3).isLowerTriangular());
    }

    @Test
    public void testTrace() {
        assertEquals(15, mtxMatrix.trace());
        assertEquals(15, MtxMatrix.trace(mtxMatrix));
        assertEquals(5, new MtxMatrix(
                new int[]{5, 2},
                new int[]{3, 0}
        ).trace());
    }

    @Test
    public void testTrace_nonSquare() {
        MtxMatrix nonSquare = new MtxMatrix(2, 3);
        IllegalArgumentException iae = assertThrows(IllegalArgumentException.class, nonSquare::trace);
        assertEquals(MtxMatrix.ERROR_NOT_SQUARE, iae.getMessage());

        IllegalArgumentException iaeStatic = assertThrows(IllegalArgumentException.class, () -> MtxMatrix.trace(nonSquare));
        assertEquals(MtxMatrix.ERROR_NOT_SQUARE, iaeStatic.getMessage());
    }

    @Test
    public void testMinor() {
        MtxMatrix matrix = new MtxMatrix(3, 3);
        int[][] values = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                matrix.setValueAt(r, c, values[r][c]);
            }
        }
        MtxMatrix result = matrix.minor(1, 1);

        assertEquals(1, result.getValueAt(0, 0));
        assertEquals(3, result.getValueAt(0, 1));
        assertEquals(7, result.getValueAt(1, 0));
        assertEquals(9, result.getValueAt(1, 1));
    }

    @Nested
    public class DeterminantTests {

        @Test
        public void testDeterminant() {
            assertEquals(1, new MtxMatrix().determinant());
            assertEquals(1, new MtxMatrix(new int[]{1}).determinant());
            assertEquals(-2, new MtxMatrix(
                    new int[]{1, 2},
                    new int[]{3, 4}
            ).determinant());
            assertEquals(-306, new MtxMatrix(
                    new int[]{6, 1, 1},
                    new int[]{4, -2, 5},
                    new int[]{2, 8, 7}
            ).determinant());
            assertEquals(-306, MtxMatrix.determinant(new MtxMatrix(
                    new int[]{6, 1, 1},
                    new int[]{4, -2, 5},
                    new int[]{2, 8, 7}
            )));
        }

        @Test
        public void testDeterminant_nonSquare() {
            MtxMatrix nonSquare = new MtxMatrix(2, 3);
            IllegalArgumentException iae = assertThrows(IllegalArgumentException.class, nonSquare::determinant);
            assertEquals(MtxMatrix.ERROR_NOT_SQUARE, iae.getMessage());

            IllegalArgumentException iaeStatic = assertThrows(IllegalArgumentException.class, () -> MtxMatrix.determinant(nonSquare));
            assertEquals(MtxMatrix.ERROR_NOT_SQUARE, iaeStatic.getMessage());
        }

        @Test
        public void testDeterminant_pivotSwapsAndSingularMatrices() {
            MtxMatrix firstPivot = new MtxMatrix(
                    new int[]{0, 1, 0},
                    new int[]{1, 0, 0},
                    new int[]{0, 0, 2}
            );
            assertEquals(-2, firstPivot.determinant());
            assertEquals(new MtxMatrix(
                    new int[]{0, 1, 0},
                    new int[]{1, 0, 0},
                    new int[]{0, 0, 2}
            ), firstPivot);
            assertEquals(-1, new MtxMatrix(
                    new int[]{1, 1, 0},
                    new int[]{1, 1, 1},
                    new int[]{0, 1, 1}
            ).determinant());
            assertEquals(-1, new MtxMatrix(
                    new int[]{0, 1, 0, 0},
                    new int[]{0, 0, 1, 0},
                    new int[]{0, 0, 0, 1},
                    new int[]{1, 0, 0, 0}
            ).determinant());
            assertEquals(0, new MtxMatrix(
                    new int[]{1, 2, 3},
                    new int[]{2, 4, 6},
                    new int[]{3, 6, 9}
            ).determinant());
        }

        @Test
        public void testDeterminant_largeIntermediateValues() {
            assertEquals(1, new MtxMatrix(
                    new int[]{50000, 50001, 0},
                    new int[]{49999, 50000, 0},
                    new int[]{0, 0, 1}
            ).determinant());
            assertEquals(0, new MtxMatrix(
                    new int[]{65536, 0, 0},
                    new int[]{0, 65536, 0},
                    new int[]{0, 0, 1}
            ).determinant());
        }
    }

}
