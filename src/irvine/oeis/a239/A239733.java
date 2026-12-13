package irvine.oeis.a239;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A239733 Primes p such that 4p+9 and 9p+4 are both prime.
 * @author Gregory Morse
 */
public class A239733 extends FilterSequence {

  /** Construct the sequence. */
  public A239733() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(4).add(9))
      && ExactPrimePredicate.is(k.multiply(9).add(4)));
  }
}
