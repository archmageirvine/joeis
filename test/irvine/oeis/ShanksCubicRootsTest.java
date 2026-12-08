package irvine.oeis;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.a348.A348723;
import irvine.oeis.a348.A348726;
import irvine.oeis.a348.A348727;
import irvine.oeis.a348.A348728;
import irvine.oeis.a348.A348729;
import junit.framework.TestCase;

/**
 * Tests for the positive roots and fractional-linear partners of Shanks cubics.
 * @author Gregory Morse
 */
public class ShanksCubicRootsTest extends TestCase {

  private static void checkRoot(final CR x, final int t) {
    final CR y = x.subtract(CR.valueOf(t)).multiply(x).subtract(CR.valueOf(t + 3)).multiply(x).subtract(CR.ONE);
    assertEquals(Z.ZERO, y.getApprox(-160));
  }

  public void testAllRoots() {
    checkRoot(new A348723().getCR(), 2);
    checkRoot(new A348726().getCR(), 4);
    checkRoot(new A348727().getCR().negate(), 4);
    checkRoot(new A348728().getCR().negate(), 4);
    checkRoot(new A348729().getCR(), 11);
  }
}
