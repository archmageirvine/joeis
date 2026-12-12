package irvine.oeis.a271;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A271665 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2 such that w^2 + 4*x*y + 8*y*z + 32*z*x is a square, where w is a positive integer and x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A271665 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A271665() {
    super(1, 0, (x, y, z, w) -> w > 0
      && Predicates.SQUARE.is(w * w + 4 * x * y + 8 * y * z + 32 * z * x));
  }
}
