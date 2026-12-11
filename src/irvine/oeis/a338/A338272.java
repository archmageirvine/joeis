package irvine.oeis.a338;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A338272 Number of ways to write 4*n + 1 as x^2 + y^2 + z^2 + w^2 (0 &lt;= x &lt;= y and 0 &lt;= z &lt;= w) such that x*y + 32*z*w is a square.
 * @author Gregory Morse
 */
public class A338272 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A338272() {
    super(0, 4, 1, 0, (x, y, z, w) -> x <= y
      && z <= w
      && Predicates.SQUARE.is(x * y + 32 * z * w));
  }
}
