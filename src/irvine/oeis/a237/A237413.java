package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A237413 Number of ways to write n = k + m with k &gt; 0 and m &gt; 0 such that p(k)^2 - 2, p(m)^2 - 2 and p(p(m))^2 - 2 are all prime, where p(j) denotes the j-th prime.
 * @author Gregory Morse
 */
public class A237413 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A237413() {
    super(1, k -> k > 0 && Functions.PRIME.z(k).square().subtract(2).isProbablePrime(),
      m -> m > 0 && Functions.PRIME.z(m).square().subtract(2).isProbablePrime() && Functions.PRIME.z(Functions.PRIME.l(m)).square().subtract(2).isProbablePrime());
  }
}
