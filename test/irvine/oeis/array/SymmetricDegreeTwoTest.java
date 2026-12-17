package irvine.oeis.array;

import junit.framework.TestCase;

/**
 * Compare half-board joins with direct enumeration.
 * @author Gregory Morse
 */
public class SymmetricDegreeTwoTest extends TestCase {

  private boolean valid(final int[][] a) {
    for (int i = 0; i < a.length; ++i) {
      for (int j = 0; j <= i; ++j) {
        final int x = a[i][j];
        int degree = i > 0 && a[i - 1][j] == x ? 1 : 0;
        degree += i + 1 < a.length && a[i + 1][j] == x ? 1 : 0;
        degree += j > 0 && a[i][j - 1] == x ? 1 : 0;
        degree += j + 1 < a.length && a[i][j + 1] == x ? 1 : 0;
        if (degree != 2) {
          return false;
        }
      }
    }
    return true;
  }

  private int count(final int[][] a, final int i, final int j, final int q, final boolean canonical, final int used) {
    if (i == a.length) {
      return valid(a) ? 1 : 0;
    }
    int total = 0;
    for (int x = 0; x < (canonical ? Math.min(q, used + 1) : q); ++x) {
      a[i][j] = x;
      a[j][i] = x;
      total += count(a, i == j ? i + 1 : i, i == j ? 0 : j + 1, q, canonical, Math.max(used, x + 1));
    }
    return total;
  }

  public void testBoards() {
    for (int q = 3; q <= 4; ++q) {
      for (final boolean canonical : new boolean[] {false, true}) {
        final SymmetricDegreeTwo seq = new SymmetricDegreeTwo(q, canonical);
        for (int n = 2; n <= 4; n += 2) {
          assertEquals(count(new int[n][n], 1, 0, q, canonical, 1), seq.next().intValueExact());
        }
      }
    }
  }
}
