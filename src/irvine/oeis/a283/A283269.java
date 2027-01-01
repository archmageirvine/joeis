package irvine.oeis.a283;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A283269 Number of ways to write n as x^2 + y^2 + z^2 with x,y,z integers such that x + 3*y + 5*z is a square.
 * @author Gregory Morse
 */
public class A283269 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A283269() {
    super(0, SIGNED_X | SIGNED_Y | SIGNED_Z, (x, y, z, w) -> w == 0 && x + 3 * y + 5 * z >= 0 && Predicates.SQUARE.is(x + 3 * y + 5 * z));
  }
}
