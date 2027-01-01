package irvine.oeis.a231;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A231432 Primes p such that abs(p - 3*k) is also prime, where p is the k-th prime.
 * @author Gregory Morse
 */
public class A231432 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A231432() {
    super(1, (k, p) -> p.subtract(3L * k).abs().isProbablePrime());
  }
}
