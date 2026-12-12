package irvine.oeis.a338;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A338162 Number of ways to write 4*n + 1 as x^2 + y^2 + z^2 + w^2 with x^2 + 7*y^2 = 2^k for some k = 0,1,2,..., where x, y, z, w are nonnegative integers with z &lt;= w.
 * @author Gregory Morse
 */
public class A338162 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A338162() {
    super(0, 4, 1, 0, (x, y, z, w) -> z <= w
      && Predicates.POWER_OF_TWO.is(x * x + 7 * y * y));
  }
}
