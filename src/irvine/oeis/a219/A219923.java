package irvine.oeis.a219;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A219923 Number of ways to write n=x+y (x&gt;0, y&gt;0) with x-1, x+1 and 2*x*y+1 all prime.
 * @author Gregory Morse
 */
public class A219923 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A219923() {
    super(1, k -> k >= 4 && Predicates.PRIME.is(k - 1) && Predicates.PRIME.is(k + 1L), k -> k > 0);
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return Predicates.PRIME.is(2L * x * y + 1);
  }
}
