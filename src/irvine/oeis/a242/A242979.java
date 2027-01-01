package irvine.oeis.a242;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A242979 Primes p such that p^3-2 and p^2-2 are both primes.
 * @author Gregory Morse
 */
public class A242979 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A242979() {
    super(1, p -> p.square().subtract(2).isProbablePrime() && p.pow(3).subtract(2).isProbablePrime());
  }
}
