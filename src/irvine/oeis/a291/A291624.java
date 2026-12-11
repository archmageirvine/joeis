package irvine.oeis.a291;

import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFourSquareSequence;

/**
 * A291624 Number of ways to write n as x^2 + y^2 + z^2 + w^2 with x,y,z,w nonnegative integers such that p = x + 2*y + 5*z, p - 2 and p + 4 are all prime.
 * @author Gregory Morse
 */
public class A291624 extends RestrictedFourSquareSequence {

  /** Construct the sequence. */
  public A291624() {
    super(1, 0, (x, y, z, w) -> Predicates.PRIME.is(x + 2 * y + 5 * z)
      && Predicates.PRIME.is(x + 2 * y + 5 * z - 2)
      && Predicates.PRIME.is(x + 2 * y + 5 * z + 4));
  }
}
