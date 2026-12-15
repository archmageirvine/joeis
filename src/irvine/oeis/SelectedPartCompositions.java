package irvine.oeis;

import java.util.Arrays;
import java.util.function.BiPredicate;

import irvine.math.z.Z;

/**
 * Compositions whose allowed parts depend on the total.
 * @author Gregory Morse
 */
public class SelectedPartCompositions extends Sequence0 {

  private final BiPredicate<Integer, Integer> mAllowed;
  private boolean[] mParts = new boolean[1];
  private Z[] mCounts = {Z.ONE};
  private Z[] mSums = {Z.ONE};
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param allowed test of the total and a candidate positive part
   */
  protected SelectedPartCompositions(final BiPredicate<Integer, Integer> allowed) {
    mAllowed = allowed;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    mParts = Arrays.copyOf(mParts, mN + 1);
    mCounts = Arrays.copyOf(mCounts, mN + 1);
    mSums = Arrays.copyOf(mSums, mN + 1);
    // Smaller subtotals are unchanged until the first changed part.
    int first = mN;
    int size = 0;
    for (int k = 1; k <= mN; ++k) {
      final boolean allowed = mAllowed.test(mN, k);
      if (allowed != mParts[k]) {
        first = Math.min(first, k);
        mParts[k] = allowed;
      }
      if (allowed) {
        ++size;
      }
    }
    // Count by final part. For dense sets start with all possibilities
    // and subtract the forbidden final parts instead.
    final boolean subtract = size > mN / 2;
    final int[] parts = new int[subtract ? mN - size : size];
    for (int k = 1, i = 0; k <= mN; ++k) {
      if (mParts[k] != subtract) {
        parts[i++] = k;
      }
    }
    for (int s = first; s <= mN; ++s) {
      Z count = subtract ? mSums[s - 1] : Z.ZERO;
      for (final int part : parts) {
        if (part > s) {
          break;
        }
        count = subtract ? count.subtract(mCounts[s - part]) : count.add(mCounts[s - part]);
      }
      mCounts[s] = count;
      mSums[s] = mSums[s - 1].add(count);
    }
    return mCounts[mN];
  }
}
