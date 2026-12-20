package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A293244 Number of matchings in the n-tetrahedral graph.
 * @author Georg Fischer
 */
public class A293244 extends AbstractSequence {

  private int mN = 5;
  private long[] mNeighbors;
  private long[] mKeys;
  private long[] mCounts;

  /** Construct the sequence. */
  public A293244() {
    super(6);
  }

  private long count(final long vertices) {
    if (vertices == 0) {
      return 1;
    }
    final int index = Long.hashCode(vertices * 0x9E3779B97F4A7C15L) & (mKeys.length - 1);
    if (mKeys[index] == vertices) {
      return mCounts[index];
    }
    // Leave the first vertex unmatched or pair it with one remaining neighbor.
    final long rest = vertices & (vertices - 1);
    long sum = count(rest);
    for (long u = mNeighbors[Long.numberOfTrailingZeros(vertices)] & rest; u != 0; u &= u - 1) {
      sum = Math.addExact(sum, count(rest ^ Long.lowestOneBit(u)));
    }
    mKeys[index] = vertices;
    mCounts[index] = sum;
    return sum;
  }

  @Override
  public Z next() {
    if (++mN > 8) {
      throw new UnsupportedOperationException();
    }
    // In J(n,3) the vertices are triples, adjacent if they share two points.
    final int size = mN * (mN - 1) * (mN - 2) / 6;
    mNeighbors = new long[size];
    final int[] triples = new int[size];
    int k = 0;
    for (int t = 7; t < 1 << mN; ++t) {
      if (Integer.bitCount(t) == 3) {
        for (int j = 0; j < k; ++j) {
          if (Integer.bitCount(t & triples[j]) == 2) {
            mNeighbors[k] |= 1L << j;
            mNeighbors[j] |= 1L << k;
          }
        }
        triples[k++] = t;
      }
    }
    // Bound the cache; collisions cost a recomputation, never a false hit.
    mKeys = new long[1 << Math.min(size - 4, 21)];
    mCounts = new long[mKeys.length];
    try {
      return Z.valueOf(count((1L << size) - 1));
    } finally {
      mKeys = null;
      mCounts = null;
    }
  }
}
