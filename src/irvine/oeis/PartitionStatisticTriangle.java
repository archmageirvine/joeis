package irvine.oeis;

import java.util.Arrays;
import java.util.function.ToIntBiFunction;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Distribution of a statistic on the partitions of n, with columns
 * running from the offset to n.
 * @author Gregory Morse
 */
public class PartitionStatisticTriangle extends AbstractSequence {

  private final boolean mStrict;
  private final ToIntBiFunction<Integer, int[]> mColumn;
  private Z[] mRow = new Z[0];
  private int mN;
  private int mK = 0;

  /**
   * Construct the sequence.
   * @param offset first row and first column
   * @param strict require distinct parts
   * @param column column of a nonempty partition, or -1 to omit it
   */
  protected PartitionStatisticTriangle(final int offset, final boolean strict, final ToIntBiFunction<Integer, int[]> column) {
    super(offset);
    mN = offset - 1;
    mStrict = strict;
    mColumn = column;
  }

  private Z[] count(final Z[] row, final int[] p) {
    final int k = mColumn.applyAsInt(mN, p);
    if (k >= 0) {
      row[k] = row[k].add(1);
    }
    return row;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      ++mN;
      mRow = new Z[mN + 1];
      Arrays.fill(mRow, Z.ZERO);
      if (mN == 0) {
        mRow[0] = Z.ONE;
      } else if (mStrict) {
        DistinctPartsPartition.iterate(mN, mRow, this::count);
      } else {
        IntegerPartition.iterate(mN, mRow, this::count);
      }
      mK = getOffset();
    }
    return mRow[mK++];
  }

  /** Twice the median. */
  protected static int twiceMedian(final int[] p) {
    return Math.toIntExact(PartitionStatisticsSequence.median2(p));
  }

  /** Choose the least or greatest part among modes. */
  protected static int extremeMode(final int[] p, final boolean greatest) {
    final int max = PartitionPredicateSequence.multiplicity(p, true);
    int mode = 0;
    for (int j = 0; j < p.length; ) {
      final int start = j++;
      while (j < p.length && p[j] == p[start]) {
        ++j;
      }
      if (j - start == max) {
        mode = p[start];
        if (greatest) {
          break;
        }
      }
    }
    return mode;
  }

  /** Number of distinct positive sums of submultisets. */
  protected static int subsetSums(final int[] p) {
    Z sums = Z.ONE;
    for (final int v : p) {
      sums = sums.or(sums.shiftLeft(v));
    }
    return sums.bitCount() - 1;
  }
}
