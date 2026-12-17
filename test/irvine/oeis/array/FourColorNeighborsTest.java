package irvine.oeis.array;

import junit.framework.TestCase;

/**
 * Check horizontal and diagonal neighbors by direct enumeration.
 * @author Gregory Morse
 */
public class FourColorNeighborsTest extends TestCase {

  private boolean valid(final int[] a, final int k, final boolean proper) {
    for (int i = 0; i < a.length; ++i) {
      int colors = 0;
      for (int j = 0; j < a.length; ++j) {
        if (Math.abs(i % k - j % k) == 1 && Math.abs(i / k - j / k) <= 1) {
          colors |= 1 << a[j];
        }
      }
      final int need = (1 << ((a[i] + 1) % 4)) | (1 << ((a[i] + 3) % 4));
      if ((colors & need) != need || (proper && (colors & (1 << a[i])) != 0)) {
        return false;
      }
    }
    return true;
  }

  public void testBoards() {
    for (final boolean proper : new boolean[] {false, true}) {
      final FourColorNeighbors seq = new FourColorNeighbors(proper);
      for (int n = 1; n <= 4; ++n) {
        for (int k = 1; n * k <= 9; ++k) {
          final int[] a = new int[n * k];
          int total = 0;
          for (int m = 0; m < 1 << (2 * (a.length - 1)); ++m) {
            for (int i = 1; i < a.length; ++i) {
              a[i] = (m >> (2 * (i - 1))) & 3;
            }
            if (valid(a, k, proper)) {
              ++total;
            }
          }
          assertEquals(total, seq.matrixElement(n, k).intValueExact());
        }
      }
    }
  }
}
