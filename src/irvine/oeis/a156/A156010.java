package irvine.oeis.a156;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A156010 Primes p such that 2*p+3 and 8*p+21 are both prime.
 * @author Gregory Morse
 */
public class A156010 extends FilterSequence {

  /** Construct the sequence. */
  public A156010() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(2).add(3))
      && ExactPrimePredicate.is(k.multiply(8).add(21)));
  }
}
