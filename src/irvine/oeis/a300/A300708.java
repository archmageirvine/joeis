package irvine.oeis.a300;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A300708 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers and z &lt;= w such that x or y is a square and x - y is also a square.
 * @author Gregory Morse
 */
public class A300708 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A300708() {
    super(0, 0, (x, y, z, w) -> z <= w
      && (Predicates.SQUARE.is(x) || Predicates.SQUARE.is(y))
      && Predicates.SQUARE.is(x - y));
  }
}
