package irvine.oeis.a183;

import irvine.math.z.Z;

import junit.framework.TestCase;

public class A183772Test extends TestCase {

  private static int brute(final int rows, final int cols) {
    int total = 0;
    for (int bits = 0; bits < 1 << (rows * cols); ++bits) {
      int odd = 0;
      for (int r = 0; r < rows - 1; ++r) {
        for (int s = 0; s < cols - 1; ++s) {
          final int top = bits >>> (r * cols + s);
          odd += (top ^ (top >>> 1) ^ (top >>> cols) ^ (top >>> (cols + 1))) & 1;
        }
      }
      if (2 * odd == (rows - 1) * (cols - 1)) {
        ++total;
      }
    }
    return total;
  }

  public void testBalancedPlaquettes() {
    for (int h = 2; h <= 4; ++h) {
      for (int w = 2; w <= 4; ++w) {
        assertEquals(Z.valueOf(brute(h, w)).divide(32), A183772.count(h, w));
      }
    }
  }
}
