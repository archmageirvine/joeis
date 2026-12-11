package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A300908 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with (3*x)^2 + (4*y)^2 + (12*z)^2 a square , where w is a positive integer and x,y,z are nonnegative integers such that z or 2*z or 3*z is a square.
 * @author Gregory Morse
 */
public class A300908 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A300908() {
    super(1, 0, (x, y, z, w) -> w > 0
      && (Predicates.SQUARE.is(z) || Predicates.SQUARE.is(2 * z) || Predicates.SQUARE.is(3 * z))
      && Predicates.SQUARE.is(9 * x * x + 16 * y * y + 144 * z * z));
  }
}
