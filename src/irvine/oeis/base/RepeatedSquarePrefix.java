package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Positive numbers whose squares begin with a fixed number of identical digits.
 * @author Gregory Morse
 */
public class RepeatedSquarePrefix extends Sequence1 {
  private final Z mRepunit;
  private Z mScale = Z.ONE;
  private int mDigit = 0;
  private Z mNext = Z.ONE;
  private Z mEnd = Z.ZERO;

  /**
   * Choose the length of the initial repeated digit run.
   * @param length number of equal leading digits
   */
  protected RepeatedSquarePrefix(final int length) {
    mRepunit = Z.TEN.pow(length).subtract(1).divide(9);
  }

  @Override
  public Z next() {
    while (mNext.compareTo(mEnd) > 0) {
      if (++mDigit == 10) {
        mDigit = 1;
        mScale = mScale.multiply(10);
      }
      final Z lower = mRepunit.multiply(mDigit).multiply(mScale);
      // The upper square bound is exclusive; use integer square roots at both ends.
      mNext = lower.subtract(1).sqrt().add(1);
      mEnd = lower.add(mScale).subtract(1).sqrt();
    }
    final Z result = mNext;
    mNext = mNext.add(1);
    return result;
  }
}
