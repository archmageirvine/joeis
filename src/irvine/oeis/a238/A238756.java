package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A238756 Number of ordered ways to write n = k + m (k &gt; 0 and m &gt; 0) such that 2*k + 1, prime(prime(k)) - prime(k) + 1 and prime(prime(m)) - prime(m) + 1 are all prime.
 * @author Gregory Morse
 */
public class A238756 extends RestrictedPairSumSequence {

  static boolean isPrimeGapPlusOne(final long k) {
    final long p = Functions.PRIME.l(k);
    return Predicates.PRIME.is(Functions.PRIME.l(p) - p + 1);
  }

  /** Construct the sequence. */
  public A238756() {
    super(1, k -> k > 0 && Predicates.PRIME.is(2L * k + 1) && isPrimeGapPlusOne(k),
      m -> m > 0 && isPrimeGapPlusOne(m));
  }
}
