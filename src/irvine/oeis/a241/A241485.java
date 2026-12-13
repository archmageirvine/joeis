package irvine.oeis.a241;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A241485 Primes p such that p+2, p+222 and p+2222 are also prime.
 * @author Gregory Morse
 */
public class A241485 extends FilterSequence {

  /** Construct the sequence. */
  public A241485() {
    super(1, new AffinePrimeArguments(1, 1, 0, 1, 2, 1, 222, 1, 2222), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(2))
      && ExactPrimePredicate.is(k.add(222))
      && ExactPrimePredicate.is(k.add(2222)));
  }
}
