package irvine.oeis.a156;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A156011 Primes p such that 2*p+3 and 16*p+45 are both prime.
 * @author Gregory Morse
 */
public class A156011 extends FilterSequence {

  /** Construct the sequence. */
  public A156011() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(2).add(3))
      && ExactPrimePredicate.is(k.multiply(16).add(45)));
  }
}
