package irvine.oeis.a098;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A098717 Primes p such that 2*p+1 and ((2*p+1)^2 + 1)/2 = p^2 + (p+1)^2 are primes.
 * @author Gregory Morse
 */
public class A098717 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A098717() {
    super(1, p -> p.multiply2().add(1).isProbablePrime() && p.square().add(p.add(1).square()).isProbablePrime());
  }
}
