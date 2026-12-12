package irvine.oeis;

import java.util.LinkedHashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Counts independent vertex sets on triangular grids with a distance exclusion.
 * @author Gregory Morse
 */
public class TriangularGridIndependentSets extends Sequence0 {

  private static final int CACHE_SIZE = 300000;

  private final int mDistance;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param distance two vertices must have triangular-lattice distance at least this large
   */
  protected TriangularGridIndependentSets(final int distance) {
    if (distance < 1) {
      throw new IllegalArgumentException("Distance must be positive");
    }
    mDistance = distance;
  }

  private static final class Counter {
    private final Z[] mConflicts;
    private final Map<Z, Z> mMemo = new LinkedHashMap<>();

    private Counter(final Z[] conflicts) {
      mConflicts = conflicts;
    }

    private Z count(final Z available) {
      if (available.isZero()) {
        return Z.ONE;
      }
      final Z value = mMemo.get(available);
      if (value != null) {
        return value;
      }
      final int v = available.getLowestSetBit();
      final Z skip = available.clearBit(v);
      final Z take = skip.andNot(mConflicts[v]);
      final Z total = skip.equals(take) ? count(skip).shiftLeft(1) : count(skip).add(count(take));
      if (mMemo.size() >= CACHE_SIZE) {
        mMemo.remove(mMemo.keySet().iterator().next());
      }
      mMemo.put(available, total);
      return total;
    }
  }

  // Only exclusions crossing the cut matter. Keep them relative to that cut
  // rather than storing a big integer with the width of the whole board.
  private static final class PackedCounter {
    private static final int CAPACITY = 1 << 19;
    private final long[] mLow;
    private final long[] mHigh;
    private final int[] mDepth = new int[CAPACITY];
    private final long[] mBlockedLow = new long[CAPACITY];
    private final long[] mBlockedHigh = new long[CAPACITY];
    private final Z[] mValues = new Z[CAPACITY];

    private PackedCounter(final long[] low, final long[] high) {
      mLow = low;
      mHigh = high;
    }

    private Z count(final int start, final long low, final long high) {
      int depth = start;
      long a = low;
      long b = high;
      while ((a & 1) != 0 && depth < mLow.length) {
        a = (a >>> 1) | (b << 63);
        b >>>= 1;
        ++depth;
      }
      if (depth == mLow.length) {
        return Z.ONE;
      }
      final long hash = (a + Long.rotateLeft(b, 23)) * 0x9E3779B97F4A7C15L + depth;
      final int slot = (int) (hash ^ (hash >>> 32)) & (CAPACITY - 1);
      if (mValues[slot] != null && mDepth[slot] == depth && mBlockedLow[slot] == a && mBlockedHigh[slot] == b) {
        return mValues[slot];
      }
      final long skipLow = (a >>> 1) | (b << 63);
      final long skipHigh = b >>> 1;
      final long takeLow = skipLow | mLow[depth];
      final long takeHigh = skipHigh | mHigh[depth];
      final Z skip = count(depth + 1, skipLow, skipHigh);
      final Z total = takeLow == skipLow && takeHigh == skipHigh
        ? skip.shiftLeft(1) : skip.add(count(depth + 1, takeLow, takeHigh));
      mDepth[slot] = depth;
      mBlockedLow[slot] = a;
      mBlockedHigh[slot] = b;
      mValues[slot] = total;
      return total;
    }
  }

  private static int cell(final int n, final int x, final int y) {
    return x * n - x * (x - 1) / 2 + y;
  }

  @Override
  public Z next() {
    final int n = ++mN;
    final int vertices = n * (n + 1) / 2;
    if (n <= mDistance || mDistance == 1) {
      return mDistance == 1 ? Z.ONE.shiftLeft(vertices) : Z.valueOf(vertices + 1L);
    }
    final Z[] conflicts = new Z[vertices];
    final int radius = mDistance - 1;
    for (int x = 0; x < n; ++x) {
      for (int y = 0; y < n - x; ++y) {
        Z later = Z.ZERO;
        // A pair shares an upright window of side d iff the distance is below d.
        // Opposite windows cannot add any new conflicting pair.
        for (int a = 0; a <= radius && x + a < n; ++a) {
          for (int b = a == 0 ? 1 : -radius; b <= radius - a; ++b) {
            if (y + b >= 0 && x + a + y + b < n) {
              later = later.setBit(cell(n, x + a, y + b));
            }
          }
        }
        conflicts[cell(n, x, y)] = later;
      }
    }
    if (vertices >= 64) {
      final long[] low = new long[vertices];
      final long[] high = new long[vertices];
      for (int v = 0; v < vertices; ++v) {
        final Z shifted = conflicts[v].shiftRight(v + 1);
        if (shifted.bitLength() > 128) {
          return new Counter(conflicts).count(Z.ONE.shiftLeft(vertices).subtract(1));
        }
        low[v] = shifted.longValue();
        high[v] = shifted.shiftRight(64).longValue();
      }
      return new PackedCounter(low, high).count(0, 0, 0);
    }
    return new Counter(conflicts).count(Z.ONE.shiftLeft(vertices).subtract(1));
  }
}
