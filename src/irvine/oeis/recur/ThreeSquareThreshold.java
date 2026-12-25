package irvine.oeis.recur;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.Sequence0;

/**
 * Numbers with a prescribed number or minimum number of partitions into three squares, allowing zero.
 * @author Gregory Morse
 */
public class ThreeSquareThreshold extends FilterPositionSequence {
  /**
   * Construct the threshold subsequence.
   * @param count minimum number of representations
   */
  protected ThreeSquareThreshold(final int count) {
    this(count, false);
  }

  /**
   * Construct the exact-count or threshold subsequence.
   * @param count number of representations
   * @param exact whether to use equality instead of a lower bound
   */
  protected ThreeSquareThreshold(final int count, final boolean exact) {
    super(1, 0, new Counts(), t -> exact ? t.compareTo(count) == 0 : t.compareTo(count) >= 0);
  }

  private static final class Counts extends Sequence0 {
    private int[] mCounts = new int[0];
    private int mN = -1;

    @Override
    public Z next() {
      if (++mN == mCounts.length) {
        // Sieve all sorted triples. A doubled cutoff amortizes rebuilding the table.
        final int limit = Math.max(256, Math.multiplyExact(mCounts.length, 2));
        mCounts = new int[limit];
        for (int a = 0; 3L * a * a < limit; ++a) {
          final int a2 = a * a;
          for (int b = a; a2 + 2L * b * b < limit; ++b) {
            final int ab = a2 + b * b;
            for (int c = b; ab + c * c < limit; ++c) {
              ++mCounts[ab + c * c];
            }
          }
        }
      }
      return Z.valueOf(mCounts[mN]);
    }
  }
}
