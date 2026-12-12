package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * List positive integers by the longest run of selected binary digits.
 * @author Gregory Morse
 */
public class LongestBinaryRunArray extends UpperLeftTriangle {

  private final int mDigit;
  private final List<SuffixCounts> mRowCounts = new ArrayList<>();

  /**
   * Choose the digits whose runs are counted.
   * @param digit 0 or 1 to count only that digit, or -1 to count both
   * @param firstRow least possible run length
   */
  protected LongestBinaryRunArray(final int digit, final int firstRow) {
    super(1, firstRow, 0, -1);
    mDigit = digit;
  }

  private final class SuffixCounts {
    private final int mMax;
    private final List<Z[]> mSuffix = new ArrayList<>();

    private SuffixCounts(final int max) {
      mMax = max;
      final Z[] counts = new Z[4 * (max + 1)];
      for (int s = 0; s < counts.length; ++s) {
        counts[s] = (s & 1) == 1 ? Z.ONE : Z.ZERO;
      }
      mSuffix.add(counts);
    }

    private int state(final int digit, final int length, final boolean hit) {
      return 2 * (2 * length + digit) + (hit ? 1 : 0);
    }

    private int step(final int state, final int digit) {
      final int length = mDigit >= 0 && mDigit != digit ? 0
        : ((state >> 1) & 1) == digit ? (state >> 2) + 1 : 1;
      return length > mMax ? -1 : state(digit, length, (state & 1) != 0 || length == mMax);
    }

    private Z count(final int remaining, final int state) {
      if (state < 0) {
        return Z.ZERO;
      }
      while (mSuffix.size() <= remaining) {
        final Z[] previous = mSuffix.get(mSuffix.size() - 1);
        final Z[] counts = new Z[previous.length];
        for (int s = 0; s < counts.length; ++s) {
          final int zero = step(s, 0);
          final int one = step(s, 1);
          counts[s] = (zero < 0 ? Z.ZERO : previous[zero]).add(one < 0 ? Z.ZERO : previous[one]);
        }
        mSuffix.add(counts);
      }
      return mSuffix.get(remaining)[state];
    }

    private Z unrank(final int index) {
      int state = step(state(0, 0, false), 1);
      int remaining = 0;
      Z rank = Z.valueOf(index);
      // Positive integers are sorted by width and then lexicographically.
      while (true) {
        final Z count = count(remaining, state);
        if (rank.compareTo(count) < 0) {
          break;
        }
        rank = rank.subtract(count);
        ++remaining;
      }
      Z value = Z.ONE;
      while (--remaining >= 0) {
        final int zero = step(state, 0);
        final Z count = count(remaining, zero);
        value = value.multiply2();
        if (rank.compareTo(count) < 0) {
          state = zero;
        } else {
          rank = rank.subtract(count);
          state = step(state, 1);
          value = value.add(1);
        }
      }
      return value;
    }
  }

  @Override
  public Z matrixElement(final int i, final int j) {
    while (mRowCounts.size() <= i) {
      mRowCounts.add(new SuffixCounts(mRowCounts.size()));
    }
    return mRowCounts.get(i).unrank(j);
  }
}
