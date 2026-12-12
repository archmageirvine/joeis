package irvine.oeis.a282;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A282561 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that both 2*x - y and 4*z^2 + 724*z*w + w^2 are squares.
 * @author Gregory Morse
 */
public class A282561 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A282561() {
    super(0, 0, (x, y, z, w) -> Predicates.SQUARE.is(2 * x - y)
      && Predicates.SQUARE.is(4 * z * z + 724 * z * w + w * w));
  }
}
