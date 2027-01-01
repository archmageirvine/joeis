package irvine.oeis.a108;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A108013 Primes p such that p + 2 and p*(p + 2) + 2 are primes.
 * @author Gregory Morse
 */
public class A108013 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A108013() {
    super(1, p -> p.add(2).isProbablePrime() && p.multiply(p.add(2)).add(2).isProbablePrime());
  }
}
