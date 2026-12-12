package irvine.oeis.a282;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A282463 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers, x == y (mod 2) and z &lt;= w such that both x and x^2 + 62*x*y + y^2 are squares.
 * @author Gregory Morse
 */
public class A282463 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A282463() {
    super(0, 0, (x, y, z, w) -> z <= w
      && (x - y) % 2 == 0
      && Predicates.SQUARE.is(x)
      && Predicates.SQUARE.is(x * x + 62 * x * y + y * y));
  }
}
