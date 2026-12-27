package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultisetSelector;
import irvine.oeis.base.DigitSetRows;

/**
 * A249334 Numbers for which the digital sum contains the same distinct digits as the digital product.
 * @author Gregory Morse
 */
public class A249334 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A249334() {
    super(1, true, true, "123456789", (digits, sum, product) -> DigitSetRows.mask(Z.valueOf(sum)) == DigitSetRows.mask(product));
  }
}
