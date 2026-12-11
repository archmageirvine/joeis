package irvine.oeis.a272;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A272084 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with 4*x^2 + 5*y^2 + 20*z*w a square, where x,y,z,w are nonnegative integers with z &lt; w.
 * @author Gregory Morse
 */
public class A272084 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A272084() {
    super(1, 0, (x, y, z, w) -> z < w
      && Predicates.SQUARE.is(4 * x * x + 5 * y * y + 20 * z * w));
  }
}
