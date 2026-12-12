package irvine.oeis.a282;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A282161 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x and (12*x)^2 + (5*y-10*z)^2 both squares, where x,y,z are nonnegative integers and w is a positive integer.
 * @author Gregory Morse
 */
public class A282161 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A282161() {
    super(1, 0, (x, y, z, w) -> w > 0
      && Predicates.SQUARE.is(x)
      && Predicates.SQUARE.is(144 * x * x + (5 * y - 10 * z) * (5 * y - 10 * z)));
  }
}
