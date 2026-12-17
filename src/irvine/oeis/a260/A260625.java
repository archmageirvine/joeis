package irvine.oeis.a260;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A260625 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with (x+3*y+13*z)*x*y*z a square, where x is a positive integer, and y,z,w are nonnegative integers with y &gt;= z.
 * @author Gregory Morse
 */
public class A260625 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A260625() {
    super(1, x -> x * x, (x, y, z, w) -> x > 0 && y >= z && Predicates.SQUARE.is(Math.multiplyExact(x + 3 * y + 13 * z, x * y * z)));
  }
}
