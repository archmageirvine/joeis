package irvine.oeis.a220;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A220455 Number of ways to write n=x+y (x&gt;0, y&gt;0) with 3x-2, 3x+2 and 2xy+1 all prime.
 * @author Gregory Morse
 */
public class A220455 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A220455() {
    super(1, k -> Predicates.PRIME.is(3L * k - 2) && Predicates.PRIME.is(3L * k + 2), k -> k > 0);
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return Predicates.PRIME.is(2L * x * y + 1);
  }
}
