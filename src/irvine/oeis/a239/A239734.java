package irvine.oeis.a239;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A239734 Primes p such that 8p+9 and 9p+8 are both prime.
 * @author Gregory Morse
 */
public class A239734 extends FilterSequence {

  /** Construct the sequence. */
  public A239734() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(8).add(9))
      && ExactPrimePredicate.is(k.multiply(9).add(8)));
  }
}
