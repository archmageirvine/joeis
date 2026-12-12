package irvine.oeis.a279;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A279522 Number of ways to write n as w^2 + x^2 + y^2 + z^2 with w + 2*x + 3*y + 5*z a square, where w,x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A279522 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A279522() {
    super(0, 0, (x, y, z, w) -> Predicates.SQUARE.is(w + 2 * x + 3 * y + 5 * z));
  }
}
