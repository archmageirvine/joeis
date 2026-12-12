package irvine.oeis.a209;

import irvine.math.z.Z;

import junit.framework.TestCase;

public class A209898Test extends TestCase {

  private static long count(final int[] a, final int w, final int i) {
    if (i == a.length) {
      return 1;
    }
    long sum = 0;
    for (int d = 0; d < 3; ++d) {
      a[i] = d;
      if (i >= w && i % w != 0) {
        final int top = a[i - w - 1];
        final int right = a[i - w];
        final int left = a[i - 1];
        final int mask = (1 << (top - right + 2)) | (1 << (right - d + 2))
          | (1 << (d - left + 2)) | (1 << (left - top + 2));
        if (Integer.bitCount(mask) != 1 && Integer.bitCount(mask) != 4) {
          continue;
        }
      }
      sum += count(a, w, i + 1);
    }
    return sum;
  }

  public void testAllSmallRectangles() {
    final A209898 array = new A209898();
    for (int k = 0; k <= 6; ++k) {
      for (int n = 0; n <= k; ++n) {
        final int h = n + 2;
        final int w = k - n + 2;
        assertEquals(Z.valueOf(count(new int[h * w], w, 0)), array.next());
      }
    }
  }
}
