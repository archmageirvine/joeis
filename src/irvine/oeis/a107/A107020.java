package irvine.oeis.a107;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A107020 Primes p such that 2p+1, 4p+3, 6p+5 are all primes.
 * @author Gregory Morse
 */
public class A107020 extends FilterSequence {

  /** Construct the sequence. */
  public A107020() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(2).add(1))
      && ExactPrimePredicate.is(k.multiply(4).add(3))
      && ExactPrimePredicate.is(k.multiply(6).add(5)));
  }
}
