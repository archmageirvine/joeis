package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * Count partitions with divisibility conditions on the sides of their bounding rectangle.
 * @author Gregory Morse
 */
public abstract class PartitionRectangleSequence extends Sequence0 {

  private final boolean mStrict;
  private final boolean mEmpty;
  private Z[] mCounts = new Z[0];
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param strict require distinct parts
   * @param empty count the empty partition
   */
  protected PartitionRectangleSequence(final boolean strict, final boolean empty) {
    mStrict = strict;
    mEmpty = empty;
  }

  /**
   * Test the bounding rectangle of a nonempty partition.
   * @param n integer being partitioned
   * @param length number of parts
   * @param max largest part
   * @return whether the partition qualifies
   */
  protected abstract boolean accept(int n, int length, int max);

  private void compute(final int limit) {
    mCounts = new Z[limit + 1];
    Arrays.fill(mCounts, Z.ZERO);
    mCounts[0] = mEmpty ? Z.ONE : Z.ZERO;
    final Z[][] ways = new Z[limit + 1][];
    for (int n = 0; n <= limit; ++n) {
      ways[n] = new Z[n + 1];
      Arrays.fill(ways[n], Z.ZERO);
    }
    ways[0][0] = Z.ONE;
    for (int max = 1; max <= limit; ++max) {
      // Removing one largest part leaves parts at most max (strictly
      // smaller for distinct partitions, so visit totals in reverse).
      for (int t = max; t <= limit; ++t) {
        final int n = mStrict ? limit - t + max : t;
        for (int k = 1; k <= ways[n - max].length; ++k) {
          final Z count = ways[n - max][k - 1];
          if (!count.isZero()) {
            ways[n][k] = ways[n][k].add(count);
            if (accept(n, k, max)) {
              mCounts[n] = mCounts[n].add(count);
            }
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mCounts.length) {
      compute(Math.max(8, 2 * mN));
    }
    return mCounts[mN];
  }
}
