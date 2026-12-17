package irvine.oeis.a275;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A275301 Number of ordered ways to write n as x^2 + y^2 + z^2 + 2*w^2 with x + 2*y a cube, where x,y,z,w are nonnegative integers.
 * @author Gregory Morse
 */
public class A275301 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A275301() {
    super(0, w -> 2 * w * w, (w, x, y, z) -> Predicates.CUBE.is(x + 2 * y));
  }
}
