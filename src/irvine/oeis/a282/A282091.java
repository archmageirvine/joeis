package irvine.oeis.a282;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A282091 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x + y - z a cube of an integer, where x,y,z,w are nonnegative integers with x &gt;= y &lt;= z and x == y (mod 2).
 * @author Gregory Morse
 */
public class A282091 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A282091() {
    super(0, 0, (x, y, z, w) -> x >= y
      && y <= z
      && (x - y) % 2 == 0
      && Predicates.CUBE.is(Math.abs(x + y - z)));
  }
}
