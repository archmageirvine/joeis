package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A237367 Number of ordered ways to write n = k + m with k &gt; 0 and m &gt; 0 such that 2*k - 1, prime(k)^2 - 2 and prime(m)^2 - 2 are all prime.
 * @author Gregory Morse
 */
public class A237367 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A237367() {
    super(1, k -> k > 0 && Predicates.PRIME.is(2L * k - 1) && Functions.PRIME.z(k).square().subtract(2).isProbablePrime(),
      m -> m > 0 && Functions.PRIME.z(m).square().subtract(2).isProbablePrime());
  }
}
