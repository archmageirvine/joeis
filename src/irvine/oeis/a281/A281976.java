package irvine.oeis.a281;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A281976 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers and z &lt;= w such that both x and x + 24*y are squares.
 * @author Gregory Morse
 */
public class A281976 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A281976() {
    super(0, 0, (x, y, z, w) -> z <= w
      && Predicates.SQUARE.is(x)
      && Predicates.SQUARE.is(x + 24 * y));
  }
}
