package irvine.oeis.a230;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A230225 Primes p such that 2*p+1 and 2*p+3 are not prime.
 * @author Gregory Morse
 */
public class A230225 extends FilterSequence {

  /** Construct the sequence. */
  public A230225() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && !ExactPrimePredicate.is(k.multiply(2).add(1))
      && !ExactPrimePredicate.is(k.multiply(2).add(3)));
  }
}
