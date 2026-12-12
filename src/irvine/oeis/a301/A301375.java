package irvine.oeis.a301;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A301375 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z nonnegative integers and w a positive integer such that x*(y+3*z) is a cube or half a cube and y &lt;= z &lt;= w if x = 0.
 * @author Gregory Morse
 */
public class A301375 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A301375() {
    super(1, 0, (x, y, z, w) -> (x != 0 || (y <= z && z <= w))
      && w > 0
      && (Predicates.CUBE.is(x * (y + 3 * z)) || Predicates.CUBE.is(2 * x * (y + 3 * z))));
  }
}
