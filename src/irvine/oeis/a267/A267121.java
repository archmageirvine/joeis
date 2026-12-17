package irvine.oeis.a267;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A267121 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with x*y*z*(x+9*y+11*z+10*w) a square, where x is a positive integer and y,z,w are nonnegative integers.
 * @author Gregory Morse
 */
public class A267121 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A267121() {
    super(1, x -> x * x, (x, y, z, w) -> x > 0 && Predicates.SQUARE.is(Math.multiplyExact(x * y * z, x + 9 * y + 11 * z + 10 * w)));
  }
}
