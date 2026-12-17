package irvine.oeis.array;

import junit.framework.TestCase;

/**
 * Check the diagonal sweep by direct coloring.
 * @author Gregory Morse
 */
public class SlantedNeighborArraysTest extends TestCase {

  private int count(final int[] a, final int k, final boolean successor, final boolean proper, final int pos) {
    if (pos < a.length) {
      int total = 0;
      for (int c = 0; c < 3; ++c) {
        a[pos] = c;
        total += count(a, k, successor, proper, pos + 1);
      }
      return total;
    }
    for (int i = 0; i < a.length; ++i) {
      if (proper && i % k != 0 && (a[i - 1] == a[i] || (i + k < a.length && a[i + k - 1] == a[i]))) {
        return 0;
      }
      final int want = successor ? (a[i] + 1) % 3 : 2 - a[i];
      if ((i % k == 0 || (a[i - 1] != want && (i + k >= a.length || a[i + k - 1] != want)))
        && (i % k == k - 1 || (a[i + 1] != want && (i < k || a[i - k + 1] != want)))) {
        return 0;
      }
    }
    return 1;
  }

  public void testRectangles() {
    for (final boolean successor : new boolean[] {false, true}) {
      for (final boolean proper : new boolean[] {false, true}) {
        final SlantedNeighborArrays seq = new SlantedNeighborArrays(3, successor, proper);
        for (int n = 1; n <= 4; ++n) {
          for (int k = 1; n * k <= 10; ++k) {
            assertEquals(count(new int[n * k], k, successor, proper, successor ? 1 : 0), seq.matrixElement(n, k).intValueExact());
          }
        }
      }
    }
  }
}
