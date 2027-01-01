package irvine.oeis.a154;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A154427 Primes p such that p^2 + (p+1)/2 is also prime.
 * @author Gregory Morse
 */
public class A154427 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A154427() {
    super(1, p -> p.isOdd() && p.square().add(p.add(1).divide2()).isProbablePrime());
  }
}
