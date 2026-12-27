package irvine.oeis.a249;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;
import irvine.oeis.base.DigitSetRows;

/**
 * A249516 Numbers k for which the digital product A007954(k) contains the same distinct digits as the number k.
 * @author Gregory Morse
 */
public class A249516 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A249516() {
    super(1, 0, n -> DigitSetRows.mask(Z.valueOf(n)) == DigitSetRows.mask(Functions.DIGIT_PRODUCT.z(10, n)));
  }
}
