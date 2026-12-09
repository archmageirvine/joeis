package irvine.oeis.a217;

import irvine.oeis.PrimeDigitMultiplicitySequence;

/**
 * A217413 Numbers of the form 2^r*11^s whose decimal representations are such that each digit 0-9 appears a prime number of times.
 * number of times.
 * @author Gregory Morse
 */
public class A217413 extends PrimeDigitMultiplicitySequence {

  /** Construct the sequence. */
  public A217413() {
    super(2, 11);
  }
}
