package irvine.oeis.a337;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A337743 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x + 2*y a power of four (including 4^0 = 1), where x, y, z, w are nonnegative integers with z &lt;= w.
 * @author Gregory Morse
 */
public class A337743 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A337743() {
    super(1, 0, (x, y, z, w) -> z <= w
      && Predicates.BASE_POWER.is(4, x + 2 * y));
  }
}
