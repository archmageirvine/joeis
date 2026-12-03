package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;
import junit.framework.TestCase;

/**
 * Tests the fixed-row-sum matrix count against explicit small matrix counts.
 * @author Gregory Morse
 */
public class SymmetricSquareMatrixMarginTest extends TestCase {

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
