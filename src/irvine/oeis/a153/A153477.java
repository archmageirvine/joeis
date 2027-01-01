package irvine.oeis.a153;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A153477 Primes p such that 2p+1 and 2p^2+4p+1 are also prime.
 * @author Gregory Morse
 */
public class A153477 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A153477() {
    super(1, p -> p.multiply2().add(1).isProbablePrime() && p.add(1).square().multiply2().subtract(1).isProbablePrime());
  }
}
