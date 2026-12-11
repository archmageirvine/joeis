package irvine.oeis.a337;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A337082 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with 2*x^2 + 4*y^2 - 7*x*y a power of two (including 2^0 = 1), where x, y, z, w are nonnegative integers with z &lt;= w.
 * @author Gregory Morse
 */
public class A337082 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A337082() {
    super(1, 0, (x, y, z, w) -> z <= w
      && Predicates.POWER_OF_TWO.is(2 * x * x + 4 * y * y - 7 * x * y));
  }
}
