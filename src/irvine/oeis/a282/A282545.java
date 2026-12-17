package irvine.oeis.a282;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A282545 Number of ways to write n as x^4 + y^2 + z^2 + w^2 with y^2 + 64*z^2 + 1024*y*z a square, where x,y,z,w are nonnegative integers with y &gt; 0.
 * @author Gregory Morse
 */
public class A282545 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A282545() {
    super(1, x -> x * x * x * x, (x, y, z, w) -> y > 0 && Predicates.SQUARE.is(y * y + 64 * z * z + 1024 * y * z));
  }
}
