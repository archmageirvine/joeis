package irvine.oeis.a176;

import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A176838 Primes p such that p^3 = q//3 for a prime q, where "//" denotes concatenation.
 * @author Gregory Morse
 */
public class A176838 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A176838() {
    super(1, p -> p.mod(10) == 7 && p.pow(3).divide(10).isProbablePrime());
  }
}
