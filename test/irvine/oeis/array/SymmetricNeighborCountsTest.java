package irvine.oeis.array;

import junit.framework.TestCase;

/**
 * Check both color conventions by enumerating small symmetric matrices.
 * @author Gregory Morse
 */
public class SymmetricNeighborCountsTest extends TestCase {

  private boolean valid(final int[][] a, final int mask) {
    for (int i = 0; i < 3; ++i) {
      for (int j = 0; j < 3; ++j) {
        final int x = a[i][j];
        int degree = i > 0 && a[i - 1][j] == x ? 1 : 0;
        degree += i < 2 && a[i + 1][j] == x ? 1 : 0;
        degree += j > 0 && a[i][j - 1] == x ? 1 : 0;
        degree += j < 2 && a[i][j + 1] == x ? 1 : 0;
        if ((mask & (1 << degree)) == 0) {
          return false;
        }
      }
    }
    return true;
  }

  public void testCompare() {
    final int[][] a = new int[3][3];
    for (int mask = 1; mask < 32; ++mask) {
      for (final boolean canonical : new boolean[] {true, false}) {
        int count = 0;
        for (int code = 0; code < 729; ++code) {
          int v = code;
          int used = 0;
          boolean ordered = true;
          for (int i = 0; i < 3; ++i) {
            for (int j = 0; j <= i; ++j) {
              final int x = v % 3;
              a[i][j] = x;
              a[j][i] = x;
              ordered &= x <= used;
              used = Math.max(used, x + 1);
              v /= 3;
            }
          }
          if ((canonical ? ordered : a[0][0] == 0) && valid(a, mask)) {
            ++count;
          }
        }
        final SymmetricNeighborCounts seq = new SymmetricNeighborCounts(3, mask, canonical);
        seq.next();
        seq.next();
        assertEquals(count, seq.next().intValueExact());
      }
    }
  }
}
