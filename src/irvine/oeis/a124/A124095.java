package irvine.oeis.a124;

import irvine.oeis.base.DigitMultisetSelector;

/**
 * A124095 Happy numbers without zeros and with digits in nondecreasing order.
 * @author Gregory Morse
 */
public class A124095 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A124095() {
    super(0, false, false, "123456789", (digits, sum, product) -> DigitMultisetSelector.happy(digits));
  }
}
