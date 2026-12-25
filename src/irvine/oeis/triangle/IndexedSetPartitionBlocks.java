package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Counts set partitions whose ith block, ordered by least elements, is bounded by i.
 * @author Gregory Morse
 */
public class IndexedSetPartitionBlocks extends Sequence0 {
  /** Bounds on the size of block i. */
  protected enum Bound {
    /** Every block has at least i elements. */
    MINIMUM,
    /** Every nonfinal block has at least i elements. */
    MINIMUM_EXCEPT_LAST,
    /** Every block has at most i elements. */
    MAXIMUM
  }

  private final Bound mBound;
  private final LabeledBlockCounts mChoose = new LabeledBlockCounts();
  private final List<Z[]> mRows = new ArrayList<>();

  /**
   * Construct the sequence.
   * @param bound type of restriction on block sizes
   */
  protected IndexedSetPartitionBlocks(final Bound bound) {
    mBound = bound;
  }

  private Z get(final int n, final int i) {
    if (n == 0) {
      return Z.ONE;
    }
    if (i > n) {
      return mBound == Bound.MAXIMUM ? Functions.BELL.z(n) : mBound == Bound.MINIMUM ? Z.ZERO : Z.ONE;
    }
    return mRows.get(n)[i - 1];
  }

  @Override
  public Z next() {
    final int n = mRows.size();
    if (n == 0) {
      mRows.add(new Z[] {Z.ONE});
      return Z.ONE;
    }
    final Z[] row = new Z[n];
    final Z[] choose = mChoose.binomial(n - 1);
    for (int i = 1; i <= n; ++i) {
      if (mBound == Bound.MAXIMUM && i == n) {
        row[i - 1] = Functions.BELL.z(n);
        break;
      }
      Z total = mBound == Bound.MAXIMUM ? Z.ZERO : Z.ONE;
      final int lo = mBound == Bound.MAXIMUM ? 1 : i;
      final int hi = mBound == Bound.MAXIMUM ? i : mBound == Bound.MINIMUM ? n - i - 1 : n - 1;
      for (int s = lo; s <= hi; ++s) {
        total = total.add(choose[s - 1].multiply(get(n - s, i + 1)));
      }
      row[i - 1] = total;
    }
    mRows.add(row);
    return row[0];
  }
}
