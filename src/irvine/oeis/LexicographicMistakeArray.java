package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Arrays with a prescribed number of adjacent row and column pairs
 * out of lexicographic order.
 * @author Gregory Morse
 */
public class LexicographicMistakeArray extends UpperLeftTriangle {

  private final int mBase;
  private final int mMistakes;
  private final boolean mReverse;
  private final Map<Integer, Strip> mStrips = new HashMap<>();

  /**
   * Construct the array with nondecreasing rows.
   * @param base alphabet size
   * @param mistakes required number of order violations
   * @param reverse require columns to be nonincreasing instead of nondecreasing
   */
  public LexicographicMistakeArray(final int base, final int mistakes, final boolean reverse) {
    super(1, 1, 1, -1);
    mBase = base;
    mMistakes = mistakes;
    mReverse = reverse;
    hasRAM(true);
  }

  private final class Strip {
    private final int[] mDifferent;
    private final int[] mWrong;
    private final List<Z> mTotals = new ArrayList<>();
    private Z[][][] mCounts;

    private Strip(final int width) {
      int rows = 1;
      int masks = 1;
      for (int j = 0; j < width; ++j) {
        rows = Math.multiplyExact(rows, mBase);
        if (j > 0) {
          masks = Math.multiplyExact(masks, 2);
        }
      }
      mDifferent = new int[rows];
      mWrong = new int[rows];
      for (int r = 0; r < rows; ++r) {
        int v = r;
        for (int bit = 1; bit < masks; bit *= 2) {
          final int right = v % mBase;
          v /= mBase;
          final int left = v % mBase;
          if (left != right) {
            mDifferent[r] |= bit;
            if ((left < right) == mReverse) {
              mWrong[r] |= bit;
            }
          }
        }
      }
      // A fictitious all-zero row never causes a descent.
      mCounts = new Z[masks][mMistakes + 1][];
      mCounts[0][0] = new Z[rows];
      mCounts[0][0][0] = Z.ONE;
    }

    private void add(final Z[][][] next, final int mask, final int errors, final int r, final Z count) {
      // Only the first unequal pair of digits decides the column order.
      final int e = errors + Integer.bitCount(mWrong[r] & ~mask);
      if (e <= mMistakes) {
        final Z[][] byError = next[mask | mDifferent[r]];
        if (byError[e] == null) {
          byError[e] = new Z[mDifferent.length];
        }
        final Z old = byError[e][r];
        byError[e][r] = old == null ? count : old.add(count);
      }
    }

    private void advance() {
      final Z[][][] next = new Z[mCounts.length][mMistakes + 1][];
      for (int mask = 0; mask < mCounts.length; ++mask) {
        for (int e = 0; e <= mMistakes; ++e) {
          final Z[] counts = mCounts[mask][e];
          if (counts == null) {
            continue;
          }
          // Row codes are lexicographic ranks. Earlier or equal rows
          // incur no penalty, strictly later rows incur one.
          Z sum = Z.ZERO;
          for (int r = 0; r < counts.length; ++r) {
            if (counts[r] != null) {
              sum = sum.add(counts[r]);
            }
            if (!sum.isZero()) {
              add(next, mask, e, r, sum);
            }
          }
          if (e < mMistakes) {
            sum = Z.ZERO;
            for (int r = counts.length - 1; r > 0; --r) {
              if (counts[r] != null) {
                sum = sum.add(counts[r]);
              }
              if (!sum.isZero()) {
                add(next, mask, e + 1, r - 1, sum);
              }
            }
          }
        }
      }
      mCounts = next;
      Z total = Z.ZERO;
      for (final Z[][] byError : next) {
        if (byError[mMistakes] != null) {
          for (final Z count : byError[mMistakes]) {
            if (count != null) {
              total = total.add(count);
            }
          }
        }
      }
      mTotals.add(total);
    }

    private Z count(final int height) {
      while (mTotals.size() < height) {
        advance();
      }
      return mTotals.get(height - 1);
    }
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    // When the two orders differ, complement all digits after transposition.
    return mStrips.computeIfAbsent(Math.min(n, k), Strip::new).count(Math.max(n, k));
  }
}
