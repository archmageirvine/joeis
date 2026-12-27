package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.base.DigitMultisetSelector;

/**
 * A316147 Numbers, with digits in nondecreasing order, whose product of digits equals the number of digits times the sum of digits.
 * @author Gregory Morse
 */
public class A316147 extends DigitMultisetSelector {

  /** Construct the sequence. */
  public A316147() {
    super(1, false, true, "123456789", (digits, sum, product) -> product.equals(Z.valueOf(sum).multiply(digits.length)));
  }
}
