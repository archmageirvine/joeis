package irvine.oeis.a271;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A271824 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with (x+2*y)^2 + 8*z^2 + 40*w^2 a square, where x is a positive integer and y,z,w are nonnegative integers.
 * @author Gregory Morse
 */
public class A271824 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A271824() {
    super(1, 0, (x, y, z, w) -> x > 0
      && Predicates.SQUARE.is((x + 2 * y) * (x + 2 * y) + 8 * z * z + 40 * w * w));
  }
}
