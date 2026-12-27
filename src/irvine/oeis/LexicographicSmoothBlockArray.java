package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Arrays with lexicographically sorted rows and columns and neighboring
 * two by two sums differing by at most one.
 * @author Gregory Morse
 */
public class LexicographicSmoothBlockArray extends UpperLeftTriangle {

  private final int mBase;
  private final Map<Integer, List<Z>> mCounts = new HashMap<>();
  private Strip mStrip;

  /**
   * Construct the array with indices one less than the dimensions.
   * @param base alphabet size
   */
  public LexicographicSmoothBlockArray(final int base) {
    super(1);
    mBase = base;
  }

  private final class Strip {
    private final int mWidth;
    private final int[][] mRows;
    private final int[] mNext;
    private Map<Long, Z> mStates = new HashMap<>();
    private int mHeight = 1;

    private Strip(final int width) {
      mWidth = width;
      mNext = new int[width];
      int words = 1;
      for (int j = 0; j < width; ++j) {
        words = Math.multiplyExact(words, mBase);
      }
      Math.multiplyExact((long) words * words, 1L << (width - 1));
      mRows = new int[words][width];
      for (int i = 0; i < words; ++i) {
        final int[] row = mRows[i];
        int mask = 0;
        for (int j = width - 1, t = i; j >= 0; --j, t /= mBase) {
          row[j] = t % mBase;
        }
        // The first row is nondecreasing. Mask bits mark column ties.
        for (int j = 1; j < width; ++j) {
          if (row[j - 1] > row[j]) {
            mask = -1;
            break;
          }
          if (row[j - 1] == row[j]) {
            mask |= 1 << (j - 1);
          }
        }
        if (mask >= 0) {
          mStates.put((long) mask * words * words + i, Z.ONE);
        }
      }
    }

    private void extend(final int[] a, final int[] b, final int j, final boolean equal,
                        final int mask, final long code, final Z count) {
      if (j == mWidth) {
        mStates.merge(code + (long) mask * mRows.length * mRows.length, count, Z::add);
        return;
      }
      int low = equal ? b[j] : 0;
      int high = mBase - 1;
      // Adjacent block sums share a row or column; cancel that part.
      if (j >= 2) {
        final int h = b[j - 2] + mNext[j - 2] - b[j];
        low = Math.max(low, h - 1);
        high = Math.min(high, h + 1);
      }
      if (j > 0 && a != null) {
        final int v = a[j - 1] + a[j] - mNext[j - 1];
        low = Math.max(low, v - 1);
        high = Math.min(high, v + 1);
      }
      final int bit = j == 0 ? 0 : 1 << (j - 1);
      final boolean tied = (mask & bit) != 0;
      if (tied) {
        low = Math.max(low, mNext[j - 1]);
      }
      for (int x = low; x <= high; ++x) {
        mNext[j] = x;
        extend(a, b, j + 1, equal && x == b[j], tied && x > mNext[j - 1] ? mask ^ bit : mask, code * mBase + x, count);
      }
    }

    private Z step() {
      final Map<Long, Z> prev = mStates;
      mStates = new HashMap<>();
      for (final Map.Entry<Long, Z> e : prev.entrySet()) {
        final long key = e.getKey();
        final int b = (int) (key % mRows.length);
        final long q = key / mRows.length;
        final int[] a = mHeight == 1 ? null : mRows[(int) (q % mRows.length)];
        extend(a, mRows[b], 0, true, (int) (q / mRows.length), b, e.getValue());
      }
      ++mHeight;
      Z sum = Z.ZERO;
      for (final Z value : mStates.values()) {
        sum = sum.add(value);
      }
      return sum;
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k) + 1;
    final int height = Math.max(n, k) + 1;
    final List<Z> counts = mCounts.computeIfAbsent(width, w -> new ArrayList<>());
    if (counts.size() < height - 1) {
      if (mStrip == null || mStrip.mWidth != width) {
        mStrip = new Strip(width);
      }
      while (mStrip.mHeight < height) {
        final Z value = mStrip.step();
        if (counts.size() < mStrip.mHeight - 1) {
          counts.add(value);
        }
      }
    }
    return counts.get(height - 2);
  }
}
