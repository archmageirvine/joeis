package irvine.oeis.a236;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A236042 Primes p such that 100*p+1, 100*p+3, 100*p+7, and 100*p+9 are all prime.
 * @author Gregory Morse
 */
public class A236042 extends FilterSequence {

  /** Construct the sequence. */
  public A236042() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(100).add(1))
      && ExactPrimePredicate.is(k.multiply(100).add(3))
      && ExactPrimePredicate.is(k.multiply(100).add(7))
      && ExactPrimePredicate.is(k.multiply(100).add(9)));
  }
}
