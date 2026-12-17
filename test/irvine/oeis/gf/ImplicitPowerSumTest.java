package irvine.oeis.gf;

import irvine.oeis.a303.A303056;
import irvine.oeis.a307.A307940;
import irvine.oeis.a325.A325577;
import junit.framework.TestCase;

/**
 * Check initial coefficients of the three power sums.
 * @author Gregory Morse
 */
public class ImplicitPowerSumTest extends TestCase {

  private void check(final ImplicitPowerSum seq, final int... expected) {
    for (final int value : expected) {
      assertEquals(value, seq.next().intValueExact());
    }
  }

  public void testForms() {
    check(new A303056(), 1, 1, 1, 8);
    check(new A307940(), 1, 1, 2, 8);
    check(new A325577(), 1, 1, 0, 1);
  }
}
