package irvine.oeis.a256;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A256555 Number of ways to write n as the sum of two (unordered) distinct elements of the set {floor(p/3): p is prime}.
 * @author Gregory Morse
 */
public class A256555 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A256555() {
    super(1, k -> Predicates.PRIME.is(3L * k) || Predicates.PRIME.is(3L * k + 1) || Predicates.PRIME.is(3L * k + 2));
  }

  @Override
  protected boolean acceptPair(final int k, final int m) {
    return k < m;
  }
}
