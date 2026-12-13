package irvine.oeis;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a000.A000040;
import irvine.oeis.a183.A183132;
import irvine.oeis.a183.A183133;
import irvine.oeis.a267.A267572;
import junit.framework.TestCase;

/**
 * Check the accelerated FRACTRAN transitions against individual steps.
 * @author Gregory Morse
 */
public class FractranProgramTest extends TestCase {

  public void testInterception() {
    final FractranProgram alternating = new FractranProgram(new Q(3, 5), new Q(5));
    assertEquals(Z.FOUR, alternating.stepsTo(Z.ONE, Z.NINE));
    final FractranProgram doubling = new FractranProgram(new Q(2));
    assertEquals(Z.valueOf(200), doubling.stepsTo(Z.ONE, Z.ONE.shiftLeft(200)));
  }

  public void testKilminsterTrace() {
    final Sequence trace = new A183132();
    final Sequence accelerated = new A183133();
    final A000040 primes = new A000040();
    long steps = 0;
    Z state = trace.next();
    for (int n = 0; n < 8; ++n) {
      final Z target = Z.TEN.pow(primes.next().intValueExact());
      while (!state.equals(target)) {
        state = trace.next();
        ++steps;
      }
      assertEquals(Z.valueOf(steps), accelerated.next());
    }
  }

  public void testDifferentConwayVariant() {
    final Sequence sequence = new A267572();
    assertEquals(Z.valueOf(19), sequence.next());
    assertEquals(Z.valueOf(50), sequence.next());
    assertEquals(Z.valueOf(211), sequence.next());
  }
}
