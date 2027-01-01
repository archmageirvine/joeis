package irvine.oeis.a231;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A231383 Primes p such that p + 3*k is also prime, where p is k-th prime.
 * @author Gregory Morse
 */
public class A231383 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A231383() {
    super(1, (k, p) -> p.add(3L * k).isProbablePrime());
  }
}
