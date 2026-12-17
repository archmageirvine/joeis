package irvine.oeis.a214;

import irvine.oeis.a215.A215122;
import junit.framework.TestCase;

/**
 * Test solid tableaux on three columns against direct corner deletion.
 * @author Gregory Morse
 */
public class A214775Test extends TestCase {

  private long count(final int a, final int b, final int c) {
    if (a < b || a < c || b < 0 || c < 0) {
      return 0;
    }
    if (b == 0 && c == 0) {
      return 1;
    }
    return count(a - 1, b, c) + count(a, b - 1, c) + count(a, b, c - 1);
  }

  public void testColumns() {
    final A214775 sum = new A214775();
    final A215122 product = new A215122();
    for (int n = 0; n <= 6; ++n) {
      for (int b = 0; b <= n; ++b) {
        final int c = n - b;
        assertEquals(count(n, b, c), sum.next().longValueExact());
        assertEquals(count(b * c, b, c), product.next().longValueExact());
      }
    }
  }
}
