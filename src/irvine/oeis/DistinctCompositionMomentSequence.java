package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.MemoryFunction2;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a008.A008284;

/**
 * Sums of selected part values over compositions into distinct parts.
 * @author Gregory Morse
 */
public class DistinctCompositionMomentSequence extends Sequence0 {

  /** Statistic of the ordering or the set of parts. */
  public enum Statistic {
    /** Smallest part. */
    MINIMUM,
    /** Largest part. */
    MAXIMUM,
    /** Sum of left-to-right minima. */
    RECORD_MINIMA,
    /** Sum of left-to-right maxima. */
    RECORD_MAXIMA
  }

  private final Statistic mStatistic;
  private final A008284 mPartitions = new A008284();
  private final Map<Integer, Z> mHarmonics = new HashMap<>();
  private final Map<Integer, MinimumRecordColumn> mColumns = new HashMap<>();
  private int mN = -1;

  /**
   * Create the sequence for a specified statistic.
   * @param statistic the statistic to sum
   */
  public DistinctCompositionMomentSequence(final Statistic statistic) {
    mStatistic = statistic;
  }

  private Z partitions(final int n, final int k) {
    return n < 0 ? Z.ZERO : mPartitions.a((long) n + k, k);
  }

  private Z harmonic(final int k) {
    return mHarmonics.computeIfAbsent(k, DistinctCompositionCounts::records);
  }

  private final MemoryFunction2<Integer, Z> mMoment = new MemoryFunction2<>() {
    @Override
    protected Z compute(final Integer n, final Integer k) {
      if (n < 0 || k == 0) {
        return Z.ZERO;
      }
      if (mStatistic == Statistic.MINIMUM) {
        return get(n - k, k).add(partitions(n, k));
      }
      // Separate the contribution of the last available gap size.
      final Z same = get(n - k, k);
      final Z fewer = get(n, k - 1);
      final Z extra = partitions(n - k, k);
      return mStatistic == Statistic.MAXIMUM ? same.add(fewer).add(extra)
        : same.add(fewer.multiply(k)).add(extra.multiply(harmonic(k)));
    }
  };

  private final class MinimumRecordColumn {
    private final int mLength;
    private final Z[] mWeights;
    private final List<Z> mCounts = new ArrayList<>();
    private final List<Z> mDivisors = new ArrayList<>();

    private MinimumRecordColumn(final int length) {
      mLength = length;
      mWeights = new Z[length + 1];
      mWeights[0] = Z.ZERO;
      final Z fact = Functions.FACTORIAL.z(length);
      for (int j = 1; j <= length; ++j) {
        mWeights[j] = mWeights[j - 1].add(fact.divide(length - j + 1));
      }
    }

    private Z sum(final int n) {
      while (mCounts.size() <= n) {
        final int index = mCounts.size();
        mCounts.add(partitions(index, mLength));
        Z weight = Z.ZERO;
        if (index != 0) {
          for (int j = 1; j <= Math.min(index, mLength); ++j) {
            if (index % j == 0) {
              weight = weight.add(mWeights[j]);
            }
          }
        }
        mDivisors.add(weight);
      }
      Z result = mCounts.get(n).multiply(Functions.FACTORIAL.z(mLength)).multiply(mLength);
      for (int j = 1; j <= n; ++j) {
        result = result.add(mCounts.get(n - j).multiply(mDivisors.get(j)));
      }
      return result;
    }
  }

  @Override
  public Z next() {
    ++mN;
    Z result = Z.ZERO;
    for (int k = 1, n = mN - 1; n >= 0; n -= ++k) {
      final Z fact = Functions.FACTORIAL.z(k);
      switch (mStatistic) {
        case MINIMUM:
          result = result.add(mMoment.get(n, k).multiply(fact));
          break;
        case MAXIMUM:
          result = result.add(mMoment.get(n, k).add(partitions(n, k).multiply(k)).multiply(fact));
          break;
        case RECORD_MINIMA:
          result = result.add(mColumns.computeIfAbsent(k, MinimumRecordColumn::new).sum(n));
          break;
        default:
          final Z base = harmonic(k).multiply(k + 1).subtract(fact.multiply(k));
          result = result.add(mMoment.get(n, k).add(partitions(n, k).multiply(base)));
          break;
      }
    }
    return result;
  }
}
