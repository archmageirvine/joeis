package irvine.oeis;

import java.util.ArrayDeque;
import java.util.Map;
import java.util.Queue;
import java.util.TreeMap;
import java.util.function.Function;

import irvine.math.partition.IntegerPartition;
import irvine.math.partition.PartitionUtils;
import irvine.math.z.Z;

/**
 * Partition statistics with irregular rows, indexed from the least to
 * the greatest attained value, optionally omitting internal zeros.
 * @author Gregory Morse
 */
public class PartitionStatisticRows extends AbstractSequence {

  private final Queue<Z> mRow = new ArrayDeque<>();
  private final boolean mSparse;
  private final Function<int[], Z> mStatistic;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first sequence index
   * @param firstRow first partition size
   * @param sparse omit zero counts
   * @param statistic column index of a nonempty partition
   */
  protected PartitionStatisticRows(final int offset, final int firstRow, final boolean sparse, final Function<int[], Z> statistic) {
    super(offset);
    mN = firstRow - 1;
    mSparse = sparse;
    mStatistic = statistic;
  }

  @Override
  public Z next() {
    if (mRow.isEmpty()) {
      if (++mN == 0) {
        return Z.ONE;
      }
      final TreeMap<Z, Z> counts = new TreeMap<>();
      final IntegerPartition ip = new IntegerPartition(mN);
      int[] p;
      while ((p = ip.next()) != null) {
        counts.merge(mStatistic.apply(p), Z.ONE, Z::add);
      }
      if (mSparse) {
        mRow.addAll(counts.values());
      } else {
        Z k = counts.firstKey();
        for (final Map.Entry<Z, Z> e : counts.entrySet()) {
          while (k.compareTo(e.getKey()) < 0) {
            mRow.add(Z.ZERO);
            k = k.add(1);
          }
          mRow.add(e.getValue());
          k = k.add(1);
        }
      }
    }
    return mRow.remove();
  }

  /** Number of distinct parts not attaining the specified extreme frequency. */
  protected static Z nonModes(final int[] p, final boolean greatest) {
    return Z.valueOf(PartitionUtils.distinctCount(p) - PartMultiplicityStatistics.extremes(p, greatest));
  }

  /** Alternating sum with weights starting at either end. */
  protected static Z weighted(final int[] p, final boolean reverse) {
    long sum = 0;
    for (int k = 0; k < p.length; ++k) {
      final long term = (reverse ? p.length - k : k + 1L) * p[k];
      sum += (k & 1) == 0 ? term : -term;
    }
    return Z.valueOf(sum);
  }

  /** Number of distinct sums of two-element submultisets. */
  protected static Z pairCount(final int[] p) {
    return Z.valueOf(PartitionSumConditions.pairSums(p).cardinality());
  }

  /** Twice the median, so half-integral medians occupy their own columns. */
  protected static Z medianIndex(final int[] p) {
    return Z.valueOf(PartitionStatisticsSequence.median2(p));
  }

  /** Alternating sum of parts. */
  protected static Z alternating(final int[] p) {
    return Z.valueOf(PartitionStatisticsSequence.alternating(p));
  }
}
