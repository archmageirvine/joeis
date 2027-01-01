package irvine.oeis.a275;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A275297 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^3 with x + 2*y a square, where x,y,z,w are nonnegative integers with z &gt;= w.
 * @author Gregory Morse
 */
public class A275297 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A275297() {
    super(0, w -> w * w * w, (w, x, y, z) -> z >= w && Predicates.SQUARE.is(x + 2 * y));
  }
}
