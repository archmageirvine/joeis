package irvine.oeis.recur;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts partitions into a fixed number of triangular numbers, including zero.
 * @author Gregory Morse
 */
public class FixedTriangularPartitions extends AbstractSequence {

  private final int mParts;
  private final boolean mDistinct;
  private Z[] mTerms = new Z[0];
  private int mN = -1;

  /**
   * Choose the partition constraints.
   * @param offset sequence offset
   * @param parts required number of parts
   * @param distinct whether the triangular terms must be distinct
   */
  protected FixedTriangularPartitions(final int offset, final int parts, final boolean distinct) {
    super(offset);
    mParts = parts;
    mDistinct = distinct;
  }

  @Override
  public Z next() {
    if (++mN >= mTerms.length) {
      final int size = Math.max(1, 2 * mTerms.length);
      final Z[][] counts = new Z[mParts + 1][size];
      for (final Z[] row : counts) {
        Arrays.fill(row, Z.ZERO);
      }
      counts[0][0] = Z.ONE;
      long t;
      for (int k = 0; (t = k * (k + 1L) / 2) < size; ++k) {
        for (int j = 1; j <= mParts; ++j) {
          final int r = mDistinct ? mParts + 1 - j : j;
          final Z[] old = counts[r - 1];
          final Z[] cur = counts[r];
          for (int n = (int) t; n < size; ++n) {
            final Z ways = old[n - (int) t];
            if (!ways.isZero()) {
              cur[n] = cur[n].add(ways);
            }
          }
        }
      }
      mTerms = counts[mParts];
    }
    return mTerms[mN];
  }
}
