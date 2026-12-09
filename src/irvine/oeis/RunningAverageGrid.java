package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts arrays with nondecreasing running averages.
 * @author Gregory Morse
 */
public class RunningAverageGrid extends UpperLeftTriangle {

  /** Additional conditions beyond the row and column restrictions. */
  public enum Condition {
    /** Rows and columns only. */
    NONE,
    /** Also impose the restriction on the diagonals running down and right. */
    DIAGONALS,
    /** Require at least one of those diagonals to violate the restriction. */
    DECREASING_DIAGONAL,
    /** The frequencies of the available values differ by at most one. */
    BALANCED
  }

  private final int mAlphabet;
  private final Condition mCondition;
  private Strip mOrdinary;
  private Strip mDiagonal;

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero
   * @param condition additional restriction
   */
  public RunningAverageGrid(final int offset, final int row, final int col, final int alphabet, final Condition condition) {
    super(offset, row, col, -1);
    if (alphabet < 2) {
      throw new IllegalArgumentException();
    }
    mAlphabet = alphabet;
    mCondition = condition;
    hasRAM(true);
  }

  private static final class State {
    private final long[] mValues;
    private final long mPacked;
    private final int mHash;

    private State(final long[] values, final int[] shifts) {
      if (shifts == null) {
        mValues = values.clone();
        mPacked = 0;
        mHash = Arrays.hashCode(mValues);
      } else {
        long packed = 0;
        for (int i = 0; i < values.length; ++i) {
          packed |= values[i] << shifts[i];
        }
        mValues = null;
        mPacked = packed;
        mHash = Long.hashCode(packed);
      }
    }

    private void copy(final long[] values, final int[] shifts, final long[] masks) {
      if (mValues == null) {
        for (int i = 0; i < values.length; ++i) {
          values[i] = mPacked >>> shifts[i] & masks[i];
        }
      } else {
        System.arraycopy(mValues, 0, values, 0, values.length);
      }
    }

    @Override
    public int hashCode() {
      return mHash;
    }

    @Override
    public boolean equals(final Object obj) {
      if (!(obj instanceof State)) {
        return false;
      }
      final State other = (State) obj;
      return mValues == null ? other.mValues == null && mPacked == other.mPacked : Arrays.equals(mValues, other.mValues);
    }
  }

  private static int minimum(final long sum, final int length) {
    return length == 0 ? 0 : (int) ((sum + length - 1) / length);
  }

  private final class Strip {
    private final int mWidth;
    private final boolean mUseDiagonals;
    private final boolean mBalanced;
    private final int mFrequencyBase;
    private final int mTargetHeight;
    private final long mCap;
    private final long[] mCapacityByMinimum;
    private final long[] mExcessByMinimum;
    private final int mFields;
    private final int[] mShifts;
    private final long[] mMasks;
    private final long[] mCanonical;
    private final List<Z> mTotals = new ArrayList<>();
    private Map<State, Z> mCounts;
    private Z mBalancedTotal;

    private Strip(final int width, final boolean diagonals, final boolean balanced, final int targetHeight) {
      mWidth = width;
      mUseDiagonals = diagonals;
      mBalanced = balanced;
      mTargetHeight = targetHeight;
      mCap = ((long) width * targetHeight + mAlphabet - 1) / mAlphabet;
      mCapacityByMinimum = balanced ? new long[mAlphabet] : null;
      mExcessByMinimum = balanced ? new long[mAlphabet] : null;
      mFrequencyBase = diagonals ? 2 * width : width;
      mFields = mFrequencyBase + (balanced ? mAlphabet - 1 : 0);
      final int sumBits = Long.SIZE - Long.numberOfLeadingZeros((long) targetHeight * (mAlphabet - 1));
      final int countBits = Long.SIZE - Long.numberOfLeadingZeros(mCap);
      if (targetHeight > 0 && (long) mFrequencyBase * sumBits + (long) (mFields - mFrequencyBase) * countBits <= Long.SIZE) {
        mShifts = new int[mFields];
        mMasks = new long[mFields];
        int shift = 0;
        for (int i = 0; i < mFields; ++i) {
          final int bits = i < mFrequencyBase ? sumBits : countBits;
          mShifts[i] = shift;
          mMasks[i] = (1L << bits) - 1;
          shift += bits;
        }
      } else {
        mShifts = null;
        mMasks = null;
      }
      mCanonical = new long[mFields];
      mCounts = Map.of(new State(new long[mFields], mShifts), Z.ONE);
      mTotals.add(Z.ONE);
    }

