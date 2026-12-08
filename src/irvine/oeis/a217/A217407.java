package irvine.oeis.a217;

import irvine.oeis.PrimeDigitMultiplicitySequence;

/**
 * A217407 Numbers of the form 3^r * 5^s whose decimal representation has a prime number of each digit 0-9.
 * @author Gregory Morse
 */
public class A217407 extends PrimeDigitMultiplicitySequence {

  /** Construct the sequence. */
  public A217407() {
    super(3, 5);
  }
}
