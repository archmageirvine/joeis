package irvine.oeis.a307;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A307390 Primes p such that 2*p-1 is not prime.
 * @author Gregory Morse
 */
public class A307390 extends FilterSequence {

  /** Construct the sequence. */
  public A307390() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && !ExactPrimePredicate.is(k.multiply(2).subtract(1)));
  }
}
