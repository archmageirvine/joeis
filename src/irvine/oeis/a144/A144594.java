package irvine.oeis.a144;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A144594 Primes p such that p, p+4, p+10, p+22, p+24, p+42 are all primes.
 * @author Gregory Morse
 */
public class A144594 extends FilterSequence {

  /** Construct the sequence. */
  public A144594() {
    super(1, new AffinePrimeArguments(1, 1, 0, 1, 4, 1, 10, 1, 22, 1, 24, 1, 42), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(4))
      && ExactPrimePredicate.is(k.add(10))
      && ExactPrimePredicate.is(k.add(22))
      && ExactPrimePredicate.is(k.add(24))
      && ExactPrimePredicate.is(k.add(42)));
  }
}
