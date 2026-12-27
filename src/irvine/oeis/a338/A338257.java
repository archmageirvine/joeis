package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.DigitSetRows;
import java.util.Arrays;

/**
 * A338257 Positive integers k with digits in nondecreasing order for which the digital sum contains the same distinct digits as the digital product.
 * @author Gregory Morse
 */
public class A338257 extends Sequence1 {

  private final boolean mStrict;
  private char[] mDigits = {'0'};

  /**
   * Construct the sequence.
   * @param strict exclude equality of digit sum and product
   */
  protected A338257(final boolean strict) {
    mStrict = strict;
  }

  /** Construct the sequence. */
  public A338257() {
    this(false);
  }

  private void advance() {
    for (int k = mDigits.length - 1; k >= 0; --k) {
      if (mDigits[k] < '9') {
        Arrays.fill(mDigits, k, mDigits.length, (char) (mDigits[k] + 1));
        return;
      }
    }
    mDigits = new char[mDigits.length + 1];
    Arrays.fill(mDigits, '1');
  }

  @Override
  public Z next() {
    while (true) {
      advance();
      final Z n = new Z(new String(mDigits));
      final Z sum = Functions.DIGIT_SUM.z(10, n);
      final Z product = Functions.DIGIT_PRODUCT.z(10, n);
      if ((!mStrict || !sum.equals(product)) && DigitSetRows.mask(sum) == DigitSetRows.mask(product)) {
        return n;
      }
    }
  }
}
