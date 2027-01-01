package irvine.oeis.a098;

import irvine.oeis.prime.PrimeGapRun;

/**
 * A098059 Primes preceding gaps divisible by 4.
 * @author Gregory Morse
 */
public class A098059 extends PrimeGapRun {

  /** Construct the sequence. */
  public A098059() {
    super(1, 1, 1, d -> d % 4 == 0);
  }
}
