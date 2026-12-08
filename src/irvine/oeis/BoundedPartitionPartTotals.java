package irvine.oeis;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Total parts in partitions by maximum multiplicity.
 * @author Gregory Morse
 */
public final class BoundedPartitionPartTotals {

  private final ArrayList<Z> mPartitions = new ArrayList<>();
  private final ArrayList<Long> mDivisors = new ArrayList<>();
  private final ArrayList<Z> mTotals = new ArrayList<>();
  private final ArrayList<Long> mCorrection = new ArrayList<>();

  /**
   * Construct the coefficient caches.
   */
  public BoundedPartitionPartTotals() {
    mPartitions.add(Z.ONE);
    mDivisors.add(0L);
    mTotals.add(Z.ZERO);
    mCorrection.add(0L);
  }

  private static long pentagonal(final long k) {
    return k * (3 * k - 1) / 2;
  }

  private void prepare(final int n) {
    for (int j = mTotals.size(); j <= n; ++j) {
      mPartitions.add(Functions.PARTITIONS.z(j));
      mDivisors.add(Functions.SIGMA0.l(j));
      Z total = Z.ZERO;
      for (int k = 1; k <= j; ++k) {
        total = total.add(mPartitions.get(j - k).multiply(mDivisors.get(k)));
      }
      mTotals.add(total);
    }
  }

  private long correction(final int n) {
    // Coefficients of Euler's product times the divisor-count series.
    for (int j = mCorrection.size(); j <= n; ++j) {
      long total = mDivisors.get(j);
      for (long k = 1, e; (e = pentagonal(k)) <= j; ++k) {
        long pair = mDivisors.get(j - (int) e);
        if (e + k <= j) {
          pair += mDivisors.get(j - (int) (e + k));
        }
        total += (k & 1) == 0 ? pair : -pair;
      }
      mCorrection.add(total);
    }
    return mCorrection.get(n);
  }

  /**
   * Count the parts across all partitions with no multiplicity above the cap.
   * @param n integer being partitioned
   * @param cap greatest allowed multiplicity
   * @return the total number of parts
   */
  public Z atMost(final int n, final int cap) {
    if (cap <= 0 || n <= 0) {
      return Z.ZERO;
    }
    prepare(n);
    Z total = mTotals.get(n);
    for (long k = 1, e; (e = pentagonal(k)) <= n / (cap + 1L); ++k) {
      final long step = cap + 1L;
      Z pair = mTotals.get(n - (int) (e * step));
      if (e + k <= n / step) {
        pair = pair.add(mTotals.get(n - (int) ((e + k) * step)));
      }
      total = (k & 1) == 0 ? total.add(pair) : total.subtract(pair);
    }
    // Marking every part by y and differentiating the bounded product at y=1
    // gives P(x) E(x^(cap+1)) (D(x) - (cap+1) D(x^(cap+1))).
    Z subtract = Z.ZERO;
    final long step = cap + 1L;
    for (int j = 1; j <= n / step; ++j) {
      final long c = correction(j);
      if (c != 0) {
        subtract = subtract.add(mPartitions.get(n - (int) (step * j)).multiply(c));
      }
    }
    return total.subtract(subtract.multiply(step));
  }

  /**
   * Count the parts across partitions with the specified largest multiplicity.
   * @param n integer being partitioned
   * @param multiplicity largest multiplicity
   * @return the total number of parts
   */
  public Z exactly(final int n, final int multiplicity) {
    return atMost(n, multiplicity).subtract(atMost(n, multiplicity - 1));
  }
}
