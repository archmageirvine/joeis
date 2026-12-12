package irvine.oeis.a381;

import irvine.math.z.Z;
import irvine.oeis.a362.A362611;
import irvine.oeis.a362.A362613;
import irvine.oeis.a363.A363131;
import irvine.oeis.a367.A367580;
import irvine.oeis.a367.A367859;
import junit.framework.TestCase;

/**
 * Tests for statistics of prime factors and their multiplicities.
 * @author Gregory Morse
 */
public class PrimeFactorValuesTest extends TestCase {

  public void testFactorValueOrderAndTies() {
    final Z[] row = A381178.sortedFactorValues(60);
    final long[] want = {1, 1, 2, 2, 3, 5};
    assertEquals(want.length, row.length);
    for (int k = 0; k < want.length; ++k) {
      assertEquals(Z.valueOf(want[k]), row[k]);
    }
    assertEquals(Z.ONE, new A381403().a(60));
    assertEquals(Z.TWO, new A381404().a(60));
    assertEquals(Z.ONE, new A381576().a(60));
  }

  public void testModesOfPrimeFactors() {
    final A362611 high = new A362611();
    final A362613 low = new A362613();
    final A363131 other = new A363131();
    for (int n = 1; n < 180; ++n) {
      high.next();
      low.next();
      other.next();
    }
    // 180 = 2^2 * 3^2 * 5: two modes, one co-mode.
    assertEquals(Z.TWO, high.next());
    assertEquals(Z.ONE, low.next());
    assertEquals(Z.TWO, other.next());
  }

  public void testMultiplicityRepresentatives() {
    // 6300 = 2^2 * 3^2 * 5^2 * 7.
    assertEquals(Z.valueOf(56), new A367580().a(6300));
    assertEquals(Z.valueOf(875), new A367859().a(6300));
  }
}
