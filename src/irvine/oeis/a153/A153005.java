package irvine.oeis.a153;

import irvine.oeis.prime.PrimeSubsequence;

/**
 * A153005 Primes in toothpick sequence A153003.
 * @author Gregory Morse
 */
public class A153005 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A153005() {
    super(new A153003());
  }
}
