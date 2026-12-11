package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A300792 Number of ways to write n as x^2 + y^2 + z^2 + w^2, where w is a positive integer and x,y,z are nonnegative integers such that x or y or z is a square and 9*x^2 + 16*y^2 + 24*z^2 is also a square.
 * @author Gregory Morse
 */
public class A300792 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A300792() {
    super(1, 0, (x, y, z, w) -> w > 0
      && (Predicates.SQUARE.is(x) || Predicates.SQUARE.is(y) || Predicates.SQUARE.is(z))
      && Predicates.SQUARE.is(9 * x * x + 16 * y * y + 24 * z * z));
  }
}