    private void extend(final Map<State, Z> next, final long[] values, final long[] room, final Z weight,
                        final int row, final int col, final long sum) {
      if (mBalanced && col > 0 && (col == mWidth || mAlphabet >= 5) && !feasible(values, room, row, col, sum)) {
        return;
      }
      if (col == mWidth) {
        next.merge(new State(canonical(values, room, row), mShifts), weight, Z::add);
        return;
      }
      final long north = values[col];
      int low = Math.max(minimum(north, row), minimum(sum, col));
      final int slot;
      final long diagonal;
      if (mUseDiagonals) {
        slot = mWidth + Math.floorMod(col - row, mWidth);
        diagonal = values[slot];
        low = Math.max(low, minimum(diagonal, Math.min(row, col)));
      } else {
        slot = -1;
        diagonal = 0;
      }
      for (int v = low; v < mAlphabet; ++v) {
        if (mBalanced && room[v] == 0) {
          continue;
        }
        values[col] = north + v;
        if (mUseDiagonals) {
          values[slot] = col + 1 == mWidth ? 0 : diagonal + v;
        }
        final boolean counted = mBalanced && v < mAlphabet - 1;
        if (counted) {
          ++values[mFrequencyBase + v];
        }
        if (mBalanced) {
          --room[v];
        }
        extend(next, values, room, weight, row, col + 1, sum + v);
        if (mBalanced) {
          ++room[v];
        }
        if (counted) {
          --values[mFrequencyBase + v];
        }
      }
      values[col] = north;
      if (mUseDiagonals) {
        values[slot] = diagonal;
      }
    }

    private long quotient(final long sum, final int length, final int remaining, final long[] quotaExcess) {
      if (remaining == 0) {
        return 0;
      }
      final int v = minimum(sum, length);
      if (v == mAlphabet - 1) {
        return (long) length * v;
      }
      if (remaining < 0) {
        return sum;
      }
      final long limit = quotaExcess == null ? (long) remaining * (mAlphabet - 1 - v) : quotaExcess[v];
      return Math.max(sum, (long) length * v - limit);
    }

    private long[] canonical(final long[] values, final long[] room, final int row) {
      System.arraycopy(values, 0, mCanonical, 0, mFields);
      final int verticalRemaining = mTargetHeight == 0 ? -1 : mTargetHeight - row - 1;
      if (mBalanced) {
        Arrays.fill(mExcessByMinimum, 0);
        long left = verticalRemaining;
        // Even if all remaining copies of the largest digits were
        // available to one column, its remaining excess is bounded.
        for (int digit = mAlphabet - 1; digit > 0 && left > 0; --digit) {
          final long take = Math.min(left, room[digit]);
          for (int threshold = 0; threshold < digit; ++threshold) {
            mExcessByMinimum[threshold] += (digit - threshold) * take;
          }
          left -= take;
        }
      }
      for (int c = 0; c < mWidth; ++c) {
        mCanonical[c] = quotient(values[c], row + 1, verticalRemaining, mExcessByMinimum);
        if (mUseDiagonals && c + 1 < mWidth) {
          final int slot = mWidth + Math.floorMod(c - row, mWidth);
          final int horizontalRemaining = mWidth - c - 1;
          final int left = verticalRemaining < 0 ? horizontalRemaining : Math.min(verticalRemaining, horizontalRemaining);
          mCanonical[slot] = quotient(values[slot], Math.min(row, c) + 1, left, null);
        }
      }
      return mCanonical;
    }

    private long[] frequencies(final long[] values, final int rows) {
      long remaining = (long) rows * mWidth;
      final long[] freq = new long[mAlphabet];
      for (int i = 0; i < mAlphabet - 1; ++i) {
        final long count = values[mFrequencyBase + i];
        freq[i] = count;
        remaining -= count;
      }
      freq[mAlphabet - 1] = remaining;
      return freq;
    }

    private boolean balanced(final long[] values, final int rows) {
      final long cells = (long) rows * mWidth;
      final long low = cells / mAlphabet;
      final long high = (cells + mAlphabet - 1) / mAlphabet;
      for (final long count : frequencies(values, rows)) {
        if (count < low || count > high) {
          return false;
        }
      }
      return true;
    }

