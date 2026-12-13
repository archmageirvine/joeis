package irvine.oeis.a174;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A174241 Primes p such that 2*p-3 and 4*p-5 are also prime.
 * @author Gregory Morse
 */
public class A174241 extends FilterSequence {

  /** Construct the sequence. */
  public A174241() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(2).subtract(3))
      && ExactPrimePredicate.is(k.multiply(4).subtract(5)));
  }
}
