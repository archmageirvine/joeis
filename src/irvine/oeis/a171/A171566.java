package irvine.oeis.a171;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A171566 Primes p such that 2*p-3 and 2*(2*p-3)-3 are primes (First member of a primes in a 2*p-3 double progression).
 * @author Gregory Morse
 */
public class A171566 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A171566() {
    super(1, p -> p.multiply2().subtract(3).isProbablePrime() && p.multiply(4).subtract(9).isProbablePrime());
  }
}
