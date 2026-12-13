package irvine.oeis.a107;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A107022 Primes p such that 2p+1, 4p+3, 6p+5, 8p+7, 10p+9 are all primes.
 * @author Gregory Morse
 */
public class A107022 extends FilterSequence {

  /** Construct the sequence. */
  public A107022() {
    super(1, new AffinePrimeArguments(1, 1, 0, 2, 1, 4, 3, 6, 5, 8, 7, 10, 9), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(2).add(1))
      && ExactPrimePredicate.is(k.multiply(4).add(3))
      && ExactPrimePredicate.is(k.multiply(6).add(5))
      && ExactPrimePredicate.is(k.multiply(8).add(7))
      && ExactPrimePredicate.is(k.multiply(10).add(9)));
  }
}
