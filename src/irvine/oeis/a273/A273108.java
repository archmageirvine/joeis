package irvine.oeis.a273;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A273108 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with (x + y)^2 + (4z)^2 a square, where x,y,z,w are nonnegative integers with x &lt;= y &gt; z.
 * @author Gregory Morse
 */
public class A273108 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A273108() {
    super(1, 0, (x, y, z, w) -> x <= y
      && y > z
      && Predicates.SQUARE.is((x + y) * (x + y) + 16 * z * z));
  }
}
