package irvine.oeis.a279;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A279612 Number of ways to write n = x^2 + y^2 + z^2 + w^2 with x + 2*y - 2*z a power of 4 (including 4^0 = 1), where x,y,z,w are nonnegative integers.
 * @author Gregory Morse
 */
public class A279612 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A279612() {
    super(1, 0, (x, y, z, w) -> Predicates.BASE_POWER.is(4, x + 2 * y - 2 * z));
  }
}
