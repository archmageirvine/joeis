package irvine.oeis.a178;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A178068 Primes p such that 2p+1, 3p+2 and 5p-2 are also primes.
 * @author Gregory Morse
 */
public class A178068 extends FilterSequence {

  /** Construct the sequence. */
  public A178068() {
    super(1, new AffinePrimeArguments(1, 1, 0, 2, 1, 3, 2, 5, -2), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(2).add(1))
      && ExactPrimePredicate.is(k.multiply(3).add(2))
      && ExactPrimePredicate.is(k.multiply(5).subtract(2)));
  }
}
