package irvine.oeis.a335;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A335624 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x + 3*y + 4*z a square, where x, y, z, w are nonnegative integers.
 * @author Gregory Morse
 */
public class A335624 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A335624() {
    super(0, 0, (x, y, z, w) -> Predicates.SQUARE.is(x + 3 * y + 4 * z));
  }
}
