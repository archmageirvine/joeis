package irvine.oeis.array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Compare diagonal sums and middle row and column sums in each three-by-three block.
 * @author Gregory Morse
 */
public class CheckerboardSums extends UpperLeftTriangle {

  private final int mQ;
  private final boolean mDiagonal;
  private final boolean mMiddle;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Count arrays of size (n+2) by (k+2).
   * @param q number of symbols
   * @param diagonal require unequal diagonal sums rather than main at least secondary
   * @param middle require unequal middle sums rather than row at least column
   */
  public CheckerboardSums(final int q, final boolean diagonal, final boolean middle) {
    super(1);
    hasRAM(true);
    mQ = q;
    mDiagonal = diagonal;
    mMiddle = middle;
  }

  // The center cancels in both tests, so the two colors are independent.
  // Each profile stores the latest cell of one color in each column.
  private final class Strip {
    private final boolean mTranspose;
    private final int[] mPower;
    private final int[] mOld;
    private final Z[][] mCounts = new Z[2][];
    private final Map<Integer, Z> mTotals = new HashMap<>();
    private int mHeight = 2;

    private Strip(final int size) {
      mTranspose = size < 0;
      final int width = Math.abs(size);
      mPower = new int[width];
      mOld = new int[width];
      int states = 1;
      for (int j = 0; j < width; ++j) {
        mPower[j] = states;
        states = Math.multiplyExact(states, mQ);
      }
      for (int c = 0; c < 2; ++c) {
        mCounts[c] = new Z[states];
        Arrays.fill(mCounts[c], Z.ONE);
      }
    }

    private void extend(final Z[] next, final Z count, final int state, final int j, final int prev) {
      if (j >= mOld.length) {
        next[state] = next[state] == null ? count : next[state].add(count);
        return;
      }
      for (int x = 0; x < mQ; ++x) {
        if (j >= 2) {
          final int diff = mOld[j - 2] + x - mOld[j] - prev;
          if (mDiagonal ? diff == 0 : diff < 0) {
            continue;
          }
        }
        if (j > 0 && j + 1 < mOld.length) {
          final int diff = mOld[j - 1] + mOld[j + 1] - mOld[j] - x;
          if (mMiddle ? diff == 0 : (mTranspose ? diff > 0 : diff < 0)) {
            continue;
          }
        }
        extend(next, count, state + (x - mOld[j]) * mPower[j], j + 2, x);
      }
    }

    private Z count(final int height) {
      while (mHeight < height) {
        Z product = Z.ONE;
        for (int c = 0; c < 2; ++c) {
          final Z[] counts = mCounts[c];
          final Z[] next = new Z[counts.length];
          for (int s = 0; s < counts.length; ++s) {
            if (counts[s] != null) {
              for (int j = 0; j < mOld.length; ++j) {
                mOld[j] = s / mPower[j] % mQ;
              }
              extend(next, counts[s], s, (mHeight + c) & 1, 0);
            }
          }
          mCounts[c] = next;
          Z sum = Z.ZERO;
          for (final Z value : next) {
            if (value != null) {
              sum = sum.add(value);
            }
          }
          product = product.multiply(sum);
        }
        mTotals.put(++mHeight, product);
      }
      return mTotals.get(height);
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = n < k && !mMiddle ? -n - 2 : Math.min(n, k) + 2;
    return mStrips.computeIfAbsent(width, Strip::new).count(Math.max(n, k) + 2);
  }
}
