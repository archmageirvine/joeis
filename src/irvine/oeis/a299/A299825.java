package irvine.oeis.a299;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A299825 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that x &lt;= y, x == y (mod 2), and |x+y-z| is a power of 4 (including 4^0 = 1).
 * @author Gregory Morse
 */
public class A299825 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A299825() {
    super(1, 0, (x, y, z, w) -> x <= y
      && (x - y) % 2 == 0
      && Predicates.BASE_POWER.is(4, Math.abs(x + y - z)));
  }
}
