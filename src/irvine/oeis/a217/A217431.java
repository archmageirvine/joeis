package irvine.oeis.a217;

import irvine.oeis.PrimeDigitMultiplicitySequence;

/**
 * A217431 Numbers of the form 3^r*13^s whose decimal representation has a prime number of copies of each digit 0-9.
 * @author Gregory Morse
 */
public class A217431 extends PrimeDigitMultiplicitySequence {

  /** Construct the sequence. */
  public A217431() {
    super(3, 13, true);
  }
}
