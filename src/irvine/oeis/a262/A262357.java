package irvine.oeis.a262;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A262357 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2 with w^2*x^2 + 5*x^2*y^2 + 80*y^2*z^2 + 20*z^2*w^2 a square, where w is a positive integer and x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A262357 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A262357() {
    super(1, w -> w * w, (w, x, y, z) -> w > 0 && Predicates.SQUARE.is(Math.addExact(Math.multiplyExact(w * w + 5 * y * y, x * x), Math.multiplyExact(80 * y * y + 20 * w * w, z * z))));
  }
}
