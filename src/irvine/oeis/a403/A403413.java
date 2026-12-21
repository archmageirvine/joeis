package irvine.oeis.a403;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403413 Number of 2-dimensional accelerating lattice walks of n-1 steps starting at (0, 0) and ending at (n, n), where the j-th step is chosen from {(0, 0), (j, 0), (-j, 0), (0, j), (0, -j)}.
 * @author Sean A. Irvine
 */
public class A403413 extends Sequence0 {

  private static void add(final Map<Long, Z> map, final long key, final Z value) {
    final Z old = map.get(key);
    map.put(key, old == null ? value : old.add(value));
  }

  private int mN = -1;

  @Override
  public Z next() {
    ++mN;
    // Maximum absolute coordinate displacement.
    final long offset = (long) mN * (mN - 1) / 2;
    final long width = 2 * offset + 1;
    // Encode a pair (x,y) as a single nonnegative long.
    final long target = (mN + offset) * width + mN + offset;
    Map<Long, Z> dp = new HashMap<>();
    dp.put(offset * width + offset, Z.ONE);
    for (int j = 1; j < mN; ++j) {
      final Map<Long, Z> ndp = new HashMap<>();
      final long remaining = offset - (long) j * (j + 1) / 2;
      for (final Map.Entry<Long, Z> entry : dp.entrySet()) {
        final long key = entry.getKey();
        final long x = key / width - offset;
        final long y = key % width - offset;
        final Z count = entry.getValue();
        // Manhattan-distance pruning.
        if (Math.abs(mN - x) + Math.abs(mN - y) > remaining + j) {
          continue;
        }
        // Stay in place.
        add(ndp, key, count);
        // Move horizontally.
        add(ndp, (x + j + offset) * width + y + offset, count);
        add(ndp, (x - j + offset) * width + y + offset, count);
        // Move vertically.
        add(ndp, (x + offset) * width + y + j + offset, count);
        add(ndp, (x + offset) * width + y - j + offset, count);
      }
      dp = ndp;
    }
    return dp.getOrDefault(target, Z.ZERO);
  }
}
