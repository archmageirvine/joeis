package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Componentwise pair-sum order on bounded integer rectangles, by diagonal profiles.
 * @author Gregory Morse
 */
public final class MonotonePairSumArray {

  private final int mLevels;
  private final Map<Long, Z> mCache = new HashMap<>();
  private Strip mStrip;

  /**
   * Define the entry alphabet.
   * @param maximum largest entry (positive)
   */
  public MonotonePairSumArray(final int maximum) {
    if (maximum < 1) {
      throw new IllegalArgumentException();
    }
    mLevels = maximum;
  }

  private final class Diagonal {
    private final int mFirst;
    private final int mLastCut;
    private final int[][] mStart;
    private final int[][] mCuts;
    private final int[][] mValues;
    private final int[][] mRises;

    private Diagonal(final int first, final int lastCut) {
      mFirst = first;
      mLastCut = lastCut;
      final int length = lastCut - first;
      mStart = new int[mLevels][length + 1];
      for (int level = mLevels - 1; level >= 0; --level) {
        final int[] s = mStart[level];
        for (int k = 1; k <= length; ++k) {
          final int count = level + 1 == mLevels ? 1 : mStart[level + 1][length] - mStart[level + 1][k - 1] + 1;
          s[k] = Math.addExact(s[k - 1], count);
        }
      }
      final int profiles = Math.addExact(mStart[0][length], 1);
      mCuts = new int[profiles][];
      mValues = new int[profiles][];
      mRises = new int[profiles][];
      enumerate(0, first, 0, new int[mLevels]);
    }

    private void enumerate(final int level, final int minimum, final int rank, final int[] cuts) {
      if (level == mLevels) {
        mCuts[rank] = cuts.clone();
        final int[] values = new int[mLastCut - mFirst];
        final int[] rises = new int[values.length - 1];
        for (final int cut : cuts) {
          final int j = cut - mFirst;
          if (j > 0 && j < values.length) {
            ++rises[j - 1];
          }
          for (int k = j; k < values.length; ++k) {
            ++values[k];
          }
        }
        mValues[rank] = values;
        mRises[rank] = rises;
      } else {
        for (int cut = minimum; cut <= mLastCut; ++cut) {
          cuts[level] = cut;
          enumerate(level + 1, cut, rank + mStart[level][cut - mFirst] - mStart[level][minimum - mFirst], cuts);
        }
      }
    }

    private void scatter(final Z[] row, final Z amount, final int level, final int minimum, final int rank,
                         final int[] boundsLow, final int[] boundsHigh) {
      if (level == mLevels) {
        row[rank] = row[rank] == null ? amount : row[rank].add(amount);
      } else {
        final int[] start = mStart[level];
        for (int cut = Math.max(boundsLow[level], minimum); cut <= boundsHigh[level]; ++cut) {
          scatter(row, amount, level + 1, cut, rank + start[cut - mFirst] - start[minimum - mFirst], boundsLow, boundsHigh);
        }
      }
    }

    private int reflected(final int profile) {
      int rank = 0;
      int previous = mFirst;
      for (int level = 0; level < mLevels; ++level) {
        final int cut = mLastCut + mFirst - mCuts[profile][mLevels - level - 1];
        rank += mStart[level][cut - mFirst] - mStart[level][previous - mFirst];
        previous = cut;
      }
      return rank;
    }
  }

  private static int first(final int diagonal) {
    return Math.max(0, -diagonal);
  }

  private static int lastCut(final int rows, final int columns, final int diagonal) {
    return Math.min(rows, columns - diagonal);
  }

  /**
   * Count rectangles with nondecreasing horizontal sums down each
   * column and nondecreasing vertical sums across each row.
   * @param rows number of rows
   * @param columns number of columns
   * @return the number of ordered rectangles
   */
  public Z get(final int rows, final int columns) {
    final int h = Math.min(rows, columns);
    final int w = Math.max(rows, columns);
    if (h <= 1) {
      return Z.valueOf(mLevels + 1L).pow(w);
    }
    return mCache.computeIfAbsent(((long) h << Integer.SIZE) | w, k -> {
      if (mStrip == null || mStrip.mHeight != h || mStrip.mWidth > w) {
        mStrip = new Strip(h);
      }
      return mStrip.count(w);
    });
  }

