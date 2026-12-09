package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the weighted row-profile reduction against the unreduced transfer.
 * @author Gregory Morse
 */
public class MonotoneSquareSumArrayTest extends TestCase {

  public void testProfileReduction() {
    for (int q = 2; q <= 3; ++q) {
      final MonotoneSquareSumArray fast = new MonotoneSquareSumArray(1, 3, 3, q);
      final MonotoneThreeByThreeScoreArray ordinary = new MonotoneThreeByThreeScoreArray(1, 3, 3, q, false, 17);
      for (int n = 3; n <= 6; ++n) {
        for (int k = 3; k <= (q == 2 ? 5 : 4); ++k) {
          assertEquals(ordinary.matrixElement(n, k), fast.matrixElement(n, k));
          assertEquals(ordinary.matrixElement(k, n), fast.matrixElement(k, n));
        }
      }
    }
  }

  private int score(final int state, final int width, final int r, final int c) {
    int total = 0;
    for (int i = 0; i < 3; ++i) {
      total += Integer.bitCount(state >>> ((r + i) * width + c) & 7);
    }
    return total;
  }

  private Z unequal(final int n, final int k) {
    int total = 0;
    for (int state = 0; state < 1 << (n * k); ++state) {
      boolean ok = true;
      for (int r = 0; ok && r + 2 < n; ++r) {
        for (int c = 0; ok && c + 2 < k; ++c) {
          final int s = score(state, k, r, c);
          ok = (r == 0 || s != score(state, k, r - 1, c)) && (c == 0 || s != score(state, k, r, c - 1));
        }
      }
      if (ok) {
        ++total;
      }
    }
    return Z.valueOf(total);
  }

  public void testUnequalAndHalf() {
    final MonotoneSquareSumArray seq = new MonotoneSquareSumArray(1, 3, 3, 2, true, true);
    final MonotoneSquareSumArray full = new MonotoneSquareSumArray(1, 3, 3, 2, true, false);
    for (int n = 2; n <= 4; ++n) {
      for (int k = 2; k <= 4; ++k) {
        final Z expected = unequal(n, k);
        assertEquals(expected.divide2(), seq.matrixElement(n, k));
        assertEquals(expected, full.matrixElement(n, k));
      }
    }
  }
}
