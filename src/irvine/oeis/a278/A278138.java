package irvine.oeis.a278;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A278138 Primes p such that p+2, 3*p+2 and 3*p+8 are also primes.
 * @author Gregory Morse
 */
public class A278138 extends FilterSequence {

  /** Construct the sequence. */
  public A278138() {
    super(1, new AffinePrimeArguments(1, 1, 0, 1, 2, 3, 2, 3, 8), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(2))
      && ExactPrimePredicate.is(k.multiply(3).add(2))
      && ExactPrimePredicate.is(k.multiply(3).add(8)));
  }
}
