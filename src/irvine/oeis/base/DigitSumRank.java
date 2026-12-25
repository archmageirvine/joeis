package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts earlier integers with a specified digit-sum relation to the current integer.
 * @author Gregory Morse
 */
public class DigitSumRank extends Sequence0 {

  /** Desired comparison. */
  protected enum Type {
    /** Strictly smaller digit sum. */
    LESS,
    /** Equal digit sum. */
    SAME,
    /** Strictly greater digit sum. */
    GREATER
  }

  private final Type mType;
  private long[] mCounts = new long[10];
  private long mN = -1;

  /**
   * Construct the sequence.
   * @param type comparison with the current digit sum
   */
  protected DigitSumRank(final Type type) {
    mType = type;
  }

  @Override
  public Z next() {
    final int sum = Functions.DIGIT_SUM.i(10, ++mN);
    if (sum >= mCounts.length) {
      mCounts = Arrays.copyOf(mCounts, 2 * mCounts.length);
    }
    long result = 0;
    switch (mType) {
      case LESS:
        for (int k = 0; k < sum; ++k) {
          result += mCounts[k];
        }
        break;
      case SAME:
        result = mCounts[sum];
        break;
      default:
        for (int k = sum + 1; k < mCounts.length; ++k) {
          result += mCounts[k];
        }
        break;
    }
    ++mCounts[sum];
    return Z.valueOf(result);
  }
}
