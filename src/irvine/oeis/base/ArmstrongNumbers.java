package irvine.oeis.base;

import java.util.Arrays;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Positive numbers equal to the sum of their digits raised to the number of digits.
 * @author Gregory Morse
 */
public class ArmstrongNumbers extends FiniteSequence {

  private static final class Search {
    private final int mBase;
    private final int[] mCounts;
    private final Z[] mPowers;
    private final Set<Z> mValues = new TreeSet<>();
    private Z mLower = Z.ONE;
    private Z mUpper;
    private final long[] mLeading;
    private final long[] mTrailing;
    private final long mModulus;
    private long mPlace;
    private int mError;
    private int mLength;

    private Search(final int base) {
      mBase = base;
      mCounts = new int[base];
      mPowers = new Z[base];
      mLeading = new long[base];
      mTrailing = new long[base];
      mModulus = Z.valueOf(base).pow(15).longValueExact();
    }

    private void check() {
      Z sum = Z.ZERO;
      for (int d = 1; d < mBase; ++d) {
        sum = sum.add(mPowers[d].multiply(mCounts[d]));
      }
      final int[] counts = new int[mBase];
      for (final char c : sum.toString(mBase).toCharArray()) {
        ++counts[c - '0'];
      }
      if (Arrays.equals(mCounts, counts)) {
        mValues.add(sum);
      }
    }

    private void search(final int digit, final int left, final long sum, final long tail) {
      final long high = sum + mLeading[digit] * left + mError;
      if (high < mPlace || sum >= mBase * mPlace) {
        return;
      }
      // Every possible sum has the same leading digits up to the first
      // disagreement of the bounds. Their multiplicities must be feasible.
      final int[] used = new int[mBase];
      int free = left;
      int remaining = mLength;
      for (long place = mPlace; place > 0 && sum / place == high / place; place /= mBase) {
        --remaining;
        final int d = (int) (sum / place % mBase);
        ++used[d];
        if (d > digit ? used[d] > mCounts[d] : --free < 0) {
          return;
        }
      }
      if (digit == 0 || left == 0) {
        mCounts[0] = left;
        Arrays.fill(mCounts, 1, digit + 1, 0);
        long suffix = tail % mModulus;
        if (used[0] > left) {
          return;
        }
        // Check the disjoint suffix against the same digit budget.
        for (int k = 0; k < Math.min(remaining, 15); ++k) {
          final int d = (int) (suffix % mBase);
          if (++used[d] > mCounts[d]) {
            return;
          }
          suffix /= mBase;
        }
        check();
        return;
      }
      // The common prefix forces a minimum number of copies of this digit.
      final int minimum = used[digit];
      for (int i = minimum; i <= minimum + free; ++i) {
        mCounts[digit] = i;
        search(digit - 1, left - i, sum + i * mLeading[digit], tail + i * mTrailing[digit]);
      }
    }

    private Set<Z> values() {
      for (int n = 1; ; ++n) {
        mLength = n;
        mUpper = mLower.multiply(mBase);
        for (int d = 0; d < mBase; ++d) {
          mPowers[d] = Z.valueOf(d).pow(n);
        }
        // Once n*(base-1)^n falls below base^(n-1), the ratio keeps decreasing.
        if (mPowers[mBase - 1].multiply(n).compareTo(mLower) < 0) {
          return mValues;
        }
        // Keep 15 leading places. Rounding down n summands loses less
        // than n units in the last retained place. Check survivors exactly.
        final Z scale = Z.valueOf(mBase).pow(Math.max(0, n - 15));
        mPlace = mLower.divide(scale).longValueExact();
        mError = scale.equals(Z.ONE) ? 0 : n - 1;
        for (int d = 0; d < mBase; ++d) {
          mLeading[d] = mPowers[d].divide(scale).longValueExact();
          mTrailing[d] = mPowers[d].mod(mModulus);
        }
        search(mBase - 1, n, 0, 0);
        mLower = mUpper;
      }
    }
  }

  /**
   * Construct the sequence.
   * @param base digit base (2 through 10)
   * @param convert write the digits in the specified base
   */
  protected ArmstrongNumbers(final int base, final boolean convert) {
    super(1, FINITE, new Z[0]);
    if (base < 2 || base > 10) {
      throw new IllegalArgumentException();
    }
    for (final Z n : new Search(base).values()) {
      add(convert ? new Z(n.toString(base)) : n);
    }
  }
}
