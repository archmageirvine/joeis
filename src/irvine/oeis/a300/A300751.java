package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A300751 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x + 3*y + 5*z a positive square, where x,y,z,w are nonnegative integers such that 2*x or y or z is a square.
 * @author Gregory Morse
 */
public class A300751 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A300751() {
    super(1, 0, (x, y, z, w) -> x + y + z > 0
      && Predicates.SQUARE.is(x + 3 * y + 5 * z)
      && (Predicates.SQUARE.is(2 * x) || Predicates.SQUARE.is(y) || Predicates.SQUARE.is(z)));
  }
}
