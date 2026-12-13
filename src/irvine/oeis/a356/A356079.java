package irvine.oeis.a356;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A356079 Primes p such that p+6, p-6, 2*p+3 and 2*p-3 are prime.
 * @author Gregory Morse
 */
public class A356079 extends FilterSequence {

  /** Construct the sequence. */
  public A356079() {
    super(1, new AffinePrimeArguments(1, 1, 0, 1, 6, 1, -6, 2, 3, 2, -3), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(6))
      && ExactPrimePredicate.is(k.subtract(6))
      && ExactPrimePredicate.is(k.multiply(2).add(3))
      && ExactPrimePredicate.is(k.multiply(2).subtract(3)));
  }
}
