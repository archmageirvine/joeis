package irvine.oeis.a281;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A281659 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with 9*x^2 + 16*y^2 + 24*z^2 + 48*w^2 a square, where x,y,z,w are nonnegative integers.
 * @author Gregory Morse
 */
public class A281659 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A281659() {
    super(0, 0, (x, y, z, w) -> Predicates.SQUARE.is(9 * x * x + 16 * y * y + 24 * z * z + 48 * w * w));
  }
}
