package irvine.oeis.a338;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A338019 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with 3*x + 10*y + 36*z a positive square, where x, y, z, w are nonnegative integers.
 * @author Gregory Morse
 */
public class A338019 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A338019() {
    super(1, 0, (x, y, z, w) -> x + y + z > 0
      && Predicates.SQUARE.is(3 * x + 10 * y + 36 * z));
  }
}
