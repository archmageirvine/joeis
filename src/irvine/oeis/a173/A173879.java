package irvine.oeis.a173;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A173879 Primes p such that 3*p+4, 5*p+6 and 7*p+8 are also prime.
 * @author Gregory Morse
 */
public class A173879 extends FilterSequence {

  /** Construct the sequence. */
  public A173879() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(3).add(4))
      && ExactPrimePredicate.is(k.multiply(5).add(6))
      && ExactPrimePredicate.is(k.multiply(7).add(8)));
  }
}
