package irvine.oeis.a273;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A273021 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with 2*x*y + y*z - z*w - w*x a square, where w is a positive integer and x,y,z are nonnegative integers with x &lt;= y.
 * @author Gregory Morse
 */
public class A273021 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A273021() {
    super(1, 0, (x, y, z, w) -> w > 0
      && x <= y
      && Predicates.SQUARE.is(2 * x * y + y * z - z * w - w * x));
  }
}
