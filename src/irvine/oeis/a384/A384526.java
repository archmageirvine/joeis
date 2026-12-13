package irvine.oeis.a384;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A384526 Primes p such that p + 6, p + 14 and p + 20 are also primes.
 * @author Gregory Morse
 */
public class A384526 extends FilterSequence {

  /** Construct the sequence. */
  public A384526() {
    super(1, new AffinePrimeArguments(1, 1, 0, 1, 6, 1, 14, 1, 20), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(6))
      && ExactPrimePredicate.is(k.add(14))
      && ExactPrimePredicate.is(k.add(20)));
  }
}
