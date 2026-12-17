package irvine.oeis.a230;

import junit.framework.TestCase;

/**
 * Test all four-color assignments on small rectangles.
 * @author Gregory Morse
 */
public class A230805Test extends TestCase {

  private boolean valid(final int[] a, final int k) {
    for (int i = 0; i < a.length; ++i) {
      int colors = 0;
      if (i >= k) {
        colors |= 1 << a[i - k];
      }
      if (i + k < a.length) {
        colors |= 1 << a[i + k];
      }
      if (i % k != 0) {
        colors |= 1 << a[i - 1];
      }
      if (i % k != k - 1) {
        colors |= 1 << a[i + 1];
      }
      final int need = (1 << ((a[i] + 1) % 4)) | (1 << ((a[i] + 3) % 4));
      if ((colors & need) != need) {
        return false;
      }
    }
    return true;
  }

  public void testSmall() {
    final A230805 seq = new A230805();
    for (int n = 1; n <= 3; ++n) {
      for (int k = 1; n * k <= 9; ++k) {
        final int[] a = new int[n * k];
        int total = 0;
        for (int m = 0; m < 1 << (2 * (a.length - 1)); ++m) {
          for (int i = 1; i < a.length; ++i) {
            a[i] = (m >> (2 * (i - 1))) & 3;
          }
          if (valid(a, k)) {
            ++total;
          }
        }
        assertEquals(total, seq.matrixElement(n, k).intValueExact());
      }
    }
  }
}
