package irvine.oeis;

import irvine.math.padic.PAdicSeries;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for p-adic exponentials and logarithms.
 * @author Gregory Morse
 */
public class PAdicSeriesTest extends TestCase {

  public void testExponentialInverse() {
    for (final int b : new int[] {3, 4, 5, 7}) {
      final Z mod = Z.valueOf(b).pow(100);
      final Z pos = PAdicSeries.exp(b, b).approximation(100);
      final Z neg = PAdicSeries.exp(b, -b).approximation(100);
      assertEquals(Z.ONE, pos.multiply(neg).mod(mod));
    }
  }

  public void testLogarithms() {
    final Z r = PAdicSeries.log(2, 5).approximation(100);
    assertEquals(r.shiftLeft(1).mod(Z.ONE.shiftLeft(100)), PAdicSeries.log(2, 25).approximation(100));
    final Z a = PAdicSeries.log(2, -3, 5).approximation(100);
    final Z b = PAdicSeries.log(2, 5, -3).approximation(100);
    assertEquals(Z.ONE, a.multiply(b).mod(Z.ONE.shiftLeft(100)));
  }
}
