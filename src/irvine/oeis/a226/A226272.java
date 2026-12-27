package irvine.oeis.a226;

import irvine.oeis.base.DigitSetRows;

/**
 * A226272 Distinct numbers that can be written as u^v, where u and v are not necessarily distinct digits of n in decimal representation, table read by rows.
 * @author Gregory Morse
 */
public class A226272 extends DigitSetRows {

  /** Construct the sequence. */
  public A226272() {
    super(0, DigitSetRows::digitPowers);
  }
}
