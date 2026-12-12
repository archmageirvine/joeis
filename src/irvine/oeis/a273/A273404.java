package irvine.oeis.a273;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A273404 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with x + 24*y a square, where x,y,z,w are nonnegative integers with z &lt;= w.
 * @author Gregory Morse
 */
public class A273404 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A273404() {
    super(0, 0, (x, y, z, w) -> z <= w
      && Predicates.SQUARE.is(x + 24 * y));
  }
}
