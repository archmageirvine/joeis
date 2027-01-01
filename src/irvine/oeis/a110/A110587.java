package irvine.oeis.a110;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A110587 Primes p such that p^2 = 6*q + 7, where q is prime.
 * @author Gregory Morse
 */
public class A110587 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A110587() {
    super(1, p -> p.isOdd() && p.square().subtract(7).divide(6).isProbablePrime());
  }
}
