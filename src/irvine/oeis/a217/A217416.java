package irvine.oeis.a217;

import irvine.oeis.PrimeDigitMultiplicitySequence;

/**
 * A217416 Numbers of the form 2^r*13^s whose decimal representations are such that each digit 0-9 appears a prime number of times.
 * number of times.
 * @author Gregory Morse
 */
public class A217416 extends PrimeDigitMultiplicitySequence {

  /** Construct the sequence. */
  public A217416() {
    super(2, 13);
  }
}
