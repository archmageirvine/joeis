package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A239430 Number of ways to write n = k + m with k &gt; 0 and m &gt; 0 such that pi(2*k) - pi(k) is prime and pi(2*m) - pi(m) is a square, where pi(x) denotes the number of primes not exceeding x.
 * @author Gregory Morse
 */
public class A239430 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A239430() {
    super(1, k -> k > 0 && Predicates.PRIME.is(Functions.PRIME_PI.l(2L * k) - Functions.PRIME_PI.l(k)),
      k -> k > 0 && Predicates.SQUARE.is(Functions.PRIME_PI.l(2L * k) - Functions.PRIME_PI.l(k)));
  }
}
