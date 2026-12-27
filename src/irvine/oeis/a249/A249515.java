package irvine.oeis.a249;

import irvine.oeis.base.DigitMultisetSelector;

/**
 * A249515 Numbers k for which the digital sum of k contains the same distinct digits as k itself.
 * @author Gregory Morse
 */
public class A249515 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A249515() {
    super(1, true, true, "0123456789", (digits, sum, product) -> DigitMultisetSelector.sameDigits(digits, sum));
  }
}
