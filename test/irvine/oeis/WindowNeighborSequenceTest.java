package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Verifies the two window counters against literal binary arrays.
 * @author Gregory Morse
 */
public class WindowNeighborSequenceTest extends TestCase {
  private static boolean valid(final int grid, final int n, final int d, final int sum) {
    for (int a = 0; a <= d; ++a) {
      for (int b = 0; b <= d; ++b) {
        int k = 0;
        for (int r = a; r < a + n - d; ++r) {
          for (int c = b; c < b + n - d; ++c) {
            k += (grid >>> (r * n + c)) & 1;
          }
        }
        if (k != sum) {
          return false;
        }
      }
    }
    for (int p = 0; p < n * n; ++p) {
      final int x = (grid >>> p) & 1;
      if (!(p >= n && ((grid >>> (p - n)) & 1) == x
        || p < (n - 1) * n && ((grid >>> (p + n)) & 1) == x
        || p % n > 0 && ((grid >>> (p - 1)) & 1) == x
        || p % n + 1 < n && ((grid >>> (p + 1)) & 1) == x)) {
        return false;
      }
    }
    return true;
  }

  public void testLiteral() {
    for (final int[] a : new int[][] {{3, 1, 2}, {4, 1, 6}, {4, 1, 7}, {4, 2, 4}}) {
      final int n = a[0];
      int expected = 0;
      for (int grid = 0; grid < 1 << (n * n); ++grid) {
        if (valid(grid, n, a[1], a[2])) {
          ++expected;
        }
      }
      assertEquals(Z.valueOf(expected), new WindowNeighborSequence(a[1], a[2]).count(n));
    }
  }

  public void testExteriorRows() {
    assertEquals(Z.valueOf(98), new WindowNeighborSequence(2, 6).count(5));
    assertEquals(Z.valueOf(540), new WindowNeighborSequence(3, 5).count(6));
    assertEquals(Z.valueOf(24646), new WindowNeighborSequence(3, 5).count(7));
  }
}
