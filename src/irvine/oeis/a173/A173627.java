package irvine.oeis.a173;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A173627 Primes p such that p^2 + 6, p^2 + 12 and p^2 + 18 are all prime.
 * @author Gregory Morse
 */
public class A173627 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A173627() {
    super(1, p -> p.square().add(6).isProbablePrime() && p.square().add(12).isProbablePrime() && p.square().add(18).isProbablePrime());
  }
}
