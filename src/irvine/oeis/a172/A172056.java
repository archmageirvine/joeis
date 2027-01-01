package irvine.oeis.a172;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A172056 Primes p such that 2*p+-1 and 2*p+-3 are all composites.
 * @author Gregory Morse
 */
public class A172056 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A172056() {
    super(1, p -> p.isOdd() && !p.multiply2().subtract(3).isProbablePrime() && !p.multiply2().subtract(1).isProbablePrime()
      && !p.multiply2().add(1).isProbablePrime() && !p.multiply2().add(3).isProbablePrime());
  }
}
