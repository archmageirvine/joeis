package irvine.oeis.a209;

import irvine.math.z.Z;

import junit.framework.TestCase;

public class A209534Test extends TestCase {

  private static long count(final int[] a, final int width, final int i) {
    if (i == a.length) {
      return 1;
    }
    long sum = 0;
    for (int d = 0; d < 3; ++d) {
      a[i] = d;
      if (i >= width && i % width != 0) {
        final int top = a[i - width - 1];
        final int right = a[i - width];
        final int left = a[i - 1];
        final int mask = (1 << (top - right + 2)) | (1 << (right - d + 2))
          | (1 << (d - left + 2)) | (1 << (left - top + 2));
        if (Integer.bitCount(mask) != 2) {
          continue;
        }
      }
      sum += count(a, width, i + 1);
    }
    return sum;
  }

  public void testAllSmallRectangles() {
    for (int h = 2; h <= 5; ++h) {
      for (int w = 2; w <= 5; ++w) {
        assertEquals(Z.valueOf(count(new int[h * w], w, 0)).divide2(), A209534.count(h, w));
      }
    }
  }
}
