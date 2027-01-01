package irvine.oeis.a219;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A219864 Number of ways to write n as p+q with p and 2pq+1 both prime.
 * @author Gregory Morse
 */
public class A219864 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A219864() {
    super(1, k -> Predicates.PRIME.is(k), k -> k > 0);
  }

  @Override
  protected boolean acceptPair(final int x, final int y) {
    return Predicates.PRIME.is(2L * x * y + 1);
  }
}
