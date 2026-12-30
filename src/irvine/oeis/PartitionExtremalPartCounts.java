package irvine.oeis;

import java.util.Arrays;
import java.util.function.IntToLongFunction;

import irvine.math.z.Z;

/**
 * Partitions with restrictions on multiplicity and on the maximum part
 * as a function of the minimum part.
 * @author Gregory Morse
 */
public final class PartitionExtremalPartCounts {

  private final int mCap;
  private final int mMinCap;
  private final IntToLongFunction mBound;
  private final boolean mExact;
  private Z[] mCounts = {Z.ZERO};
  private Block mPending;

  /**
   * Construct the counter.
   * @param cap multiplicity limit for all parts except the minimum, or zero for no limit
   * @param minCap multiplicity limit for the minimum part, or zero for no limit
   * @param bound nondecreasing function giving the bound on the maximum part
   * @param exact whether the maximum must equal the bound
   */
  public PartitionExtremalPartCounts(final int cap, final int minCap, final IntToLongFunction bound, final boolean exact) {
    mCap = cap;
    mMinCap = minCap;
    mBound = bound;
    mExact = exact;
  }

  private int countLimit(final int n, final int p, final int cap) {
    return cap == 0 ? n / p : Math.min(cap, n / p);
  }

  private void update(final Z[] product, final int part, final int limit, final boolean add) {
    final long cut = mCap == 0 ? limit + 1L : (mCap + 1L) * part;
    // Update the interval product by (1 - x^cut)/(1 - x^part), or its reciprocal.
    if (add) {
      for (int j = part; j <= limit; ++j) {
        product[j] = product[j].add(product[j - part]);
      }
      for (int j = limit; j >= cut; --j) {
        product[j] = product[j].subtract(product[j - (int) cut]);
      }
    } else {
      for (int j = limit; j >= part; --j) {
        product[j] = product[j].subtract(product[j - part]);
      }
      for (long j = cut; j <= limit; ++j) {
        product[(int) j] = product[(int) j].add(product[(int) (j - cut)]);
      }
    }
  }

  private void addShift(final Z[] result, final Z[] product, final int shift) {
    for (int n = shift; n < result.length; ++n) {
      if (!product[n - shift].isZero()) {
        result[n] = result[n].add(product[n - shift]);
      }
    }
  }

  // Spread the next doubling over requests for the current block.
  private final class Block {
    private final int mN;
    private final Z[] mResult;
    private final Z[] mProduct;
    private final Z[] mRequired;
    private int mLo = 1;
    private int mHi;
    private int mMin;

    private Block(final int n) {
      mN = n;
      mResult = new Z[n + 1];
      mProduct = new Z[n + 1];
      mRequired = new Z[n + 1];
      Arrays.fill(mResult, Z.ZERO);
      Arrays.fill(mProduct, Z.ZERO);
      mProduct[0] = Z.ONE;
    }

    private void advance(final int end) {
      while (mMin < end) {
        final int min = ++mMin;
        final long max = mBound.applyAsLong(min);
        if (max < min) {
          continue;
        }
        if (min > mN / 2) {
          if (!mExact || max == min) {
            mResult[min] = mResult[min].add(Z.ONE);
          }
          continue;
        }
        if (mExact && max > mN - min && max != min) {
          continue;
        }
        final int limit = mN - min;
        final int upper = (int) Math.min(limit, mExact ? max - 1 : max);
        while (mLo <= mHi && mLo <= min) {
          update(mProduct, mLo++, limit, false);
        }
        mLo = min + 1;
        mHi = Math.max(mHi, min);
        while (mHi < upper) {
          update(mProduct, ++mHi, limit, true);
        }
        if (mMinCap == 0 && (!mExact || max == min)) {
          // Multiply by x^min/(1 - x^min) without visiting each shift separately.
          for (int j = min; j <= mN; ++j) {
            final int k = j - min;
            mRequired[j] = k < min ? mProduct[k] : mProduct[k].add(mRequired[k]);
            if (!mRequired[j].isZero()) {
              mResult[j] = mResult[j].add(mRequired[j]);
            }
          }
          continue;
        }
        for (int r = 1; r <= countLimit(mN, min, mMinCap); ++r) {
          final int shift = r * min;
          if (!mExact || max == min) {
            addShift(mResult, mProduct, shift);
          } else {
            for (int s = 1; s <= countLimit(mN - shift, (int) max, mCap); ++s) {
              addShift(mResult, mProduct, shift + s * (int) max);
            }
          }
        }
      }
    }
  }

  /**
   * Count qualifying nonempty partitions.
   * @param n integer being partitioned
   * @return the count
   */
  public Z a(final long n) {
    final int index = Math.toIntExact(n);
    if (index >= mCounts.length) {
      if (mPending == null || index > mPending.mN) {
        mPending = new Block(index);
      }
      mPending.advance(mPending.mN);
      mCounts = mPending.mResult;
      mPending = null;
    }
    final int limit = mCounts.length - 1;
    // Start the next block only in the final quarter, to limit speculative work.
    final int remaining = limit - index;
    if (4L * remaining < limit) {
      if (mPending == null) {
        mPending = new Block(Math.multiplyExact(2, limit));
      }
      mPending.advance(mPending.mN - 8 * remaining);
    }
    return mCounts[index];
  }
}
