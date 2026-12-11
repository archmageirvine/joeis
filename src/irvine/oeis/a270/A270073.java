package irvine.oeis.a270;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A270073 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with x*y + 2*z*w a square, where x,y,z are nonnegative integers and w is an integer with x &lt;= y and z &gt;= |w|.
 * @author Gregory Morse
 */
public class A270073 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A270073() {
    super(0, SIGNED_W, (x, y, z, w) -> x <= y
      && z >= Math.abs(w)
      && Predicates.SQUARE.is(x * y + 2 * z * w));
  }
}
