package irvine.oeis.a384;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A384298 Primes p such that p + 4, p + 12 and p + 16 are also primes.
 * @author Gregory Morse
 */
public class A384298 extends FilterSequence {

  /** Construct the sequence. */
  public A384298() {
    super(1, new AffinePrimeArguments(1, 1, 0, 1, 4, 1, 12, 1, 16), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(4))
      && ExactPrimePredicate.is(k.add(12))
      && ExactPrimePredicate.is(k.add(16)));
  }
}
