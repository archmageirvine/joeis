package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A300791 Number of ways to write n as x^2 + y^2 + z^2 + w^2, where w is a positive integer and x,y,z are nonnegative integers for which x or y or z is a square and (12*x)^2 + (15*y)^2 + (20*z)^2 is also a square.
 * @author Gregory Morse
 */
public class A300791 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A300791() {
    super(1, 0, (x, y, z, w) -> w > 0
      && (Predicates.SQUARE.is(x) || Predicates.SQUARE.is(y) || Predicates.SQUARE.is(z))
      && Predicates.SQUARE.is(144 * x * x + 225 * y * y + 400 * z * z));
  }
}
