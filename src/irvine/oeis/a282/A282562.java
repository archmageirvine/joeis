package irvine.oeis.a282;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A282562 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that both 2*x - y and 9*z^2 + 666*z*w + w^2 are squares.
 * @author Gregory Morse
 */
public class A282562 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A282562() {
    super(0, 0, (x, y, z, w) -> Predicates.SQUARE.is(2 * x - y)
      && Predicates.SQUARE.is(9 * z * z + 666 * z * w + w * w));
  }
}
