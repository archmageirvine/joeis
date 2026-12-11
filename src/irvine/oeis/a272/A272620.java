package irvine.oeis.a272;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A272620 Number of ordered ways to write n as w^2 + x^2 + y^2 + z^2 with w + x + y - z a square, where w is an integer and x,y,z are nonnegative integers with |w| &lt;= x &gt;= y &lt;= z &lt; x + y.
 * @author Gregory Morse
 */
public class A272620 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A272620() {
    super(1, SIGNED_W, (x, y, z, w) -> Math.abs(w) <= x
      && x >= y
      && y <= z
      && z < x + y
      && Predicates.SQUARE.is(w + x + y - z));
  }
}
