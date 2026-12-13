package irvine.oeis.a156;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A156012 Primes p such that 2*p+3 and 32*p+93 are both prime.
 * @author Gregory Morse
 */
public class A156012 extends FilterSequence {

  /** Construct the sequence. */
  public A156012() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(2).add(3))
      && ExactPrimePredicate.is(k.multiply(32).add(93)));
  }
}
