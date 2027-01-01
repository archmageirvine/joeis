package irvine.oeis.a231;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A231326 Primes p such that p - 2*k is also prime, where p is k-th prime.
 * @author Gregory Morse
 */
public class A231326 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A231326() {
    super(1, (k, p) -> p.subtract(2L * k).isProbablePrime());
  }
}
