package irvine.oeis.a261;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A261876 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with (5*x^2+7*y^2+9*z^2)*y*z a square, where x,y,z,w are nonnegative integers with z &gt; 0.
 * @author Gregory Morse
 */
public class A261876 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A261876() {
    super(1, x -> x * x, (x, y, z, w) -> z > 0 && Predicates.SQUARE.is(Math.multiplyExact(5 * x * x + 7 * y * y + 9 * z * z, y * z)));
  }
}
