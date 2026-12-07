package irvine.factor.util;

import java.util.ArrayList;
import java.util.List;
import java.util.NavigableSet;
import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Distinct subset sums of the divisors of a positive integer.
 * @author Gregory Morse
 */
public final class DivisorSubsetSums {

  // Switch representations for large sums; this is not a bound on the inputs.
  private static final Z PACKED_LIMIT = Z.valueOf(4_000_000);
  private final List<Z> mDivisors = new ArrayList<>();
  private final Z mTotal;

  private DivisorSubsetSums(final Z n) {
    Z total = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      mDivisors.add(d);
      total = total.add(d);
    }
    mTotal = total;
  }

  private Z packed() {
    Z sums = Z.ONE;
    for (final Z d : mDivisors) {
      sums = sums.or(sums.shiftLeft(d.intValueExact()));
    }
    return sums;
  }

  private NavigableSet<Z> sparse(final Z limit) {
    final NavigableSet<Z> sums = new TreeSet<>();
    sums.add(Z.ZERO);
    for (final Z d : mDivisors) {
      if (d.compareTo(limit) <= 0) {
        final List<Z> shifted = new ArrayList<>();
        for (final Z s : sums.headSet(limit.subtract(d), true)) {
          shifted.add(s.add(d));
        }
        sums.addAll(shifted);
      }
    }
    return sums;
  }

  /**
   * Count distinct nonzero sums of subsets of the divisors.
   * @param n positive integer
   * @return the number of sums
   */
  public static Z count(final Z n) {
    final DivisorSubsetSums d = new DivisorSubsetSums(n);
    return Z.valueOf(d.mTotal.compareTo(PACKED_LIMIT) <= 0
      ? d.packed().bitCount() - 1L : d.sparse(d.mTotal).size() - 1L);
  }

  /**
   * Find the minimum imbalance when partitioning the divisors into two parts.
   * @param n positive integer
   * @return the minimum absolute difference of the two totals
   */
  public static Z deficiency(final Z n) {
    final DivisorSubsetSums d = new DivisorSubsetSums(n);
    final Z twiceLargest = n.multiply2();
    if (d.mTotal.compareTo(twiceLargest) <= 0) {
      // The best partition has the largest divisor alone on one side.
      return twiceLargest.subtract(d.mTotal);
    }
    final Z half = d.mTotal.divide2();
    final Z best;
    if (d.mTotal.compareTo(PACKED_LIMIT) <= 0) {
      final Z mask = Z.ONE.shiftLeft(half.intValueExact() + 1).subtract(1);
      best = Z.valueOf(d.packed().and(mask).bitLength() - 1);
    } else {
      best = d.sparse(half).last();
    }
    return d.mTotal.subtract(best.multiply2());
  }
}
