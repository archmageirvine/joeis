package irvine.oeis.a245;

import junit.framework.TestCase;

/**
 * Test the last entry of the first row against direct tableau growth.
 * @author Gregory Morse
 */
public class A245002Test extends TestCase {

  private void extend(final int[] rows, final int n, final int last, final int[][] counts) {
    ++counts[n][last];
    if (n < rows.length) {
      for (int i = 0; i <= n; ++i) {
        if (i == 0 || rows[i] < rows[i - 1]) {
          ++rows[i];
          extend(rows, n + 1, i == 0 ? n + 1 : last, counts);
          --rows[i];
        }
      }
    }
  }

  public void testLast() {
    final int[][] counts = new int[13][13];
    extend(new int[12], 0, 0, counts);
    for (int k = 4; k <= 10; ++k) {
      final A245002 seq = new A245002(k);
      for (int n = k; n <= 12; ++n) {
        assertEquals(counts[n][k], seq.next().intValueExact());
      }
    }
  }
}
