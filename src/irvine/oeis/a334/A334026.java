package irvine.oeis.a334;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A334026 Primes p such that 2*p and 4*p are 1 away from a prime.
 * @author Gregory Morse
 */
public class A334026 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A334026() {
    super(1, p -> (p.multiply2().subtract(1).isProbablePrime() || p.multiply2().add(1).isProbablePrime())
      && (p.multiply(4).subtract(1).isProbablePrime() || p.multiply(4).add(1).isProbablePrime()));
  }
}
