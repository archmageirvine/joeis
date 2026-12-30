package irvine.oeis.a256;

import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A256707 Number of unordered ways to write n as the sum of two distinct elements of the set {floor(x/3): 3*x-1 and 3*x+1 are twin primes}.
 * @author Gregory Morse
 */
public class A256707 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A256707() {
    super(1, k -> {
      for (long x = 3L * k; x <= 3L * k + 2; ++x) {
        if (Predicates.PRIME.is(3 * x - 1) && Predicates.PRIME.is(3 * x + 1)) {
          return true;
        }
      }
      return false;
    });
  }

  @Override
  protected boolean acceptPair(final int k, final int m) {
    return k < m;
  }
}
