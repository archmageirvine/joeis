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

  private Z[] count(final int n) {
    final Z[] result = new Z[n + 1];
    final Z[] product = new Z[n + 1];
    final Z[] required = new Z[n + 1];
    Arrays.fill(result, Z.ZERO);
    Arrays.fill(product, Z.ZERO);
    product[0] = Z.ONE;
    int lo = 1;
    int hi = 0;
    for (int min = 1; min <= n; ++min) {
      final long max = mBound.applyAsLong(min);
      if (max < min) {
        continue;
      }
      if (min > n / 2) {
        if (!mExact || max == min) {
          result[min] = result[min].add(Z.ONE);
        }
        continue;
      }
      if (mExact && max > n - min && max != min) {
        continue;
      }
      final int limit = n - min;
      final int upper = (int) Math.min(limit, mExact ? max - 1 : max);
      while (lo <= hi && lo <= min) {
        update(product, lo++, limit, false);
      }
      lo = min + 1;
      hi = Math.max(hi, min);
      while (hi < upper) {
        update(product, ++hi, limit, true);
      }
      if (mMinCap == 0 && (!mExact || max == min)) {
        // Multiply by x^min/(1 - x^min) without visiting each shift separately.
        for (int j = min; j <= n; ++j) {
          final int k = j - min;
          required[j] = k < min ? product[k] : product[k].add(required[k]);
          if (!required[j].isZero()) {
            result[j] = result[j].add(required[j]);
          }
        }
        continue;
      }
      for (int r = 1; r <= countLimit(n, min, mMinCap); ++r) {
        final int shift = r * min;
        if (!mExact || max == min) {
          addShift(result, product, shift);
        } else {
          for (int s = 1; s <= countLimit(n - shift, (int) max, mCap); ++s) {
            addShift(result, product, shift + s * (int) max);
          }
        }
      }
    }
    return result;
  }

  /**
   * Count qualifying nonempty partitions.
   * @param n integer being partitioned
   * @return the count
   */
  public Z a(final long n) {
    if (n >= mCounts.length) {
      mCounts = count(Math.max(Math.toIntExact(n), Math.multiplyExact(2, mCounts.length - 1)));
    }
    return mCounts[Math.toIntExact(n)];
  }
}
