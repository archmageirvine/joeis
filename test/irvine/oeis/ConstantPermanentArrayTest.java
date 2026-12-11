package irvine.oeis;

import irvine.math.z.Z;

import junit.framework.TestCase;

public class ConstantPermanentArrayTest extends TestCase {

  private long brute(final int[] a, final int width, final int q, final int pos, final int permanent) {
    if (pos == a.length) {
      return 1;
    }
    long count = 0;
    for (int v = 0; v < q; ++v) {
      a[pos] = v;
      if (pos < width || pos % width == 0) {
        count += brute(a, width, q, pos + 1, permanent);
      } else {
        final int p = a[pos - width - 1] * v + a[pos - width] * a[pos - 1];
        if (p > 0 && (permanent == 0 || p == permanent)) {
          count += brute(a, width, q, pos + 1, p);
        }
      }
    }
    return count;
  }

  public void testRectangles() {
    for (int q = 2; q <= 4; ++q) {
      final ConstantPermanentArray array = new ConstantPermanentArray(1, 2, 2, q);
      for (int rows = 2; rows <= 3; ++rows) {
        for (int cols = 2; cols <= 3; ++cols) {
          assertEquals(Z.valueOf(brute(new int[rows * cols], cols, q, 0, 0)), array.matrixElement(rows, cols));
        }
      }
    }
  }
}
