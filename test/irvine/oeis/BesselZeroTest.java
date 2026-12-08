package irvine.oeis;

import irvine.math.cr.CR;
import irvine.math.cr.functions.BesselZero;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for first positive Bessel zeros.
 * @author Gregory Morse
 */
public class BesselZeroTest extends TestCase {

  public void testDerivativeAtOrderZero() {
    final CR der = new BesselZero(0, true);
    final CR fun = new BesselZero(1, false);
    assertEquals(Z.ZERO, der.subtract(fun).getApprox(-160));
  }

  public void testSeparationAndOrder() {
    CR last = CR.ZERO;
    for (int n = 1; n <= 8; ++n) {
      final CR der = new BesselZero(n, true);
      final CR fun = new BesselZero(n, false);
      assertTrue(fun.compareTo(last) > 0);
      assertTrue(der.compareTo(CR.valueOf(n)) > 0);
      assertTrue(fun.subtract(der).compareTo(CR.HALF_PI) > 0);
      last = fun;
    }
  }
}
