package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a011.A011772;
import irvine.oeis.a344.A344005;
import irvine.oeis.a354.A354991;
import irvine.oeis.a354.A354992;
import irvine.oeis.a354.A354998;
import junit.framework.TestCase;

/**
 * Tests of oblong and triangular divisibility.
 * @author Gregory Morse
 */
public class OblongFamiliesTest extends TestCase {

  private static long least(final int n) {
    long k = 1;
    while ((k * (k + 1)) % n != 0) {
      ++k;
    }
    return k;
  }

  public void testWitnesses() {
    final A344005 oblong = new A344005();
    final A011772 triangular = new A011772();
    for (int n = 1; n <= 512; ++n) {
      assertEquals(Z.valueOf(least(n)), oblong.next());
      assertEquals(Z.valueOf(least(2 * n)), triangular.next());
      assertEquals(Z.valueOf(least(n)), oblong.a(Z.valueOf(n)));
    }
    final Z big = Z.ONE.shiftLeft(64);
    assertEquals(big.subtract(1), oblong.a(big));
  }

  public void testDivisorWitnesses() {
    final A354991 equal = new A354991();
    final A354992 smaller = new A354992();
    final A354998 first = new A354998();
    for (int n = 1; n <= 100; ++n) {
      final long w = least(n);
      int same = 0;
      int less = 0;
      int min = n;
      for (int d = 1; d <= n; ++d) {
        if (n % d == 0) {
          if (least(d) == w) {
            ++same;
            min = Math.min(min, d);
          } else {
            assertTrue(least(d) < w);
            ++less;
          }
        }
      }
      assertEquals(Z.valueOf(same), equal.next());
      assertEquals(Z.valueOf(less), smaller.next());
      assertEquals(Z.valueOf(min), first.next());
    }
  }
}
