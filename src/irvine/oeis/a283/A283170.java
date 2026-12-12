package irvine.oeis.a283;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A283170 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x + 2*y and z + 2*w both squares, where x and w are nonnegative integers, and y and z are integers.
 * @author Gregory Morse
 */
public class A283170 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A283170() {
    super(0, SIGNED_Y | SIGNED_Z, (x, y, z, w) -> Predicates.SQUARE.is(x + 2 * y)
      && Predicates.SQUARE.is(z + 2 * w));
  }
}
