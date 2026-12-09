package irvine.oeis.a217;

import irvine.oeis.PrimeDigitMultiplicitySequence;

/**
 * A217425 Numbers of the form 5^r*7^s whose decimal representations are such that each digit 0-9 appears a prime number of times.
 * number of times.
 * @author Gregory Morse
 */
public class A217425 extends PrimeDigitMultiplicitySequence {

  /** Construct the sequence. */
  public A217425() {
    super(5, 7);
  }
}
