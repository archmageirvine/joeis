package irvine.oeis.a271;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A271513 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2  with 3*x^2 + 4*y^2 + 9*z^2 a square, where w, x, y and z are nonnegative integers.
 * @author Gregory Morse
 */
public class A271513 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A271513() {
    super(0, 0, (x, y, z, w) -> Predicates.SQUARE.is(3 * x * x + 4 * y * y + 9 * z * z));
  }
}
