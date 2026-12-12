package irvine.oeis.a279;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A279056 Number of ways to write n as w^2 + x^2 + y^2 + z^2 with w a positive integer and x,y,z nonnegative integers such that x^3 + 4*y*z*(y-z) is a square.
 * @author Gregory Morse
 */
public class A279056 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A279056() {
    super(1, 0, (x, y, z, w) -> w > 0
      && Predicates.SQUARE.is(x * x * x + 4 * y * z * (y - z)));
  }
}
