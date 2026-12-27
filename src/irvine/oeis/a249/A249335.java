package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultisetSelector;
import irvine.oeis.base.DigitSetRows;

/**
 * A249335 Numbers n for which the digital sum contains the same distinct digits as the digital product but the digital sum is not equal to the digital product.
 * @author Gregory Morse
 */
public class A249335 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A249335() {
    super(1, true, false, "123456789", (digits, sum, product) -> !product.equals(Z.valueOf(sum)) && DigitSetRows.mask(Z.valueOf(sum)) == DigitSetRows.mask(product));
  }
}
