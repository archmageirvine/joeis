package irvine.math.lattice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts arrays in which the right vertical pair of every 2 by 2 block
 * has sum at least that of the left vertical pair.
 * @author Gregory Morse
 */
public final class OrderedPairSumArrays {

  private final int mQ;
  private final Map<Integer, Strip> mRowStrips = new HashMap<>();
  private final Map<Integer, Strip> mColumnStrips = new HashMap<>();

  /**
   * Construct the counter.
   * @param alphabet number of consecutive symbols, starting with 0
   */
  public OrderedPairSumArrays(final int alphabet) {
    mQ = alphabet;
  }

  /**
   * Count arrays of the given dimensions.
   * @param rows number of rows
   * @param columns number of columns
   * @return the number of arrays
   */
  public Z count(final int rows, final int columns) {
    return columns <= rows
      ? mRowStrips.computeIfAbsent(columns, w -> new Strip(w, true)).count(rows)
      : mColumnStrips.computeIfAbsent(rows, w -> new Strip(w, false)).count(columns);
  }

  private static Z add(final Z a, final Z b) {
    return a == null ? b : b == null ? a : a.add(b);
  }

  private final class Strip {
    private final int mWidth;
    private final boolean mRows;
    private final int mFeatures = 2 * mQ - 1;
    private final List<Z> mCounts = new ArrayList<>();
    private Z[] mWays;

    Strip(final int width, final boolean rows) {
      mWidth = width;
      mRows = rows;
      mWays = new Z[Z.valueOf(mQ).pow(width).intValueExact()];
      Arrays.fill(mWays, Z.ONE);
      mCounts.add(Z.ONE);
      mCounts.add(Z.valueOf(mWays.length));
    }

    private int feature(final int oldDigit, final int newDigit) {
      return mRows ? oldDigit + newDigit : newDigit - oldDigit + mQ - 1;
    }

    private void accumulate(final Z[] states, final int base) {
      if (mRows) {
        for (int j = 1; j < mFeatures; ++j) {
          states[base + j] = add(states[base + j], states[base + j - 1]);
        }
      } else {
        for (int j = mFeatures - 2; j >= 0; --j) {
          states[base + j] = add(states[base + j], states[base + j + 1]);
        }
      }
    }

    private Z advance() {
      if (mWidth == 1) {
        return mCounts.get(mCounts.size() - 1).multiply(mQ);
      }
      // Each state contains the new prefix and the old suffix, plus the
      // feature at their boundary. Replace one digit of the old line at
      // a time. Row features (pair sums) are nondecreasing; column
      // features (new minus old) have adjacent sums nonnegative.
      final int size = Math.multiplyExact(mWays.length, mFeatures);
      Z[] current = new Z[size];
      Z[] next = new Z[size];
      for (int word = 0; word < mWays.length; ++word) {
        final int oldDigit = word % mQ;
        for (int digit = 0; digit < mQ; ++digit) {
          final int target = word + digit - oldDigit;
          current[target * mFeatures + feature(oldDigit, digit)] = mWays[word];
        }
      }
      final Z[] counts = new Z[mWays.length];
      int stride = mQ;
      for (int i = 1; i < mWidth; ++i) {
        final boolean last = i == mWidth - 1;
        Arrays.fill(next, null);
        for (int word = 0; word < mWays.length; ++word) {
          final int base = word * mFeatures;
          accumulate(current, base);
          final int oldDigit = word / stride % mQ;
          for (int digit = 0; digit < mQ; ++digit) {
            final int f = feature(oldDigit, digit);
            final Z value = current[base + (mRows ? f : mFeatures - 1 - f)];
            final int target = word + (digit - oldDigit) * stride;
            if (last) {
              counts[target] = add(counts[target], value);
            } else {
              // The new digit and its feature recover the displaced digit.
              next[target * mFeatures + f] = value;
            }
          }
        }
        final Z[] swap = current;
        current = next;
        next = swap;
        if (!last) {
          stride *= mQ;
        }
      }
      mWays = counts;
      Z sum = Z.ZERO;
      for (final Z value : counts) {
        sum = add(sum, value);
      }
      return sum;
    }

    Z count(final int length) {
      while (mCounts.size() <= length) {
        mCounts.add(advance());
      }
      return mCounts.get(length);
    }
  }
}
