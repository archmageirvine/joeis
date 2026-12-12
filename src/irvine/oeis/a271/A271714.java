package irvine.oeis.a271;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A271714 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2 such that (10*w+5*x)^2 + (12*y+36*z)^2 is a square, where w is a positive integer and x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A271714 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A271714() {
    super(1, 0, (x, y, z, w) -> w > 0
      && Predicates.SQUARE.is((10 * w + 5 * x) * (10 * w + 5 * x) + (12 * y + 36 * z) * (12 * y + 36 * z)));
  }
}
