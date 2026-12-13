package irvine.oeis.a355;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A355577 Primes p such that 5*p+6, 5*p+12, 5*p+18 and 5*p+24 are all primes.
 * @author Gregory Morse
 */
public class A355577 extends FilterSequence {

  /** Construct the sequence. */
  public A355577() {
    super(1, new AffinePrimeArguments(1, 1, 0, 5, 6, 5, 12, 5, 18, 5, 24), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(5).add(6))
      && ExactPrimePredicate.is(k.multiply(5).add(12))
      && ExactPrimePredicate.is(k.multiply(5).add(18))
      && ExactPrimePredicate.is(k.multiply(5).add(24)));
  }
}
