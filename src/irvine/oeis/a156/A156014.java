package irvine.oeis.a156;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A156014 Primes p such that 4*p+9, 8*p+21 are both prime.
 * @author Gregory Morse
 */
public class A156014 extends FilterSequence {

  /** Construct the sequence. */
  public A156014() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(4).add(9))
      && ExactPrimePredicate.is(k.multiply(8).add(21)));
  }
}
