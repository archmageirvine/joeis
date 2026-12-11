package irvine.oeis.a271;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A271644 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2 such that w*x + 2*x*y + 2*y*z is a square, where w is a positive integer and x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A271644 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A271644() {
    super(1, 0, (x, y, z, w) -> w > 0
      && Predicates.SQUARE.is(w * x + 2 * x * y + 2 * y * z));
  }
}
