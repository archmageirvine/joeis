package irvine.oeis.a272;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A272977 Number of ordered ways to write n as x^2 + y^2 + z^2 + w^2 with 3*x^2*y + z^2*w a square, where w is a nonzero integer and x,y,z are nonnegative integers with x &gt;= z.
 * @author Gregory Morse
 */
public class A272977 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A272977() {
    super(1, SIGNED_W, (x, y, z, w) -> w != 0
      && x >= z
      && Predicates.SQUARE.is(3 * x * x * y + z * z * w));
  }
}
