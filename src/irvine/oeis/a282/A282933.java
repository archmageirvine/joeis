package irvine.oeis.a282;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A282933 Number of ways to write n as x^4 + y^2 + z^2 + w^2 with x,y,z nonnegative integers and w a positive integer such that 8*y^2 - 8*y*z + 9*z^2 is a square.
 * @author Gregory Morse
 */
public class A282933 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A282933() {
    super(1, x -> x * x * x * x, (x, y, z, w) -> w > 0 && Predicates.SQUARE.is(8 * y * y - 8 * y * z + 9 * z * z));
  }
}
