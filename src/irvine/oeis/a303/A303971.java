package irvine.oeis.a303;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A303971 Primes p such that 2*p + 1 and (5*p^2 + 4*p + 1)/2 are prime.
 * @author Gregory Morse
 */
public class A303971 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A303971() {
    super(1, p -> p.isOdd() && p.multiply2().add(1).isProbablePrime()
      && p.multiply(p.multiply(5).add(4)).add(1).divide2().isProbablePrime());
  }
}
