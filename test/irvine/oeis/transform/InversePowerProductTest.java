package irvine.oeis.transform;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;

import junit.framework.TestCase;

/**
 * Tests for inverse formal power products.
 * @author Gregory Morse
 */
public class InversePowerProductTest extends TestCase {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;

  public void testFactors() {
    final Series<Q> first = RING.create(Q.ONE, Q.HALF);
    final Series<Q> second = RING.create(Q.ONE, Q.ZERO, Q.TWO.negate());
    final Series<Q> product = RING.multiply(first, second);
    final InversePowerProduct plain = new InversePowerProduct(product, false, (n, q) -> q.num());
    final InversePowerProduct reciprocal = new InversePowerProduct(RING.divide(RING.one(), product), true, (n, q) -> q.num());
    assertEquals(Q.HALF, plain.nextQ());
    assertEquals(Q.TWO.negate(), plain.nextQ());
    assertEquals(Q.HALF.negate(), reciprocal.nextQ());
    assertEquals(Q.TWO, reciprocal.nextQ());
    for (int n = 3; n < 20; ++n) {
      assertEquals(Q.ZERO, plain.nextQ());
      assertEquals(Q.ZERO, reciprocal.nextQ());
    }
  }

  public void testExponents() {
    final Series<Q> plus = RING.multiply(RING.pow(RING.onePlusXToTheN(1), 3), RING.onePlusXToTheN(4));
    final BinomialPowerInverse inversePlus = new BinomialPowerInverse(plus, true, 0);
    final BinomialPowerInverse inverseMinus = new BinomialPowerInverse(plus, false, 0);
    final int[] plusExponents = {3, 0, 0, 1, 0, 0, 0, 0, 0};
    final int[] minusExponents = {3, -3, 0, 1, 0, 0, 0, -1, 0};
    for (int n = 0; n < plusExponents.length; ++n) {
      assertEquals(plusExponents[n], inversePlus.next().intValueExact());
      assertEquals(minusExponents[n], inverseMinus.next().intValueExact());
    }
  }
}
