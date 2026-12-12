package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A300139 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with 4*x - 3*y a square, where x,y,z,w are nonnegative integers with z &lt;= w such that 10*x or y is a square.
 * @author Gregory Morse
 */
public class A300139 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A300139() {
    super(0, 0, (x, y, z, w) -> z <= w
      && Predicates.SQUARE.is(4 * x - 3 * y)
      && (Predicates.SQUARE.is(10 * x) || Predicates.SQUARE.is(y)));
  }
}
