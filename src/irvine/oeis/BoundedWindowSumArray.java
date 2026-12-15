package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Words on 0 through k with a bound on the sum of each consecutive block.
 * @author Gregory Morse
 */
public class BoundedWindowSumArray extends UpperLeftTriangle {

  private final int mWidth;
  private final int mFactor;
  private final Map<Integer, MemorySequence> mColumns = new HashMap<>();

  /**
   * Construct the array by antidiagonals, indexed by number of blocks and maximum letter.
   * @param width length of each block
   * @param factor maximum block sum as a multiple of the maximum letter
   */
  public BoundedWindowSumArray(final int width, final int factor) {
    super(1);
    hasRAM(true);
    mWidth = width;
    mFactor = factor;
  }

  private final class Column extends MemorySequence {
    private final int mBase;
    private final int[] mLimits;
    private Z[] mCounts;

    private Column(final int maximum) {
      super(1);
      mBase = maximum + 1;
      mLimits = new int[Z.valueOf(mBase).pow(mWidth - 2).intValueExact()];
      mCounts = new Z[Math.multiplyExact(mLimits.length, mBase)];
      Arrays.fill(mCounts, Z.ONE);
      for (int i = 0; i < mLimits.length; ++i) {
        int limit = mFactor * maximum;
        for (int j = i; j > 0; j /= mBase) {
          limit -= j % mBase;
        }
        mLimits[i] = limit;
      }
    }

    @Override
    protected Z computeNext() {
      final Z[] counts = new Z[mCounts.length];
      Z total = Z.ZERO;
      // For a fixed middle word i, the allowed first letters form a
      // growing prefix as the last letter decreases.
      for (int i = 0; i < mLimits.length; ++i) {
        int first = 0;
        Z sum = Z.ZERO;
        for (int last = mBase - 1; last >= 0; --last) {
          while (first < mBase && first + last <= mLimits[i]) {
            sum = sum.add(mCounts[first * mLimits.length + i]);
            ++first;
          }
          counts[i * mBase + last] = sum;
          total = total.add(sum);
        }
      }
      mCounts = counts;
      return total;
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    return mColumns.computeIfAbsent(k, Column::new).a(n);
  }
}
