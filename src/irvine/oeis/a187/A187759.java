package irvine.oeis.a187;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A187759 Number of ways to write n=x+y (0&lt;x&lt;y&lt;n) with 6x-1, 6x+1, 6y-1 and 6y+1 all prime.
 * @author Gregory Morse
 */
public class A187759 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A187759() {
    super(1, x -> x > 0 && Predicates.PRIME.is(6L * x - 1) && Predicates.PRIME.is(6L * x + 1));
  }

  @Override
  protected boolean acceptPair(final int k, final int m) {
    return k < m;
  }
}
