package irvine.oeis.a333;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A333803 Primes p such that 2*p+1 and 4*p^2+1 are also prime.
 * @author Gregory Morse
 */
public class A333803 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A333803() {
    super(1, p -> p.multiply2().add(1).isProbablePrime() && p.multiply2().square().add(1).isProbablePrime());
  }
}
