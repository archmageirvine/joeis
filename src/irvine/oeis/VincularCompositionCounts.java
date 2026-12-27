package irvine.oeis;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Count compositions avoiding selected three-letter vincular patterns.
 * @author Gregory Morse
 */
public final class VincularCompositionCounts {

  private VincularCompositionCounts() {
  }

  /**
   * Expand the product for compositions avoiding 12-3 or 23-1.
   * Each factor is the geometric series of maximal monotone runs with
   * a specified leader. The nonleader parts form an ordinary partition.
   * @param limit largest weight to compute
   * @param larger allow only larger nonleader parts, otherwise smaller
   * @return counts from weight zero through the limit
   */
  public static Z[] avoidance(final int limit, final boolean larger) {
    final Z[] counts = new Z[limit + 1];
    final Z[] partitions = new Z[limit + 1];
    Arrays.fill(counts, Z.ZERO);
    Arrays.fill(partitions, Z.ZERO);
    counts[0] = Z.ONE;
    partitions[0] = Z.ONE;
    for (int step = 1; step <= limit; ++step) {
      final int leader = larger ? limit + 1 - step : step;
      for (int n = leader; n <= limit; ++n) {
        for (int j = 0; j <= n - leader; ++j) {
          if (!partitions[j].isZero()) {
            counts[n] = counts[n].add(partitions[j].multiply(counts[n - leader - j]));
          }
        }
      }
      for (int n = leader; n <= limit; ++n) {
        partitions[n] = partitions[n].add(partitions[n - leader]);
      }
    }
    return counts;
  }

  /**
   * Count compositions avoiding both 23-1 and 1-32.
   * @param n weight of the composition
   * @return count including the empty composition for n=0
   */
  public static Z joint(final int n) {
    return joint(n, 0, 0, 0, n + 1L, new HashMap<>());
  }

  private static Z joint(final int n, final int last, final int min, final int peak,
                         final long base, final Map<Long, Z> cache) {
    if (n == 0) {
      return Z.ONE;
    }
    final long key = ((n * base + last) * base + min) * base + peak;
    final Z old = cache.get(key);
    if (old != null) {
      return old;
    }
    Z total = Z.ZERO;
    for (int part = Math.max(1, peak); part <= n; ++part) {
      // The largest lower member of a completed ascent is the threshold
      // for 23-1; the preceding minimum is the threshold for 1-32.
      if (last == 0 || last <= part || part <= min) {
        total = total.add(joint(n - part, part, last == 0 ? part : Math.min(min, part),
          part > last ? Math.max(last, peak) : peak, base, cache));
      }
    }
    cache.put(key, total);
    return total;
  }
}
