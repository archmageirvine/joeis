package irvine.oeis.a217;

import irvine.oeis.PrimeDigitMultiplicitySequence;

/**
 * A217428 Numbers of the form 2^r*19^s whose decimal representation contains each digit 0-9 a prime number of times.
 * @author Gregory Morse
 */
public class A217428 extends PrimeDigitMultiplicitySequence {

  /** Construct the sequence. */
  public A217428() {
    super(2, 19);
  }
}
