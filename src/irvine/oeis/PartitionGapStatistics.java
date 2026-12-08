package irvine.oeis;

import java.util.Arrays;

import irvine.math.MemoryFunctionInt2;
import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;

/**
 * Counts and weighted sums for partitions specified by minimum and adjacent gaps.
 * @author Gregory Morse
 */
public final class PartitionGapStatistics {

  /** Allowed adjacent gaps in the ordered parts. */
  public enum Gaps { FLAT, UNRESTRICTED, STRICT }

  /** Statistic to sum over the qualifying partitions. */
  public enum Weight { COUNT, LENGTH, MINIMUM, RANGE, MAXIMUM }

  private final Gaps mGaps;
  private final Weight mWeight;
  private final int mEven;
  private final int mOdd;
  private Z[] mTotals = {Z.ZERO};

  private final MemoryFunctionInt2<Z> mSubsets = new MemoryFunctionInt2<>() {
    @Override
    protected Z compute(final int n, final int k) {
      return n == 0 ? Z.ONE : k == 0 ? Z.ZERO : subset(n, k - 1).add(subset(n - k, k - 1));
    }
  };

  private final MemoryFunctionInt3<Z> mRanges = new MemoryFunctionInt3<>() {
    @Override
    protected Z compute(final int n, final int k, final int d) {
      if (d == 0) {
        return n == 0 ? Z.ONE : Z.ZERO;
      }
      return k == 0 ? Z.ZERO
        : gapCoefficient(n, k - 1, d).add(gapCoefficient(n - k, mGaps == Gaps.FLAT ? k - 1 : k, d - 1));
    }
  };

  /**
   * Create a partition statistic.
   * @param gaps allowed adjacent gaps
   * @param weight statistic to add for each partition
   * @param even multiplier for partitions with even length
   * @param odd multiplier for partitions with odd length
   */
  public PartitionGapStatistics(final Gaps gaps, final Weight weight, final int even, final int odd) {
    mGaps = gaps;
    mWeight = weight;
    mEven = even;
    mOdd = odd;
  }

  private Z subset(final int n, final int k) {
    return n < 0 || 2L * n > (long) k * (k + 1L) ? Z.ZERO : mSubsets.get(n, Math.min(n, k));
  }

  private Z gapCoefficient(final int n, final int k, final int d) {
    return n < d || n > (long) d * k || (mGaps == Gaps.FLAT && (d > k || n < (long) d * (d + 1L) / 2))
      ? Z.ZERO : mRanges.get(n, Math.min(n, k), d);
  }

  /**
   * Count flat partitions with the specified length.
   * @param n total size
   * @param k number of parts
   * @return the count
   */
  public Z byLength(final int n, final int k) {
    Z result = Z.ZERO;
    for (int w = n - k; k > 0 && w >= 0; w -= k) {
      result = result.add(subset(w, k - 1));
    }
    return result;
  }

  /**
   * Count flat partitions with the specified minimum.
   * @param n total size
   * @param m minimum part
   * @return the count
   */
  public Z byMinimum(final int n, final int m) {
    Z result = Z.ZERO;
    for (int k = 1; m > 0 && k <= n / m; ++k) {
      result = result.add(subset(n - k * m, k - 1));
    }
    return result;
  }

  /**
   * Count flat or unrestricted partitions with the specified range.
   * @param n total size
   * @param d difference between largest and smallest part
   * @return the count
   */
  public Z byRange(final int n, final int d) {
    Z result = Z.ZERO;
    for (int k = mGaps == Gaps.FLAT ? d + 1 : 1; k <= n - d; ++k) {
      for (int w = n - k; w >= d; w -= k) {
        result = result.add(gapCoefficient(w, k - 1, d));
      }
    }
    return result;
  }

