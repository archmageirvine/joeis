package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A237253 Number of ordered ways to write n = k + m with k &gt; 0 and m &gt; 0 such that phi(k) - 1, phi(k) + 1 and prime(prime(prime(m))) - 2 are all prime, where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A237253 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A237253() {
    super(1, k -> k > 0 && Predicates.PRIME.is(Functions.PHI.l(k) - 1) && Predicates.PRIME.is(Functions.PHI.l(k) + 1),
      m -> m > 0 && Predicates.PRIME.is(Functions.PRIME.l(Functions.PRIME.l(Functions.PRIME.l(m))) - 2));
  }
}
