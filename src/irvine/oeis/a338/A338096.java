package irvine.oeis.a338;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A338096 Number of ways to write 2*n+1 as x^2 + y^2 + z^2 + w^2 with x + 2*y + 3*z a positive power of two, where x, y, z, w are nonnegative integers.
 * @author Gregory Morse
 */
public class A338096 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A338096() {
    super(0, 2, 1, 0, (x, y, z, w) -> x + 2 * y + 3 * z > 1
      && Predicates.POWER_OF_TWO.is(x + 2 * y + 3 * z));
  }
}
