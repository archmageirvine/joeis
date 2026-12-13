package irvine.oeis.a157;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A157042 Primes p such that 6p-7, 6p-5, 6p-1 are all prime.
 * @author Gregory Morse
 */
public class A157042 extends FilterSequence {

  /** Construct the sequence. */
  public A157042() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(6).subtract(7))
      && ExactPrimePredicate.is(k.multiply(6).subtract(5))
      && ExactPrimePredicate.is(k.multiply(6).subtract(1)));
  }
}
