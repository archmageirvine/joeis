package irvine.oeis.a176;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.prime.AffinePrimeArguments;

/**
 * A176619 Primes p such that 2p + 3, 4p + 9, 3p + 2 and 9p + 8 are also primes.
 * @author Gregory Morse
 */
public class A176619 extends FilterSequence {

  /** Construct the sequence. */
  public A176619() {
    super(1, new AffinePrimeArguments(1, 1, 0, 2, 3, 4, 9, 3, 2, 9, 8), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(2).add(3))
      && ExactPrimePredicate.is(k.multiply(4).add(9))
      && ExactPrimePredicate.is(k.multiply(3).add(2))
      && ExactPrimePredicate.is(k.multiply(9).add(8)));
  }
}
