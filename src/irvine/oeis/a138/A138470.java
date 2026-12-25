package irvine.oeis.a138;

import irvine.oeis.base.DigitSumRank;

/**
 * A138470 Number of numbers less than n having a smaller sum of digits.
 * @author Gregory Morse
 */
public class A138470 extends DigitSumRank {

  /** Construct the sequence. */
  public A138470() {
    super(Type.LESS);
  }
}
