package irvine.oeis.a275;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A275344 Number of ordered ways to write n as x^2 + y^2 + z^2 + 2*w^2 with x + 2*y + 3*z a square, where x,y,z,w are nonnegative integers.
 * @author Gregory Morse
 */
public class A275344 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A275344() {
    super(0, w -> 2 * w * w, (w, x, y, z) -> Predicates.SQUARE.is(x + 2 * y + 3 * z));
  }
}
