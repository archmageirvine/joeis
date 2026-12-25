package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts decimal words by length and digit sum.
 * @author Gregory Morse
 */
public class DecimalSumCounts extends AbstractSequence {

  /** Statistic selected from the digit-sum distribution. */
  protected enum Type {
    /** Equal odd-position and even-position sums, with leading zeros allowed. */
    ALTERNATING,
    /** Prime digit sum. */
    PRIME,
    /** Central digit sum. */
    CENTRAL,
    /** Arithmetic mean equal to digital root. */
    MEAN_ROOT,
    /** All positive digit-sum counts in order. */
    ROWS,
    /** The count of numbers in a repunit-bounded digit-sum row. */
    REPUNIT_COUNT,
    /** Repunit-bounded digit-sum rows. */
    REPUNIT_ROWS
  }

  private final Type mType;
  private int mN = 0;
  private int mColumn = 0;
  private Z[] mAll = {Z.ONE};
  private Z[] mPrevious = new Z[0];
  private Z mRepunitCount = Z.ONE;
  private Z mRank = Z.ZERO;
  private boolean mFirst = true;
  private boolean[] mPrime = new boolean[0];

  /**
   * Construct the sequence.
   * @param offset flat offset
   * @param type selected statistic
   */
  protected DecimalSumCounts(final int offset, final Type type) {
    super(offset);
    mType = type;
  }

  private void updateDistribution() {
    ++mN;
    mPrevious = mAll;
    mAll = new Z[mPrevious.length + 9];
    Z window = Z.ZERO;
    for (int k = 0; k < mAll.length; ++k) {
      if (k < mPrevious.length) {
        window = window.add(mPrevious[k]);
      }
      if (k >= 10) {
        window = window.subtract(mPrevious[k - 10]);
      }
      mAll[k] = window;
    }
  }

  private Z positive(final int sum) {
    return sum < mPrevious.length ? mAll[sum].subtract(mPrevious[sum]) : mAll[sum];
  }

  private static Z words(final int length, final int sum) {
    if (sum < 0 || sum > 9L * length) {
      return Z.ZERO;
    }
    if (length == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int j = 0; j <= sum / 10; ++j) {
      total = total.signedAdd((j & 1) == 0, Binomial.binomial(length, j)
        .multiply(Binomial.binomial((long) sum - 10L * j + length - 1, length - 1)));
    }
    return total;
  }

  private static Z unrank(final int length, final int total, final Z index) {
    Z rank = index;
    Z result = Z.ZERO;
    int sum = total;
    for (int n = length - 1; n >= 0; --n) {
      for (int digit = 0; digit <= 9; ++digit) {
        final Z count = words(n, sum - digit);
        if (rank.compareTo(count) < 0) {
          result = result.multiply(10).add(digit);
          sum -= digit;
          break;
        }
        rank = rank.subtract(count);
      }
    }
    return result;
  }

  private Z repunit() {
    if (mType == Type.REPUNIT_COUNT) {
      if (!mFirst) {
        mRepunitCount = mRepunitCount.add(words(mN, mN + 1));
        ++mN;
      }
      mFirst = false;
      return mRepunitCount;
    }
    if (mRank.equals(mRepunitCount)) {
      mRepunitCount = mRepunitCount.add(words(mN, mN + 1));
      ++mN;
      mRank = Z.ZERO;
    }
    final Z result = unrank(mN, mN, mRank);
    mRank = mRank.add(1);
    return result;
  }

  private void sieve() {
    if (mPrime.length < mAll.length) {
      mPrime = new boolean[Math.max(mAll.length, 2 * mPrime.length)];
      Arrays.fill(mPrime, 2, mPrime.length, true);
      for (int p = 2; (long) p * p < mPrime.length; ++p) {
        if (mPrime[p]) {
          for (int k = p * p; k < mPrime.length; k += p) {
            mPrime[k] = false;
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (mType == Type.REPUNIT_COUNT || mType == Type.REPUNIT_ROWS) {
      return repunit();
    }
    if (mType == Type.ROWS && mColumn < 9 * mN) {
      return positive(++mColumn);
    }
    updateDistribution();
    switch (mType) {
      case ROWS:
        mColumn = 1;
        return positive(1);
      case ALTERNATING:
        return mAll[9 * (mN / 2)];
      case CENTRAL:
        return positive((9 * mN + 1) / 2);
      case MEAN_ROOT:
        if (mN == 1) {
          return Z.TEN;
        }
        Z sum = Z.ZERO;
        for (int d = 1; d <= 9; ++d) {
          if ((mN - 1L) * d % 9 == 0) {
            sum = sum.add(positive(mN * d));
          }
        }
        return sum;
      default:
        sieve();
        Z count = Z.ZERO;
        for (int k = 2; k < mAll.length; ++k) {
          if (mPrime[k]) {
            count = count.add(positive(k));
          }
        }
        return count;
    }
  }
}
