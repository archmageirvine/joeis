package irvine.oeis.a246;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A246873 Primes p such that p - 2^2, p - 4^2 and p - 6^2 are all positive primes.
 * @author Gregory Morse
 */
public class A246873 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A246873() {
    super(1, p -> p.subtract(4).isProbablePrime() && p.subtract(16).isProbablePrime() && p.subtract(36).isProbablePrime());
  }
}
