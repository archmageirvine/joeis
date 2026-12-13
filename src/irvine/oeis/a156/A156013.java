package irvine.oeis.a156;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A156013 Primes p such that 2*p+3, 64*p+189 are both prime.
 * @author Gregory Morse
 */
public class A156013 extends FilterSequence {

  /** Construct the sequence. */
  public A156013() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(2).add(3))
      && ExactPrimePredicate.is(k.multiply(64).add(189)));
  }
}
