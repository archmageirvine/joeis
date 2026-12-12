package irvine.oeis.a147;

import irvine.math.z.Z;

import junit.framework.TestCase;

public class A147602Test extends TestCase {

  public void testRows() {
    final A147602 seq = new A147602();
    assertEquals(Z.ONE, seq.next());
    for (int n = 1; n <= 120; ++n) {
      Z sum = Z.ZERO;
      for (int k = 0; k <= 2 * n; ++k) {
        final Z value = seq.next();
        assertEquals(value, seq.a(n, 2 * n - k));
        sum = sum.add(value);
      }
      assertEquals(n == 1 ? Z.ZERO : Z.ONE, sum);
      assertEquals(n == 1 ? Z.TWO : n <= 4 ? Z.THREE : Z.FIVE, seq.a(n, n));
    }
  }
}
