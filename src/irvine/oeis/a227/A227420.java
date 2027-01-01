package irvine.oeis.a227;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A227420 Primes p such that p - pi(p) is also prime.
 * @author Gregory Morse
 */
public class A227420 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A227420() {
    super(1, (k, p) -> p.subtract(k.longValue()).isProbablePrime());
  }
}
