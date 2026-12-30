package irvine.oeis.a239;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.transform.AffineSubsequence;
import irvine.oeis.transform.RestrictedPairSumSequence;

/**
 * A239617 Number of ways to write 2*n = p + q with p, q and pi(2*p) - pi(p) all prime, where pi(x) denotes the number of primes not exceeding x.
 * @author Gregory Morse
 */
public class A239617 extends AffineSubsequence {

  /** Construct the sequence. */
  public A239617() {
    super(1, new RestrictedPairSumSequence(1,
      p -> Predicates.PRIME.is(p) && Predicates.PRIME.is(Functions.PRIME_PI.l(2L * p) - Functions.PRIME_PI.l(p)),
      q -> Predicates.PRIME.is(q)), 2, 0);
  }
}
