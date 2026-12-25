package irvine.oeis.recur;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts or Heinz-weighted sums of complete partitions by total weight.
 * @author Gregory Morse
 */
public class CompletePartitionTotals extends Sequence0 {

  private final boolean mWeighted;
  private Z[] mTotals = {Z.ONE};
  private int mN = -1;

  /**
   * Choose the statistic of each weight.
   * @param weighted sum the Heinz numbers rather than counting partitions
   */
  protected CompletePartitionTotals(final boolean weighted) {
    mWeighted = weighted;
  }

  private Z[] totals(final int limit) {
    final Z[] counts = new Z[limit + 1];
    if (mWeighted) {
      for (int k = 0; k <= limit; ++k) {
        counts[k] = Z.ONE.shiftLeft(k);
      }
    } else {
      Arrays.fill(counts, Z.ONE);
    }
    // The first part k can be appended only if the previous weight is
    // at least k - 1. In increasing order, further copies are already counted.
    for (int part = 2; 2 * part - 1 <= limit; ++part) {
      final long mark = mWeighted ? Functions.PRIME.l(part) : 1;
      for (int weight = 2 * part - 1; weight <= limit; ++weight) {
        final Z term = counts[weight - part];
        counts[weight] = counts[weight].add(mWeighted ? term.multiply(mark) : term);
      }
    }
    return counts;
  }

  @Override
  public Z next() {
    if (++mN == mTotals.length) {
      // Limit the work in any one next() call even for long b-files.
      final int extra = Math.min(1024, mN);
      mTotals = totals(Math.addExact(mN, extra));
    }
    return mTotals[mN];
  }
}
