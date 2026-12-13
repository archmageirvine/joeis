package irvine.oeis.a206;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A206024 Numbers k such that 6k+1, 12k+1, 18k+1 and 36k+1 are all primes.
 * @author Gregory Morse
 */
public class A206024 extends FilterSequence {

  /** Construct the sequence. */
  public A206024() {
    super(1, new AffinePrimeArguments(0, 6, 1, 12, 1, 18, 1, 36, 1), k -> ExactPrimePredicate.is(k.multiply(6).add(1))
      && ExactPrimePredicate.is(k.multiply(12).add(1))
      && ExactPrimePredicate.is(k.multiply(18).add(1))
      && ExactPrimePredicate.is(k.multiply(36).add(1)));
  }
}
