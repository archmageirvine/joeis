package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;
import junit.framework.TestCase;

/**
 * Tests the fixed-row-sum matrix count against explicit small matrix counts.
 * @author Gregory Morse
 */
public class SymmetricSquareMatrixMarginTest extends TestCase {

  private long explicit(final int[] remaining, final int row, final int column) {
    if (row == remaining.length) {
      return 1;
    }
    if (column == remaining.length) {
      return remaining[row] == 0 ? explicit(remaining, row + 1, row + 1) : 0;
    }
    long count = 0;
    final int top = Math.min(remaining[row], remaining[column]);
    for (int root = 0; root * root <= top; ++root) {
      final int square = root * root;
      remaining[row] -= square;
      if (column != row) {
        remaining[column] -= square;
      }
      count += explicit(remaining, row, column + 1);
      if (column != row) {
        remaining[column] += square;
      }
      remaining[row] += square;
    }
    return count;
  }

  public void testExplicitSmallMatrices() {
    for (int margin = 0; margin <= 8; ++margin) {
      final Sequence seq = new SymmetricSquareMatrixMarginSequence(0, margin, Symmetry.MAIN_DIAGONAL);
      for (int side = 0; side <= 4; ++side) {
        final int[] remaining = new int[side];
        Arrays.fill(remaining, margin);
        assertEquals(Z.valueOf(explicit(remaining, 0, 0)), seq.next());
      }
    }
  }

  public void testWideResidualKey() {
    final Sequence seq = new SymmetricSquareMatrixMarginSequence(0, 1, Symmetry.MAIN_DIAGONAL);
    Z previous = seq.next();
    Z current = seq.next();
    assertEquals(Z.ONE, previous);
    assertEquals(Z.ONE, current);
    for (int n = 2; n <= 16; ++n) {
      final Z expected = current.add(previous.multiply(n - 1));
      assertEquals(expected, seq.next());
      previous = current;
      current = expected;
    }
  }

  public void testMainDiagonal() {
    final Sequence seq = new SymmetricSquareMatrixMarginSequence(0, 4, Symmetry.MAIN_DIAGONAL);
    for (final long expected : new long[] {1, 1, 2, 4, 11}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }

  public void testBothDiagonals() {
    final Sequence seq = new SymmetricSquareMatrixMarginSequence(0, 5, Symmetry.BOTH_DIAGONALS);
    for (final long expected : new long[] {1, 0, 2, 0, 22}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }

  public void testQuarterTurn() {
    final Sequence seq = new SymmetricSquareMatrixMarginSequence(0, 4, Symmetry.QUARTER_TURN);
    for (final long expected : new long[] {1, 1, 0, 0, 3}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }

  public void testZeroMargin() {
    final Sequence seq = new SymmetricSquareMatrixMarginSequence(0, 0, Symmetry.BOTH_DIAGONALS);
    for (int n = 0; n <= 6; ++n) {
      assertEquals(Z.ONE, seq.next());
    }
  }
}
