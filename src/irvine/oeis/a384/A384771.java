package irvine.oeis.a384;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A384771 Primes p such that p + 8, p + 12, p + 20, p + 24 and p + 32 are also primes.
 * @author Gregory Morse
 */
public class A384771 extends FilterSequence {

  /** Construct the sequence. */
  public A384771() {
    super(1, new AffinePrimeArguments(1, 1, 0, 1, 8, 1, 12, 1, 20, 1, 24, 1, 32), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(8))
      && ExactPrimePredicate.is(k.add(12))
      && ExactPrimePredicate.is(k.add(20))
      && ExactPrimePredicate.is(k.add(24))
      && ExactPrimePredicate.is(k.add(32)));
  }
}