  /**
   * Count partitions in which every adjacent gap has the same specified size.
   * @param n total size
   * @param gap nonnegative common difference
   * @return the count
   */
  public static Z equalGaps(final long n, final int gap) {
    long count = 0;
    for (long k = 1, remaining = n; k <= remaining; remaining -= gap * k, ++k) {
      if (remaining % k == 0) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }

  private static Z[] zeros(final int n) {
    final Z[] a = new Z[n + 1];
    Arrays.fill(a, Z.ZERO);
    return a;
  }

  private static Z signed(final Z n, final int sign) {
    return sign == 1 ? n : sign == -1 ? n.negate() : Z.ZERO;
  }

  private void addLargeLengths(final Z[] result, final Z[] gaps, final Z[] ranges) {
    // For k > n/2 the minimum is 1 and n-k < k, so the gap bound k-1
    // no longer matters. Sum these terms by parity using prefix sums.
    final Z[] sum = {Z.ZERO, Z.ZERO};
    final Z[] moments = {Z.ZERO, Z.ZERO};
    int r = -1;
    for (int n = 1; n < result.length; ++n) {
      while (r < (n - 1) / 2) {
        final int p = ++r & 1;
        switch (mWeight) {
          case LENGTH:
            moments[p] = moments[p].add(gaps[r].multiply(r));
            sum[p] = sum[p].add(gaps[r]);
            break;
          case MAXIMUM:
            sum[p] = sum[p].add(gaps[r]).add(ranges[r]);
            break;
          case RANGE:
            sum[p] = sum[p].add(ranges[r]);
            break;
          default:
            sum[p] = sum[p].add(gaps[r]);
            break;
        }
      }
      for (int p = 0; p < 2; ++p) {
        final Z value = mWeight == Weight.LENGTH ? sum[p].multiply(n).subtract(moments[p]) : sum[p];
        result[n] = result[n].add(signed(value, ((n ^ p) & 1) == 0 ? mEven : mOdd));
      }
    }
  }

  private Z[] totals(final int n) {
    final Z[] result = zeros(n);
    final Z[] gaps = zeros(n);
    final Z[] ranges = zeros(n);
    final Z[] count = zeros(n);
    final Z[] statistic = zeros(n);
    final boolean needRange = mWeight == Weight.RANGE || mWeight == Weight.MAXIMUM;
    final boolean needMinimum = mWeight == Weight.MINIMUM || mWeight == Weight.MAXIMUM;
    gaps[0] = Z.ONE;
    for (int k = 1; k <= n / 2 || (mGaps == Gaps.STRICT && k <= n); ++k) {
      final long minimum = k + (mGaps == Gaps.STRICT ? (long) k * (k - 1) / 2 : 0);
      if (minimum > n) {
        break;
      }
      final int shift = (int) minimum;
      final int limit = n - shift;
      final int sign = (k & 1) == 0 ? mEven : mOdd;
      if (sign != 0) {
        for (int j = 0; j <= limit; ++j) {
          final Z prior = j < k ? Z.ZERO : count[j - k];
          count[j] = gaps[j].add(prior);
          final Z value;
          if (needRange) {
            statistic[j] = ranges[j].add(j < k ? Z.ZERO : statistic[j - k]);
            if (mGaps == Gaps.STRICT) {
              statistic[j] = statistic[j].add(gaps[j].multiply(k - 1L));
            }
            if (needMinimum) {
              statistic[j] = statistic[j].add(prior);
            }
            value = needMinimum ? statistic[j].add(count[j]) : statistic[j];
          } else if (needMinimum) {
            statistic[j] = count[j].add(j < k ? Z.ZERO : statistic[j - k]);
            value = statistic[j];
          } else {
            value = mWeight == Weight.LENGTH ? count[j].multiply(k) : count[j];
          }
          if (mGaps == Gaps.STRICT || j >= k) {
            result[j + shift] = result[j + shift].add(signed(value, sign));
          }
        }
      }
      // Introduce the next labelled gap, of weight k per unit.
      final int degree = mGaps == Gaps.STRICT ? limit : Math.max(n / 2, limit - 1);
      if (mGaps == Gaps.FLAT) {
        for (int j = degree; j >= k; --j) {
          if (needRange) {
            ranges[j] = ranges[j].add(ranges[j - k]).add(gaps[j - k]);
          }
          gaps[j] = gaps[j].add(gaps[j - k]);
        }
      } else {
        for (int j = k; j <= degree; ++j) {
          if (needRange) {
            ranges[j] = ranges[j].add(ranges[j - k]).add(gaps[j - k]);
          }
          gaps[j] = gaps[j].add(gaps[j - k]);
        }
      }
    }
    if (mGaps != Gaps.STRICT) {
      addLargeLengths(result, gaps, ranges);
    }
    return result;
  }

  /**
   * Sum the configured statistic over partitions of the given size.
   * @param n total size
   * @return the sum for nonempty partitions
   */
  public Z a(final long n) {
    if (n >= mTotals.length) {
      final int old = mTotals.length - 1;
      mTotals = totals(Math.max(Math.toIntExact(n), Math.addExact(old, (old + 1) / 2)));
    }
    return mTotals[Math.toIntExact(n)];
  }
}
