package irvine.oeis.a301;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A301303 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x &gt;= y &gt;= 0 &lt;= z &lt;= w such that x^2 + 23*y^2 = 2^k*m^3 for some k = 0,1,2 and m = 1,2,3,....
 * @author Gregory Morse
 */
public class A301303 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A301303() {
    super(1, 0, (x, y, z, w) -> x >= y
      && z <= w
      && x > 0
      && (Predicates.CUBE.is(x * x + 23 * y * y) || ((x * x + 23 * y * y) % 2 == 0
      && Predicates.CUBE.is((x * x + 23 * y * y) / 2)) || ((x * x + 23 * y * y) % 4 == 0
      && Predicates.CUBE.is((x * x + 23 * y * y) / 4))));
  }
}
