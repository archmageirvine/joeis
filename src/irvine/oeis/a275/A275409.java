package irvine.oeis.a275;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A275409 Number of ordered ways to write n as 2*w^2 + x^2 + y^2 + z^2 with w + x + 2*y + 4*z a square, where w,x,y,z are nonnegative integers.
 * @author Gregory Morse
 */
public class A275409 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A275409() {
    super(0, w -> 2 * w * w, (w, x, y, z) -> Predicates.SQUARE.is(w + x + 2 * y + 4 * z));
  }
}
