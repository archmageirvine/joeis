package irvine.oeis.a352;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A352170 Primes p such that p+4, 3*p+4 and 3*p+8 are also prime.
 * @author Gregory Morse
 */
public class A352170 extends FilterSequence {

  /** Construct the sequence. */
  public A352170() {
    super(1, new AffinePrimeArguments(1, 1, 0, 1, 4, 3, 4, 3, 8), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(4))
      && ExactPrimePredicate.is(k.multiply(3).add(4))
      && ExactPrimePredicate.is(k.multiply(3).add(8)));
  }
}
