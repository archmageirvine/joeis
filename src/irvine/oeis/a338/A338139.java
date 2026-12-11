package irvine.oeis.a338;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A338139 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x^2 + 26*y^2 - 11*x*y a power of two (including 2^0 = 1), where x, y, z, w are nonnegative integers with z &lt;= w.
 * @author Gregory Morse
 */
public class A338139 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A338139() {
    super(1, 0, (x, y, z, w) -> z <= w
      && Predicates.POWER_OF_TWO.is(x * x + 26 * y * y - 11 * x * y));
  }
}
