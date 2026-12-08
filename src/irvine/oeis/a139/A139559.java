package irvine.oeis.a139;

import irvine.oeis.prime.PrimeSubsequence;

/**
 * A139559 Primes in A139252 (related to the toothpick structure).
 * @author Gregory Morse
 */
public class A139559 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A139559() {
    super(new A139252());
  }
}
