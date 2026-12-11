package irvine.oeis.a273;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A273107 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with (8*x+12*y)^2 + (15*z)^2 a square, where x,y,z,w are nonnegative integers with x+y &gt; 0 and z &gt; 0.
 * @author Gregory Morse
 */
public class A273107 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A273107() {
    super(1, 0, (x, y, z, w) -> x + y > 0
      && z > 0
      && Predicates.SQUARE.is((8 * x + 12 * y) * (8 * x + 12 * y) + 225 * z * z));
  }
}
