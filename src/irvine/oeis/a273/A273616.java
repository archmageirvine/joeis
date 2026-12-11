package irvine.oeis.a273;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A273616 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with (3*x^2+13*y^2)*z a square, where x,y,z,w are nonnegative integers.
 * @author Gregory Morse
 */
public class A273616 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A273616() {
    super(0, 0, (x, y, z, w) -> Predicates.SQUARE.is((3 * x * x + 13 * y * y) * z));
  }
}
