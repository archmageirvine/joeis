package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A300666 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with nonnegative integers x,y,z,w and z &lt;= w such that x or 2*y is a square and x + 3*y is also a square.
 * @author Gregory Morse
 */
public class A300666 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A300666() {
    super(0, 0, (x, y, z, w) -> z <= w
      && (Predicates.SQUARE.is(x) || Predicates.SQUARE.is(2 * y))
      && Predicates.SQUARE.is(x + 3 * y));
  }
}
