package irvine.oeis.a231;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A231847 Primes p such that p*(p+1)/2 + 1 is a prime.
 * @author Gregory Morse
 */
public class A231847 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A231847() {
    super(1, p -> p.multiply(p.add(1)).divide2().add(1).isProbablePrime());
  }
}
