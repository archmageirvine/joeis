package irvine.oeis.a239;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A239732 Primes p such that 2p+9 and 9p+2 are both prime.
 * @author Gregory Morse
 */
public class A239732 extends FilterSequence {

  /** Construct the sequence. */
  public A239732() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(2).add(9))
      && ExactPrimePredicate.is(k.multiply(9).add(2)));
  }
}
