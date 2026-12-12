package irvine.oeis.a272;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A272336 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with x^4 + y^3*z a square, where x,y,z,w are nonnegative integers with z &gt; 0.
 * @author Gregory Morse
 */
public class A272336 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A272336() {
    super(1, 0, (x, y, z, w) -> z > 0
      && Predicates.SQUARE.is(x * x * x * x + y * y * y * z));
  }
}
