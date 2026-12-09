package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * Counts finite-alphabet arrays with a fixed sum in every 3 by 3 window.
 * @author Gregory Morse
 */
public class ConstantThreeByThreeSumArray extends UpperLeftTriangle {

  private static final class Profile {
    private final int[] mLow;
    private final int[] mHigh;
    private final Z mCount;

    private Profile(final int[] low, final int[] high, final Z count) {
      mLow = low;
      mHigh = high;
      mCount = count;
    }
  }

  private final int mAlphabet;
  private final int mSum;
  private final int mLimit;
  private final int mShiftBase;
  private final Map<Long, List<Profile>> mProfiles = new HashMap<>();
  private final Map<Integer, Map<Integer, Z>> mWeights = new HashMap<>();

  /**
   * Construct the array of rectangle counts read by antidiagonals.
   * @param offset sequence offset
   * @param row first row dimension
   * @param col first column dimension
   * @param alphabet number of values starting with zero, up to 10
   * @param sum fixed sum of a 3 by 3 window
   */
  public ConstantThreeByThreeSumArray(final int offset, final int row, final int col,
                                     final int alphabet, final int sum) {
    super(offset, row, col, -1);
    if (alphabet < 1 || alphabet > 10 || sum < 0) {
      throw new IllegalArgumentException();
    }
    mAlphabet = alphabet;
    mSum = sum;
    mLimit = 3 * (alphabet - 1);
    mShiftBase = alphabet * alphabet + 1;
    hasRAM(true);
  }

  private int key(final int[] low, final int[] high) {
    int k = 0;
    for (int i = 0; i < low.length; ++i) {
      k = (k * mAlphabet + low[i]) * mAlphabet + high[i];
    }
    return k;
  }

  private Profile profile(int k, final Z count) {
    final int[] low = new int[3];
    final int[] high = new int[3];
    for (int i = low.length - 1; i >= 0; --i) {
      high[i] = k % mAlphabet;
      k /= mAlphabet;
      low[i] = k % mAlphabet;
      k /= mAlphabet;
    }
    return new Profile(low, high, count);
  }

  private List<Profile> profiles(final int length, final int sum) {
    final long key = (long) length * (mLimit + 1) + sum;
    return mProfiles.computeIfAbsent(key, k -> {
      final List<int[]> columns = new ArrayList<>();
      Map<Integer, Z> counts = new HashMap<>();
      for (int a = 0; a < mAlphabet; ++a) {
        for (int b = 0; b < mAlphabet; ++b) {
          final int c = sum - a - b;
          if (c >= 0 && c < mAlphabet) {
            final int[] column = {a, b, c};
            columns.add(column);
            counts.put(key(column, column), Z.ONE);
          }
        }
      }
      final int[] low = new int[3];
      final int[] high = new int[3];
      for (int i = 1; i < length; ++i) {
        final Map<Integer, Z> next = new HashMap<>();
        for (final Map.Entry<Integer, Z> entry : counts.entrySet()) {
          final Profile p = profile(entry.getKey(), entry.getValue());
          for (final int[] column : columns) {
            for (int r = 0; r < 3; ++r) {
              low[r] = Math.min(p.mLow[r], column[r]);
              high[r] = Math.max(p.mHigh[r], column[r]);
            }
            next.merge(key(low, high), p.mCount, Z::add);
          }
        }
        counts = next;
      }
      final List<Profile> result = new ArrayList<>();
      for (final Map.Entry<Integer, Z> entry : counts.entrySet()) {
        result.add(profile(entry.getKey(), entry.getValue()));
      }
      return result;
    });
  }

  // Rows three apart differ by three periodic shifts whose sum is zero.
  // The row extrema in each column residue give the bounds on each shift.
  private int shifts(final Profile a, final Profile b, final Profile c, final int r) {
    int total = 0;
    for (int x = -a.mLow[r]; x < mAlphabet - a.mHigh[r]; ++x) {
      final int lower = Math.max(-b.mLow[r], -x - (mAlphabet - 1 - c.mHigh[r]));
      final int upper = Math.min(mAlphabet - 1 - b.mHigh[r], -x + c.mLow[r]);
      total += Math.max(0, upper - lower + 1);
    }
    return total;
  }

  private Map<Integer, Z> weights(final int width) {
    final Map<Integer, Z> result = new HashMap<>();
    for (int i = 0; i <= mLimit; ++i) {
      for (int j = Math.max(0, mSum - i - mLimit); j <= Math.min(mLimit, mSum - i); ++j) {
        // The column sums in the first three rows have period three.
        final List<Profile> second = profiles((width + 1) / 3, j);
        final List<Profile> third = profiles(width / 3, mSum - i - j);
        for (final Profile a : profiles((width + 2) / 3, i)) {
          for (final Profile b : second) {
            final Z count = a.mCount.multiply(b.mCount);
            for (final Profile c : third) {
              final int key = (shifts(a, b, c, 0) * mShiftBase + shifts(a, b, c, 1)) * mShiftBase + shifts(a, b, c, 2);
              result.merge(key, count.multiply(c.mCount), Z::add);
            }
          }
        }
      }
    }
    return result;
  }

  @Override
  public Z matrixElement(final int n, final int k) {
    final int width = Math.min(n, k);
    final int height = Math.max(n, k);
    if (width < 3) {
      return Z.valueOf(mAlphabet).pow((long) width * height);
    }
    Z total = Z.ZERO;
    for (final Map.Entry<Integer, Z> entry : mWeights.computeIfAbsent(width, this::weights).entrySet()) {
      int key = entry.getKey();
      Z contribution = entry.getValue();
      for (int r = 2; r >= 0; --r) {
        contribution = contribution.multiply(Z.valueOf(key % mShiftBase).pow((height - 1 - r) / 3));
        key /= mShiftBase;
      }
      total = total.add(contribution);
    }
    return total;
  }
}
