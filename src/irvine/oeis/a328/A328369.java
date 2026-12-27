package irvine.oeis.a328;

import java.util.Map;
import java.util.TreeMap;
import irvine.math.z.Z;
import irvine.oeis.ProgressionPartitionRows;
import irvine.oeis.Sequence1;

/**
 * A328369 Numbers without repeated parts in their partitions into consecutive parts.
 * @author Gregory Morse
 */
public class A328369 extends Sequence1 {

  private long mN = 0;

  private boolean disjoint(final long n) {
    final TreeMap<Long, Long> ranges = new TreeMap<>();
    for (long k = 1; k * (k + 1) / 2 <= n; ++k) {
      final long first = ProgressionPartitionRows.first(n, k, 1);
      if (first > 0) {
        final long last = first + k - 1;
        final Map.Entry<Long, Long> lower = ranges.floorEntry(first);
        final Long upper = ranges.ceilingKey(first);
        if (lower != null && lower.getValue() >= first || upper != null && upper <= last) {
          return false;
        }
        ranges.put(first, last);
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (!disjoint(++mN)) {
      // Try the next total.
    }
    return Z.valueOf(mN);
  }
}
