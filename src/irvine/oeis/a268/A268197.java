package irvine.oeis.a268;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A268197 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2 with w*(25*w + 24*x + 48*y + 96*z) a square, where w is a positive integer and x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A268197 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A268197() {
    super(1, 0, (x, y, z, w) -> w > 0
      && Predicates.SQUARE.is(w * (25 * w + 24 * x + 48 * y + 96 * z)));
  }
}
