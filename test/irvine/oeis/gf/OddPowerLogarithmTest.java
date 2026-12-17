package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.a293.A293599;
import junit.framework.TestCase;

/**
 * Test the odd power sums.
 * @author Gregory Morse
 */
public class OddPowerLogarithmTest extends TestCase {

  public void testOdd() {
    final OddPowerLogarithm pos = new OddPowerLogarithm(true, false);
    final OddPowerLogarithm neg = new OddPowerLogarithm(false, true);
    final OddPowerLogarithm both = new OddPowerLogarithm(true, true);
    final A293599 sparse = new A293599();
    for (int k = 0; k < 100; ++k) {
      final Z b = neg.next();
      assertEquals(b.add(pos.next()), both.next());
      if (Integer.bitCount(k) == 1) {
        assertEquals(b, sparse.next());
      }
    }
  }
}
