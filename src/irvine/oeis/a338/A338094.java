package irvine.oeis.a338;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A338094 Number of ways to write 2*n + 1 as x^2 + y^2 + z^2 + w^2 with x + y a positive power of two, where x, y, z, w are nonnegative integers with x &lt;= y and z &lt;= w.
 * @author Gregory Morse
 */
public class A338094 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A338094() {
    super(1, 2, 1, 0, (x, y, z, w) -> x <= y
      && z <= w
      && x + y > 1
      && Predicates.POWER_OF_TWO.is(x + y));
  }
}
