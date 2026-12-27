package irvine.oeis.a304;

import irvine.oeis.base.DigitMultisetSelector;

/**
 * A304392 Numbers without a digit 1 with digits in nondecreasing order and the product of digits is a power of 6.
 * @author Gregory Morse
 */
public class A304392 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A304392() {
    super(1, false, false, "234689", (digits, sum, product) -> DigitMultisetSelector.powerOf(product, 6));
  }
}
