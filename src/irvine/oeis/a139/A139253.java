package irvine.oeis.a139;

import irvine.oeis.prime.PrimeSubsequence;

/**
 * A139253 Toothpick primes: primes in the toothpick sequence A139250.
 * @author Gregory Morse
 */
public class A139253 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A139253() {
    super(new A139250());
  }
}
