package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a008.A008284;

/**
 * Counts of distinct partitions with restrictions by parity.
 * @author Gregory Morse
 */
public final class DistinctParityCounts {

  private final A008284 mPartitions = new A008284();
  private final ArrayList<Z> mOdd = new ArrayList<>();
  private final Map<Long, ArrayList<Z>> mPairs = new HashMap<>();

  private static Z distinct(final int n) {
    return Functions.DISTINCT_PARTITIONS.z(n);
  }

  private Z odd(final int n) {
    // Divide the unrestricted distinct-part series by its even-part series.
    while (mOdd.size() <= n) {
      final int k = mOdd.size();
      Z count = distinct(k);
      for (int j = 1; 2 * j <= k; ++j) {
        count = count.subtract(distinct(j).multiply(mOdd.get(k - 2 * j)));
      }
      mOdd.add(count);
    }
    return mOdd.get(n);
  }

  private Z restricted(final int n, final int k) {
    return k == 0 ? (n == 0 ? Z.ONE : Z.ZERO) : mPartitions.a((long) n + k, k);
  }

  Z count(final int n, final int k, final boolean even) {
    final long minimum = (long) k * (even ? k + 1L : k);
    if (minimum > n || (!even && (n - minimum) % 2 != 0)) {
      return Z.ZERO;
    }
    final int r = n - (int) minimum;
    Z total = Z.ZERO;
    for (int j = 0; 2 * j <= r; ++j) {
      final Z remainder = even ? odd(r - 2 * j) : distinct(r / 2 - j);
      total = total.add(remainder.multiply(restricted(j, k)));
    }
    return total;
  }

  Z weight(final int n, final int k, final boolean even) {
    final int evenSum = even ? k : n - k;
    return (evenSum & 1) == 0 ? distinct(evenSum / 2).multiply(odd(n - evenSum)) : Z.ZERO;
  }

  private Z paired(final int n, final int first, final int second) {
    final int a = Math.min(first, second);
    final int b = Math.max(first, second);
    if (a == 0) {
      return restricted(n, b);
    }
    final long key = ((long) a << 32) + b;
    final ArrayList<Z> row = mPairs.computeIfAbsent(key, k -> new ArrayList<>());
    while (row.size() <= n) {
      final int k = row.size();
      final Z c = paired(k, a - 1, b);
      row.add(k < a ? c : c.add(row.get(k - a)));
    }
    return row.get(n);
  }

  Z difference(final int n, final int d) {
    Z count = Z.ZERO;
    for (int e = Math.max(0, -d), o = e + d; ; ++e, ++o) {
      // Remove the smallest possible odd and even staircases.
      final long minimum = (long) o * o + (long) e * (e + 1L);
      if (minimum > n) {
        return count;
      }
      final int r = n - (int) minimum;
      if ((r & 1) == 0) {
        count = count.add(paired(r / 2, o, e));
      }
    }
  }

  Z markedOddSizes(final int n, final int k) {
    // Choose k distinct odd sizes and remove one copy of each. The
    // remaining parts form an unrestricted odd partition.
    final int r = n - k * k;
    Z total = Z.ZERO;
    for (int j = 0; 2 * j <= r; ++j) {
      total = total.add(distinct(r - 2 * j).multiply(restricted(j, k)));
    }
    return total;
  }
}
