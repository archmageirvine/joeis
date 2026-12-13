package irvine.oeis.a243;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A243408 Primes p such that 10*p-1, 10*p-3, 10*p-7 and 10*p-9 are all prime.
 * @author Gregory Morse
 */
public class A243408 extends FilterSequence {

  /** Construct the sequence. */
  public A243408() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(10).subtract(1))
      && ExactPrimePredicate.is(k.multiply(10).subtract(3))
      && ExactPrimePredicate.is(k.multiply(10).subtract(7))
      && ExactPrimePredicate.is(k.multiply(10).subtract(9)));
  }
}
