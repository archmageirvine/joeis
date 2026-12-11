package irvine.math.lattice;

import irvine.math.z.Z;

import junit.framework.TestCase;

public class OrderedPairSumArraysTest extends TestCase {

  private long brute(final int[] a, final int width, final int q, final int pos) {
    if (pos == a.length) {
      return 1;
    }
    long count = 0;
    for (int v = 0; v < q; ++v) {
      a[pos] = v;
      if (pos < width || pos % width == 0
        || a[pos] - a[pos - width - 1] >= a[pos - 1] - a[pos - width]) {
        count += brute(a, width, q, pos + 1);
      }
    }
    return count;
  }

  private void check(final int q, final int maxRows, final int maxColumns) {
    final OrderedPairSumArrays counter = new OrderedPairSumArrays(q);
    for (int h = 1; h <= maxRows; ++h) {
      for (int w = 1; w <= maxColumns; ++w) {
        assertEquals(h + " x " + w, Z.valueOf(brute(new int[h * w], w, q, 0)), counter.count(h, w));
      }
    }
  }

  public void testBinary() {
    check(2, 4, 4);
  }

  public void testLargerAlphabet() {
    check(3, 3, 3);
    check(4, 3, 2);
    check(4, 2, 3);
  }
}
