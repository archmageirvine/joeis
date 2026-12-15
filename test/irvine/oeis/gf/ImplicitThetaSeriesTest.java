package irvine.oeis.gf;

import junit.framework.TestCase;

/**
 * Tests the initial coefficients and the substitution x to x squared.
 * @author Gregory Morse
 */
public class ImplicitThetaSeriesTest extends TestCase {

  public void testLaurentShift() {
    final ImplicitThetaSeries a = new ImplicitThetaSeries(1, -1);
    assertEquals(1, a.getOffset());
    for (final long expected : new long[] {1, 1, 9, 80, 774}) {
      assertEquals(expected, a.next().longValueExact());
    }
  }

  public void testDilation() {
    final ImplicitThetaSeries a = new ImplicitThetaSeries(1, 1, 1, 0);
    final ImplicitThetaSeries b = new ImplicitThetaSeries(2, 1, 2, 0);
    for (final long expected : new long[] {1, 1, 4, 16, 60, 231, 920}) {
      assertEquals(expected, a.next().longValueExact());
      assertEquals(expected, b.next().longValueExact());
      assertEquals(0, b.next().signum());
    }
  }
}
