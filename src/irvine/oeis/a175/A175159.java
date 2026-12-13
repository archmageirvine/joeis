package irvine.oeis.a175;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A175159 Primes p such that 2*p+3, 4*p+9 and 16*p+45 are also prime.
 * @author Gregory Morse
 */
public class A175159 extends FilterSequence {

  /** Construct the sequence. */
  public A175159() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(2).add(3))
      && ExactPrimePredicate.is(k.multiply(4).add(9))
      && ExactPrimePredicate.is(k.multiply(16).add(45)));
  }
}
