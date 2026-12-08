package irvine.oeis.a217;

import irvine.oeis.PrimeDigitMultiplicitySequence;

/**
 * A217404 Numbers of the form 2^r * 7^s whose decimal representation has a prime number of each digit 0-9.
 * @author Gregory Morse
 */
public class A217404 extends PrimeDigitMultiplicitySequence {

  /** Construct the sequence. */
  public A217404() {
    super(2, 7);
  }
}
