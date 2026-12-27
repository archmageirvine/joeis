package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Count pairs or triples of distinct positive integers with a divisor condition on the sum.
 * @author Gregory Morse
 */
public class SubsetSumDivisorThreshold extends Sequence1 {
  private final int mSize;
  private final int mThreshold;
  private boolean[] mAccept = new boolean[16];
  private int mN = 0;
  private int mChecked = 0;
  private Z mCount = Z.ZERO;

  /**
   * Choose subset size and threshold.
   * @param size size of the subsets (two or three)
   * @param threshold strictly fewer than the required number of divisors
   */
  protected SubsetSumDivisorThreshold(final int size, final int threshold) {
    mSize = size;
    mThreshold = threshold;
  }

  private void prepare(final int end) {
    if (end >= mAccept.length) {
      mAccept = Arrays.copyOf(mAccept, Math.max(Math.addExact(end, 1), Math.multiplyExact(mAccept.length, 2)));
    }
    while (mChecked < end) {
      ++mChecked;
      mAccept[mChecked] = Functions.SIGMA0.i(mChecked) > mThreshold;
    }
  }

  @Override
  public Z next() {
    if (++mN < mSize) {
      return Z.ZERO;
    }
    prepare(Math.multiplyExact(mSize, mN));
    long count = 0;
    if (mSize == 2) {
      for (int k = 1; k < mN; ++k) {
        if (mAccept[mN + k]) {
          ++count;
        }
      }
    } else {
      // The new triples contain n. Count 1 <= i < j < n by their pair sum s.
      for (int s = 3; s <= 2 * mN - 3; ++s) {
        if (mAccept[mN + s]) {
          count += (s - 1) / 2 - Math.max(1, s - mN + 1) + 1L;
        }
      }
    }
    mCount = mCount.add(count);
    return mCount;
  }
}
