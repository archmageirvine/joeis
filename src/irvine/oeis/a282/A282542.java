package irvine.oeis.a282;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A282542 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that x + 3*y + 5*z and (at least) one of y,z,w are squares.
 * @author Gregory Morse
 */
public class A282542 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A282542() {
    super(0, 0, (x, y, z, w) -> Predicates.SQUARE.is(x + 3 * y + 5 * z)
      && (Predicates.SQUARE.is(y) || Predicates.SQUARE.is(z) || Predicates.SQUARE.is(w)));
  }
}
