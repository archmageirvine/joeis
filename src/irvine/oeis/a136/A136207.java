package irvine.oeis.a136;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A136207 Primes p such that p-6 or p+6 is prime.
 * @author Gregory Morse
 */
public class A136207 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A136207() {
    super(1, p -> p.subtract(6).isProbablePrime() || p.add(6).isProbablePrime());
  }
}
