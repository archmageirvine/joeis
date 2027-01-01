package irvine.oeis.a357;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A357218 Primes p such that T(p) - 2 is prime, where T(p) is the triangular number (A000217) with index p.
 * @author Gregory Morse
 */
public class A357218 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A357218() {
    super(1, p -> p.multiply(p.add(1)).divide2().subtract(2).isProbablePrime());
  }
}
