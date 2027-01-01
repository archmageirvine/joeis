package irvine.oeis.a094;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A094517 Primes p such that 6p+11 is not a prime.
 * @author Gregory Morse
 */
public class A094517 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A094517() {
    super(1, p -> !p.multiply(6).add(11).isProbablePrime());
  }
}
