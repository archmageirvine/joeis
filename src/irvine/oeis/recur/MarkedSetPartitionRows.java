package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntPredicate;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Count set partitions by an additive statistic of their block sizes.
 * @author Gregory Morse
 */
public class MarkedSetPartitionRows extends AbstractSequence {

  private final List<Z[]> mRows = new ArrayList<>();
  private final IntUnaryOperator mWidth;
  private final IntUnaryOperator mMark;
  private final IntPredicate mAllowed;
  private final IntPredicate mSum;
  private final boolean mOrdered;
  private final boolean mReverse;
  private int mN;
  private int mColumn = 0;

  /**
   * Choose the statistic, block restriction and output convention.
   * @param offset first sequence index
   * @param first first set size
   * @param width maximum statistic for a set size
   * @param mark contribution of an individual block size
   * @param allowed allowed block sizes
   * @param ordered choose the first block instead of the block containing the least element
   * @param reverse read the statistic in descending order
   * @param sum when nonnull, sum just the indicated columns in each row
   */
  protected MarkedSetPartitionRows(final int offset, final int first, final IntUnaryOperator width,
                                   final IntUnaryOperator mark, final IntPredicate allowed, final boolean ordered,
                                   final boolean reverse, final IntPredicate sum) {
    super(offset);
    mN = first;
    mWidth = width;
    mMark = mark;
    mAllowed = allowed;
    mOrdered = ordered;
    mReverse = reverse;
    mSum = sum;
    mRows.add(new Z[] {Z.ONE});
  }

  private Z[] row(final int n) {
    while (mRows.size() <= n) {
      final int size = mRows.size();
      final Z[] counts = new Z[mWidth.applyAsInt(size) + 1];
      Arrays.fill(counts, Z.ZERO);
      Z choose = Z.valueOf(mOrdered ? size : 1);
      for (int k = 1; k <= size; ++k) {
        if (mAllowed.test(k)) {
          final Z[] previous = mRows.get(size - k);
          final int shift = mMark.applyAsInt(k);
          for (int j = 0; j < previous.length && shift + j < counts.length; ++j) {
            if (!previous[j].isZero()) {
              counts[j + shift] = counts[j + shift].add(choose.multiply(previous[j]));
            }
          }
        }
        choose = choose.multiply(size - k).divide(mOrdered ? k + 1L : k);
      }
      mRows.add(counts);
    }
    return mRows.get(n);
  }

  @Override
  public Z next() {
    final Z[] row = row(mN);
    if (mSum != null) {
      Z total = Z.ZERO;
      for (int k = 0; k < row.length; ++k) {
        if (mSum.test(k)) {
          total = total.add(row[k]);
        }
      }
      ++mN;
      return total;
    }
    final Z result = row[mReverse ? row.length - 1 - mColumn : mColumn];
    if (++mColumn == row.length) {
      mColumn = 0;
      ++mN;
    }
    return result;
  }
}
