package irvine.oeis.a272;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A272332 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2 with 36*x^2*y + 12*y^2*z + z^2*x a square, where w is a positive integer and x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A272332 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A272332() {
    super(1, 0, (x, y, z, w) -> w > 0
      && Predicates.SQUARE.is(36 * x * x * y + 12 * y * y * z + z * z * x));
  }
}
