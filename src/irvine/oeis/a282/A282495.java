package irvine.oeis.a282;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A282495 Number of ways to write n as x^4 + y^2 + z^2 + w^2 with y^2 + 228*y*z + 60*z^2 a square, where x,y,z are nonnegative integers and w is a positive integer.
 * @author Gregory Morse
 */
public class A282495 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A282495() {
    super(1, x -> x * x * x * x, (x, y, z, w) -> w > 0 && Predicates.SQUARE.is(y * y + 228 * y * z + 60 * z * z));
  }
}
