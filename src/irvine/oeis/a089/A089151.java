package irvine.oeis.a089;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A089151 Primes p such that 6*p - 7 and 6*p - 5 are twin primes.
 * @author Gregory Morse
 */
public class A089151 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A089151() {
    super(1, p -> p.multiply(6).subtract(7).isProbablePrime() && p.multiply(6).subtract(5).isProbablePrime());
  }
}
