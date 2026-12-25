package irvine.oeis.a138;

import irvine.oeis.base.DigitSumRank;

/**
 * A138472 Number of numbers less than n having a greater sum of digits.
 * @author Gregory Morse
 */
public class A138472 extends DigitSumRank {

  /** Construct the sequence. */
  public A138472() {
    super(Type.GREATER);
  }
}
