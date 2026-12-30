package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A239428 Number of ordered ways to write n = k + m with 0 &lt; k &lt;= m such that pi(2*k) - pi(k) and pi(2*m) - pi(m) are both prime, where pi(x) denotes the number of primes not exceeding x.
 * @author Gregory Morse
 */
public class A239428 extends RestrictedPairSumSequence {

  /** Construct the sequence. */
  public A239428() {
    super(1, k -> k > 0 && Predicates.PRIME.is(Functions.PRIME_PI.l(2L * k) - Functions.PRIME_PI.l(k)));
  }
}
