package irvine.oeis.a275;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedThreeSquares;

/**
 * A275298 Number of ordered ways to write n as w^3 + x^2 + y^2 + z^2 with x - w a square, where x,y,z,w are nonnegative integers with y &lt;= z &gt; w.
 * @author Gregory Morse
 */
public class A275298 extends RestrictedThreeSquares {

  /** Construct the sequence. */
  public A275298() {
    super(1, w -> w * w * w, (w, x, y, z) -> y <= z && z > w && x >= w && Predicates.SQUARE.is(x - w));
  }
}
