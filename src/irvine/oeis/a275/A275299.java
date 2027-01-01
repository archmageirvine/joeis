package irvine.oeis.a275;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A275299 Number of ordered ways to write n as x^3 + y^2 + z^2 + w^2 with x + y - z a square, where x,y,z,w are nonnegative integers with y &lt;= z.
 * @author Gregory Morse
 */
public class A275299 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A275299() {
    super(0, x -> x * x * x, (x, y, z, w) -> y <= z && x + y >= z && Predicates.SQUARE.is(x + y - z));
  }
}
