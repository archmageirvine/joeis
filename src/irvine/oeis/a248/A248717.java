package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.DigitSetRows;

/**
 * A248717 Zeroless numbers k such that k - (sum of digits of k) and k - (product of digits of k) contain the same distinct digits as k.
 * @author Gregory Morse
 */
public class A248717 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A248717() {
    super(1, n -> {
      final int mask = DigitSetRows.mask(Z.valueOf(n));
      final Z value = Z.valueOf(n);
      return (mask & 1) == 0 && DigitSetRows.mask(value.subtract(Functions.DIGIT_SUM.z(10, value))) == mask
        && DigitSetRows.mask(value.subtract(Functions.DIGIT_PRODUCT.z(10, value))) == mask;
    });
  }
}
