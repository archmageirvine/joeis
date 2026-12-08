package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.BinaryTripleGridSequence.Layout;
import junit.framework.TestCase;

/**
 * Tests the binary-grid transfer against explicitly enumerated small boards.
 * @author Gregory Morse
 */
public class BinaryTripleGridTest extends TestCase {

  public void testSquare() {
    final Sequence seq = new BinaryTripleGridSequence(1, Layout.SQUARE, 1 << 1, 1 << 3);
    for (final long expected : new long[] {2, 16, 230, 6752}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }

  public void testAsymmetricAntidiagonal() {
    final Sequence seq = new BinaryTripleGridSequence(1, Layout.ANTIDIAGONAL, 1, 1 << 5);
    for (final long expected : new long[] {2, 4, 4, 7, 16, 7, 13, 49, 49, 12}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }

  public void testInactiveColumnFactor() {
    assertEquals(Z.TEN, new BinaryTripleGridSequence(10, Layout.ANTIDIAGONAL, 1, 1 | (1 << 4)).next());
  }

  public void testFreeBoundaryPair() {
    assertEquals(Z.valueOf(36), new BinaryTripleGridSequence(3, Layout.SQUARE, 3, 192).next());
    assertEquals(Z.valueOf(108), new BinaryTripleGridSequence(3, Layout.SQUARE, 12, 48).next());
    assertEquals(Z.valueOf(90), new BinaryTripleGridSequence(3, Layout.SQUARE, 3, 48).next());
  }

  public void testParityComponents() {
    assertEquals(Z.valueOf(16), new BinaryTripleGridSequence(4, Layout.SQUARE, 5, 160).next());
  }

  public void testExceptionalLines() {
    assertEquals(Z.valueOf(92), new BinaryTripleGridSequence(3, Layout.SQUARE, 18, 72).next());
    assertEquals(Z.valueOf(78), new BinaryTripleGridSequence(3, Layout.SQUARE, 18, 192).next());
    assertEquals(Z.valueOf(102), new BinaryTripleGridSequence(3, Layout.SQUARE, 18, 48).next());
  }

  public void testMonotoneHeight() {
    int expected = 0;
    for (int mask = 0; mask < 1 << 9; ++mask) {
      boolean legal = true;
      for (int k = 0; k < 3; ++k) {
        final int horizontal = (mask >>> (3 * k) & 1) << 2 | (mask >>> (3 * k + 1) & 1) << 1 | (mask >>> (3 * k + 2) & 1);
        final int vertical = (mask >>> k & 1) << 2 | (mask >>> (k + 3) & 1) << 1 | (mask >>> (k + 6) & 1);
        legal &= horizontal != 1 && horizontal != 5 && vertical != 2 && vertical != 5;
      }
      if (legal) {
        ++expected;
      }
    }
    assertEquals(Z.valueOf(expected), new BinaryTripleGridSequence(3, Layout.SQUARE, 34, 36).next());
  }

  private static void checkSquare(final int h, final int v) {
    int expected = 0;
    for (int mask = 0; mask < 1 << 16; ++mask) {
      boolean legal = true;
      for (int r = 0; r < 4; ++r) {
        for (int c = 0; c < 2; ++c) {
          final int p = r * 4 + c;
          final int q = c * 4 + r;
          final int horizontal = (mask >>> p & 1) << 2 | (mask >>> (p + 1) & 1) << 1 | (mask >>> (p + 2) & 1);
          final int vertical = (mask >>> q & 1) << 2 | (mask >>> (q + 4) & 1) << 1 | (mask >>> (q + 8) & 1);
          legal &= (h & 1 << horizontal) == 0 && (v & 1 << vertical) == 0;
        }
      }
      if (legal) {
        ++expected;
      }
    }
    assertEquals(Z.valueOf(expected), new BinaryTripleGridSequence(4, Layout.SQUARE, h, v).next());
  }

  public void testAlternationProfiles() {
    checkSquare(66, 129);
    checkSquare(66, 66);
    checkSquare(24, 5);
    checkSquare(40, 24);
  }

  public void testSparseColumns() {
    checkSquare(3, 40);
    checkSquare(3, 96);
    checkSquare(96, 3);
    checkSquare(192, 20);
    checkSquare(5, 40);
  }

  public void testPackedCarries() {
    final Sequence seq = new BinaryTripleGridSequence(8, Layout.SQUARE, 0, 0);
    assertEquals(Z.ONE.shiftLeft(64), seq.next());
    assertEquals(Z.ONE.shiftLeft(81), seq.next());
  }

  public void testAsymmetricTransferCosts() {
    checkSquare(1, 2);
    checkSquare(2, 1);
    checkSquare(9, 6);
    checkSquare(6, 9);
    checkSquare(18, 36);
  }
}
