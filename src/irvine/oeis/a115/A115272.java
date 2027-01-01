package irvine.oeis.a115;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A115272 Primes p such that p + 2, 18*p^2 + 1, and 18*(p+2)^2 + 1 are all primes.
 * @author Gregory Morse
 */
public class A115272 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A115272() {
    super(1, p -> p.add(2).isProbablePrime()
      && p.square().multiply(18).add(1).isProbablePrime() && p.add(2).square().multiply(18).add(1).isProbablePrime());
  }
}
