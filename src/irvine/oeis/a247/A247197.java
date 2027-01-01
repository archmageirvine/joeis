package irvine.oeis.a247;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A247197 Primes p such that 2*p^2 + 3 and 2*p^2 + 5 are also primes.
 * @author Gregory Morse
 */
public class A247197 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A247197() {
    super(1, p -> p.square().multiply2().add(3).isProbablePrime() && p.square().multiply2().add(5).isProbablePrime());
  }
}
