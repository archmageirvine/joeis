package irvine.oeis.a172;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A172976 Primes p such that 2p - 1 and 6p - 1 are prime.
 * @author Gregory Morse
 */
public class A172976 extends FilterSequence {

  /** Construct the sequence. */
  public A172976() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(2).subtract(1))
      && ExactPrimePredicate.is(k.multiply(6).subtract(1)));
  }
}
