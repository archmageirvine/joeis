package irvine.oeis.a273;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A273110 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with (x+4*y+4*z)^2 + (9*x+3*y+3*z)^2 a square, where x,y,z,w are nonnegative integers with y &gt; 0 and y &gt;= z &lt;= w.
 * @author Gregory Morse
 */
public class A273110 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A273110() {
    super(1, 0, (x, y, z, w) -> y > 0
      && y >= z
      && z <= w
      && Predicates.SQUARE.is((x + 4 * y + 4 * z) * (x + 4 * y + 4 * z) + (9 * x + 3 * y + 3 * z) * (9 * x + 3 * y + 3 * z)));
  }
}
