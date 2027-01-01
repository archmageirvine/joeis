package irvine.oeis.a258;

import irvine.oeis.prime.PrimeGapRun;

/**
 * A258578 Primes p such that difference between p and next prime after p is multiple of 6.
 * @author Gregory Morse
 */
public class A258578 extends PrimeGapRun {

  /** Construct the sequence. */
  public A258578() {
    super(1, 1, 1, d -> d % 6 == 0);
  }
}
