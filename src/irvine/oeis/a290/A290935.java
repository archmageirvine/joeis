package irvine.oeis.a290;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A290935 Number of ways to write 2*n+1 as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that p = x^2 + 3*y^2 + 5*z^2 + 7*w^2 and p - 2 are twin prime.
 * @author Gregory Morse
 */
public class A290935 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A290935() {
    super(0, 2, 1, 0, (x, y, z, w) -> Predicates.PRIME.is(x * x + 3 * y * y + 5 * z * z + 7 * w * w)
      && Predicates.PRIME.is(x * x + 3 * y * y + 5 * z * z + 7 * w * w - 2));
  }
}
