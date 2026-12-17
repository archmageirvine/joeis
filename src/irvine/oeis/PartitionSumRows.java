package irvine.oeis;

import java.util.Arrays;
import java.util.BitSet;
import java.util.function.BiFunction;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Count partitions in each column for which the specified sum is attainable.
 * @author Gregory Morse
 */
public class PartitionSumRows extends AbstractSequence {

  private final int mFirst;
  private final boolean mStrict;
  private final boolean mOmitLast;
  private final BiFunction<Integer, int[], BitSet> mSums;
  private Z[] mRow = new Z[0];
  private int mN;
  private int mK = 0;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param first initial column
   * @param strict require distinct parts
   * @param omitLast stop each row before column n
   * @param sums attainable columns for a partition of n
   */
  protected PartitionSumRows(final int offset, final int first, final boolean strict, final boolean omitLast, final BiFunction<Integer, int[], BitSet> sums) {
    super(offset);
    mFirst = first;
    mStrict = strict;
    mOmitLast = omitLast;
    mSums = sums;
    mN = first - (omitLast ? 0 : 1);
  }

  private Z[] count(final Z[] row, final int[] p) {
    final BitSet columns = mSums.apply(mN, p);
    for (int j = columns.nextSetBit(mFirst); j >= 0 && j < row.length; j = columns.nextSetBit(j + 1)) {
      row[j] = row[j].add(1);
    }
    return row;
  }

  @Override
  public Z next() {
    if (mK == mRow.length) {
      ++mN;
      mRow = new Z[mN + (mOmitLast ? 0 : 1)];
      Arrays.fill(mRow, Z.ZERO);
      if (mN == 0) {
        count(mRow, new int[0]);
      } else if (mStrict) {
        DistinctPartsPartition.iterate(mN, mRow, this::count);
      } else {
        IntegerPartition.iterate(mN, mRow, this::count);
      }
      mK = mFirst;
    }
    return mRow[mK++];
  }

  /** Sums of two different positions. */
  protected static BitSet pairs(final int n, final int[] p) {
    return PartitionSumConditions.pairSums(p);
  }

  /** Sums obtainable with unlimited use of each part. */
  protected static BitSet unbounded(final int n, final int[] p) {
    final BitSet sums = new BitSet();
    sums.set(0);
    for (final int v : p) {
      for (int j = v; j <= n; ++j) {
        if (sums.get(j - v)) {
          sums.set(j);
        }
      }
    }
    return sums;
  }

  /** Sums obtainable from exactly one submultiset. */
  protected static BitSet unique(final int n, final int[] p) {
    final int[] ways = new int[n + 1];
    ways[0] = 1;
    for (int i = 0; i < p.length; ) {
      final int start = i++;
      while (i < p.length && p[i] == p[start]) {
        ++i;
      }
      // Treat equal parts as indistinguishable and saturate at two.
      final int v = p[start];
      for (int j = n; j >= v; --j) {
        for (int k = 1; k <= i - start && k * v <= j && ways[j] < 2; ++k) {
          ways[j] = Math.min(2, ways[j] + ways[j - k * v]);
        }
      }
    }
    final BitSet sums = new BitSet();
    for (int k = 0; k <= n; ++k) {
      if (ways[k] == 1) {
        sums.set(k);
      }
    }
    return sums;
  }
}
