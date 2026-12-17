package irvine.oeis.a269;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A269400 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2 with 6*w^2*x^2 + 12*x^2*y^2 + 52*y^2*z^2 + 27*z^2*w^2 a square, where w,x,y are nonnegative integers and z is a positive integer.
 * @author Gregory Morse
 */
public class A269400 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A269400() {
    super(1, w -> w * w, (w, x, y, z) -> z > 0 && Predicates.SQUARE.is(Math.addExact(Math.multiplyExact(6 * w * w + 12 * y * y, x * x), Math.multiplyExact(52 * y * y + 27 * w * w, z * z))));
  }
}
