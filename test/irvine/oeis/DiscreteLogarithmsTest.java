package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the inverse relation between powers and logarithms.
 * @author Gregory Morse
 */
public class DiscreteLogarithmsTest extends TestCase {

  private void check(final int base, final int prime) {
    final Sequence seq = new DiscreteLogarithms(base, prime);
    for (int n = 1; n < prime; ++n) {
      final Z k = seq.next();
      assertTrue(k.signum() >= 0 && k.compareTo(Z.valueOf(prime - 1)) < 0);
      assertEquals(Z.valueOf(n), Z.valueOf(base).modPow(k, Z.valueOf(prime)));
    }
    assertNull(seq.next());
  }

  public void testLogs() {
    check(1, 2);
    check(3, 17);
    check(3, 257);
  }

  public void testNotPrimitive() {
    try {
      new DiscreteLogarithms(2, 7);
      fail();
    } catch (final IllegalArgumentException e) {
      // Expected.
    }
  }
}
