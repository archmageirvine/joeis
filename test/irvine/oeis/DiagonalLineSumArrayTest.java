package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for checkerboard factorization of diagonal constraints.
 * @author Gregory Morse
 */
public class DiagonalLineSumArrayTest extends TestCase {

  private static int digit(final int entries, final int n) {
    return entries >>> n & 1;
  }

  private Z brute(final int h, final int w, final int diag, final int anti) {
    int total = 0;
    for (int b = 0; b < 1 << (h * w); ++b) {
      boolean ok = true;
      for (int r = 0; r + 2 < h && ok; ++r) {
        for (int c = 0; c + 2 < w && ok; ++c) {
          final int a = r * w + c;
          final int m = digit(b, a + w + 1);
          final int d = m + digit(b, a) + digit(b, a + 2 * w + 2);
          final int e = m + digit(b, a + 2) + digit(b, a + 2 * w);
          ok = (diag >>> d & anti >>> e & 1) != 0;
        }
      }
      if (ok) {
        ++total;
      }
    }
    return Z.valueOf(total);
  }

  public void testBruteForce() {
    for (final int[] masks : new int[][] {{15, 15}, {13, 13}, {13, 11}, {14, 7}, {1, 8}, {0, 2}, {5, 11}}) {
      final DiagonalLineSumArray seq = new DiagonalLineSumArray(1, 3, 3, masks[0], masks[1]);
      for (int n = 3; n <= 4; ++n) {
        for (int k = 3; k <= 4; ++k) {
          assertEquals(brute(n, k, masks[0], masks[1]), seq.matrixElement(n, k));
        }
      }
    }
  }
}
