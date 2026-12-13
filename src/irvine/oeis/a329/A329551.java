package irvine.oeis.a329;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A329551 Primes p such that 4*p+3, 6*p+5 and 8*p+7 are all primes.
 * @author Gregory Morse
 */
public class A329551 extends FilterSequence {

  /** Construct the sequence. */
  public A329551() {
    super(1, new AffinePrimeArguments(1, 1, 0, 4, 3, 6, 5, 8, 7), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(4).add(3))
      && ExactPrimePredicate.is(k.multiply(6).add(5))
      && ExactPrimePredicate.is(k.multiply(8).add(7)));
  }
}
