package irvine.oeis.a220;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A220431 Number of ways to write n=x+y (x&gt;0, y&gt;0) with 3x-1, 3x+1 and xy-1 all prime.
 * @author Gregory Morse
 */
public class A220431 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A220431() {
    super(1, k -> Predicates.PRIME.is(3L * k - 1) && Predicates.PRIME.is(3L * k + 1), k -> k > 0);
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return Predicates.PRIME.is((long) x * y - 1);
  }
}