    private boolean feasible(final long[] values, final long[] room, final int row, final int col, final long sum) {
      final long minimumFrequency = (long) mWidth * mTargetHeight / mAlphabet;
      final int left = mTargetHeight - row - 1;
      Arrays.fill(mCapacityByMinimum, 0);
      long west = sum;
      long futureWest = 0;
      for (int c = 0; c < mWidth; ++c) {
        long minimumSum = values[c];
        if (c >= col) {
          // Fill the unfinished row by coordinatewise lower bounds.
          final int v = Math.max(minimum(minimumSum, row), minimum(west, c));
          ++mCapacityByMinimum[v];
          minimumSum += v;
          west += v;
        }
        // After the row, column averages cannot fall. Propagate
        // their lower bounds through the horizontal restriction.
        final int future = Math.max(minimum(minimumSum, row + 1), minimum(futureWest, c));
        mCapacityByMinimum[future] += left;
        futureWest += future;
      }
      long capacity = 0;
      long required = 0;
      for (int v = 0; v < mAlphabet; ++v) {
        capacity += mCapacityByMinimum[v];
        required += Math.max(0, minimumFrequency - (mCap - room[v]));
        if (required > capacity) {
          return false;
        }
      }
      capacity = 0;
      required = 0;
      for (int v = mAlphabet - 1; v >= 0; --v) {
        capacity += room[v];
        required += mCapacityByMinimum[v];
        if (required > capacity) {
          return false;
        }
      }
      return true;
    }

    private void extendRow(final int rows) {
      final Map<State, Z> next = new HashMap<>();
      final long[] values = new long[mFields];
      for (final Map.Entry<State, Z> s : mCounts.entrySet()) {
        s.getKey().copy(values, mShifts, mMasks);
        final long[] room;
        if (mBalanced) {
          room = frequencies(values, rows - 1);
          for (int v = 0; v < mAlphabet; ++v) {
            room[v] = mCap - room[v];
          }
        } else {
          room = null;
        }
        extend(next, values, room, s.getValue(), rows - 1, 0, 0);
      }
      mCounts = next;
    }

    private Z total(final int rows) {
      Z total = Z.ZERO;
      final long[] values = mBalanced ? new long[mFields] : null;
      for (final Map.Entry<State, Z> s : mCounts.entrySet()) {
        if (mBalanced) {
          s.getKey().copy(values, mShifts, mMasks);
        }
        if (!mBalanced || balanced(values, rows)) {
          total = total.add(s.getValue());
        }
      }
      return total;
    }

    private Z count(final int height) {
      if (mBalanced) {
        // A prefix pruned against one height cannot be reused for another.
        if (mBalancedTotal == null) {
          for (int rows = 1; rows <= height; ++rows) {
            extendRow(rows);
          }
          mBalancedTotal = total(height);
        }
        return mBalancedTotal;
      }
      while (mTotals.size() <= height) {
        final int rows = mTotals.size();
        extendRow(rows);
        mTotals.add(total(rows));
      }
      return mTotals.get(height);
    }
  }

  private static Z balancedBinary(final int width, final int height) {
    final long cells = (long) width * height;
    final int area = Math.toIntExact(cells / 2);
    final Z[] counts = new Z[area + 1];
    Arrays.fill(counts, Z.ZERO);
    counts[0] = Z.ONE;
    // Gaussian binomial: each factor is (1 - x^(height+i)) / (1 - x^i).
    for (int i = 1; i <= width; ++i) {
      final long degree = (long) height + i;
      for (int j = area; j >= degree; --j) {
        counts[j] = counts[j].subtract(counts[(int) (j - degree)]);
      }
      for (int j = i; j <= area; ++j) {
        counts[j] = counts[j].add(counts[j - i]);
      }
    }
    return (cells & 1) == 0 ? counts[area] : counts[area].multiply2();
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    final int width = Math.min(i, j);
    final int height = Math.max(i, j);
    if (mAlphabet == 2) {
      if (mCondition == Condition.DECREASING_DIAGONAL) {
        return Z.ZERO;
      }
      return mCondition == Condition.BALANCED ? balancedBinary(width, height) : Binomial.binomial((long) i + j, i);
    }
    if (width == 0) {
      return mCondition == Condition.DECREASING_DIAGONAL ? Z.ZERO : Z.ONE;
    }

    final int finiteHeight = width >= 5 && height <= 2L * width ? height : 0;
    Z diagonal = Z.ZERO;
    if (mCondition == Condition.DIAGONALS || mCondition == Condition.DECREASING_DIAGONAL) {
      if (mDiagonal == null || mDiagonal.mWidth != width || mDiagonal.mTargetHeight != finiteHeight) {
        mDiagonal = new Strip(width, true, false, finiteHeight);
      }
      diagonal = mDiagonal.count(height);
      if (mCondition == Condition.DIAGONALS) {
        return diagonal;
      }
    }
    final boolean balanced = mCondition == Condition.BALANCED;
    final int targetHeight = balanced ? height : finiteHeight;
    if (mOrdinary == null || mOrdinary.mWidth != width || mOrdinary.mTargetHeight != targetHeight) {
      mOrdinary = new Strip(width, false, balanced, targetHeight);
    }
    return mOrdinary.count(height).subtract(diagonal);
  }
}
