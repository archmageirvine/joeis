package irvine.oeis.a271;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A271778 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers and x^2 + 3*y^2 + 5*z^2 - 8*w^2 a square.
 * @author Gregory Morse
 */
public class A271778 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A271778() {
    super(0, 0, (x, y, z, w) -> Predicates.SQUARE.is(x * x + 3 * y * y + 5 * z * z - 8 * w * w));
  }
}
