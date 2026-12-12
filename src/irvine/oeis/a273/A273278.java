package irvine.oeis.a273;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A273278 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that x^2*y^2 + 3*y^2*z^2 + 2*z^2*w^2 is a square.
 * @author Gregory Morse
 */
public class A273278 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A273278() {
    super(0, 0, (x, y, z, w) -> Predicates.SQUARE.is(x * x * y * y + 3 * y * y * z * z + 2 * z * z * w * w));
  }
}
