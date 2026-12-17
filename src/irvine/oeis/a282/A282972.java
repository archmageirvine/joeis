package irvine.oeis.a282;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A282972 Number of ways to write n as 4*x^4 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that 79*y^2 - 220*y*z + 205*z^2 is a square.
 * @author Gregory Morse
 */
public class A282972 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A282972() {
    super(0, x -> 4 * x * x * x * x, (x, y, z, w) -> Predicates.SQUARE.is(79 * y * y - 220 * y * z + 205 * z * z));
  }
}
