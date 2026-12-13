package irvine.oeis.a332;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a062.A062327;

import junit.framework.TestCase;

/**
 * Tests for equal Gaussian divisor counts across consecutive inputs.
 * @author Gregory Morse
 */
public class GaussianDivisorRunsTest extends TestCase {

  public void testConsecutivePairs() {
    final Sequence runs = new A332313(2);
    final A062327 tau = new A062327();
    Z previous = tau.next();
    for (long k = 1; k <= 70000; ++k) {
      final Z count = tau.next();
      if (count.equals(previous)) {
        assertEquals(Z.valueOf(k), runs.next());
      }
      previous = count;
    }
  }
}
