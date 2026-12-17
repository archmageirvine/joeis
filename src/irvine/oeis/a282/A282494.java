package irvine.oeis.a282;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A282494 Number of ways to write n as x^4 + y^2 + z^2 + w^2 with y*(y+240*z) a positive square, where x,y,z,w are nonnegative integers.
 * @author Gregory Morse
 */
public class A282494 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A282494() {
    super(1, x -> x * x * x * x, (x, y, z, w) -> y > 0 && Predicates.SQUARE.is(y * (y + 240 * z)));
  }
}
