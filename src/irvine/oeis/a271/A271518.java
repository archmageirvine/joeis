package irvine.oeis.a271;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A271518 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2 with x + 3*y + 5*z a square, where w, x, y and z are nonnegative integers.
 * @author Gregory Morse
 */
public class A271518 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A271518() {
    super(0, 0, (x, y, z, w) -> Predicates.SQUARE.is(x + 3 * y + 5 * z));
  }
}