  private boolean bounds(final Diagonal left, final int l, final Diagonal center, final int c,
                         final Diagonal right, final int[] lower, final int[] upper) {
    final int[] value = left.mValues[l];
    final int[] rise = center.mRises[c];
    final int start = center.mFirst;
    final int end = center.mLastCut - 2;
    int previous = right.mFirst;
    for (int k = 0; k < mLevels; ++k) {
      final int level = k + 1;
      // For a block (u,v)/(x,y), the order requires
      // |x-v| <= y-u. Cut k is the first position with value >= k+1.
      // Since x is nondecreasing, only the extremal forced zero
      // and forced one of the level indicator constrain v's cut.
      int zero = Math.min(end, left.mCuts[l][k] - 2);
      while (zero >= start && value[zero + 1 - left.mFirst] + rise[zero - start] >= level) {
        --zero;
      }
      int one = Math.max(start, left.mCuts[l][k] - 1);
      while (one <= end && value[one + 1 - left.mFirst] - rise[one - start] < level) {
        ++one;
      }
      final int lo = zero < start ? right.mFirst : Math.max(right.mFirst, zero + 1);
      final int hi = one > end ? right.mLastCut : Math.min(right.mLastCut, one);
      previous = Math.max(previous, lo);
      if (previous > hi) {
        return false;
      }
      lower[k] = previous;
      upper[k] = hi;
    }
    return true;
  }

  private Z[][] advance(final Z[][] state, final Diagonal left, final Diagonal center, final Diagonal right) {
    final int[] lower = new int[mLevels];
    final int[] upper = new int[mLevels];
    final Z[][] next = new Z[center.mCuts.length][];
    for (int l = 0; l < state.length; ++l) {
      final Z[] counts = state[l];
      if (counts != null) {
        for (int c = 0; c < counts.length; ++c) {
          final Z weight = counts[c];
          if (weight != null && bounds(left, l, center, c, right, lower, upper)) {
            if (next[c] == null) {
              next[c] = new Z[right.mCuts.length];
            }
            right.scatter(next[c], weight, 0, right.mFirst, 0, lower, upper);
          }
        }
      }
    }
    return next;
  }

  private static Z sum(final Z[][] state) {
    Z total = Z.ZERO;
    for (final Z[] row : state) {
      if (row != null) {
        for (final Z value : row) {
          if (value != null) {
            total = total.add(value);
          }
        }
      }
    }
    return total;
  }

  private final class Strip {
    private final int mHeight;
    private final Diagonal mCenter;
    private final Diagonal[] mTail;
    private final int[] mReflected;
    private int mWidth;
    private Diagonal mLeft;
    private Z[][] mState;
    private Z[][] mEnd;

    private Strip(final int height) {
      mHeight = height;
      mWidth = height;
      final int start = 1 - height;
      mLeft = new Diagonal(first(start), lastCut(height, height, start));
      Diagonal middle = new Diagonal(first(start + 1), lastCut(height, height, start + 1));
      mState = new Z[mLeft.mCuts.length][middle.mCuts.length];
      for (final Z[] row : mState) {
        Arrays.fill(row, Z.ONE);
      }
      for (int d = start + 1; d < 0; ++d) {
        final Diagonal right = new Diagonal(first(d + 1), lastCut(height, height, d + 1));
        mState = advance(mState, mLeft, middle, right);
        mLeft = middle;
        middle = right;
      }
      mCenter = middle;
      mTail = new Diagonal[height - 1];
      for (int i = 0; i < mTail.length; ++i) {
        mTail[i] = new Diagonal(0, height - i - 1);
      }
      mReflected = new int[mCenter.mCuts.length];
      for (int j = 0; j < mReflected.length; ++j) {
        mReflected[j] = mCenter.reflected(j);
      }
    }

    private Z count(final int width) {
      // Increasing the width inserts one full diagonal before the
      // same shrinking tail. Retain the state before that tail.
      while (mWidth < width) {
        mState = advance(mState, mLeft, mCenter, mCenter);
        mLeft = mCenter;
        if (mEnd == null) {
          mEnd = mState;
        }
        ++mWidth;
      }
      if (mEnd != null) {
        // Rotate by 180 degrees and complement the alphabet. The
        // shrinking tail becomes the growing prefix through its
        // first two full diagonals, in reversed complementary order.
        Z total = Z.ZERO;
        for (int l = 0; l < mState.length; ++l) {
          final Z[] counts = mState[l];
          if (counts != null) {
            final int reflectedLeft = mReflected[l];
            for (int c = 0; c < counts.length; ++c) {
              final Z ways = counts[c];
              if (ways != null) {
                final Z[] opposite = mEnd[mReflected[c]];
                if (opposite != null && opposite[reflectedLeft] != null) {
                  total = total.add(ways.multiply(opposite[reflectedLeft]));
                }
              }
            }
          }
        }
        return total;
      }
      Z[][] state = mState;
      Diagonal left = mLeft;
      Diagonal middle = mCenter;
      for (final Diagonal right : mTail) {
        state = advance(state, left, middle, right);
        left = middle;
        middle = right;
      }
      return sum(state);
    }
  }
}
