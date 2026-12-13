package irvine.oeis.a173;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A173880 Primes p such that 5*p+2, 7*p+4 and 11*p+6 are also prime.
 * @author Gregory Morse
 */
public class A173880 extends FilterSequence {

  /** Construct the sequence. */
  public A173880() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(5).add(2))
      && ExactPrimePredicate.is(k.multiply(7).add(4))
      && ExactPrimePredicate.is(k.multiply(11).add(6)));
  }
}
