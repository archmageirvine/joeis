package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Statistics of partitions listed in ascending order of their smallest parts first.
 * @author Gregory Morse
 */
public class ColexPartitionStatistic extends AbstractSequence {

  /** Statistic of the current partition. */
  protected enum Statistic {
    /** Largest part. */
    MAXIMUM,
    /** Smallest part. */
    MINIMUM,
    /** Largest part minus smallest part. */
    RANGE,
    /** Number of parts. */
    LENGTH,
    /** Largest part minus number of parts. */
    RANK,
    /** Total size minus number of parts. */
    EXCESS,
    /** Index of every partition whose parts are equal. */
    EQUAL_INDEX,
    /** Index of every partition whose parts are consecutive and distinct. */
    CONSECUTIVE_INDEX
  }

  private final Statistic mStatistic;
  private final boolean mNoOnes;
  private final int mStep;
  private int mN;
  private List<Z> mValues = new ArrayList<>();
  private int mIndex = 0;

  /**
   * Construct the ordered statistic.
   * @param offset sequence offset
   * @param first first partition size
   * @param step stride between successive partition sizes
   * @param noOnes skip all partitions containing ones
   * @param statistic output statistic
   */
  protected ColexPartitionStatistic(final int offset, final int first, final int step, final boolean noOnes,
                                    final Statistic statistic) {
    super(offset);
    mN = first - step;
    mStep = step;
    mNoOnes = noOnes;
    mStatistic = statistic;
  }

  private static int compare(final int[] a, final int[] b) {
    for (int j = 1; j <= Math.min(a.length, b.length); ++j) {
      final int c = Integer.compare(a[a.length - j], b[b.length - j]);
      if (c != 0) {
        return c;
      }
    }
    return Integer.compare(a.length, b.length);
  }

  private static boolean consecutive(final int[] p) {
    for (int k = 1; k < p.length; ++k) {
      if (p[k - 1] != p[k] + 1) {
        return false;
      }
    }
    return true;
  }

  static List<int[]> partitions(final int n, final boolean noOnes) {
    final List<int[]> partitions = new ArrayList<>();
    final IntegerPartition iterator = new IntegerPartition(n);
    int[] p;
    while ((p = iterator.next()) != null) {
      if (p.length == 0 || !noOnes || p[p.length - 1] != 1) {
        partitions.add(p);
      }
    }
    if (partitions.isEmpty() && n == 1) {
      // These listings represent the first (empty) region by the singleton 1.
      partitions.add(new int[] {1});
    }
    partitions.sort(ColexPartitionStatistic::compare);
    return partitions;
  }

  private void advance() {
    mN += mStep;
    mValues = new ArrayList<>();
    mIndex = 0;
    int rank = 0;
    for (final int[] part : partitions(mN, mNoOnes)) {
      ++rank;
      final int len = part.length;
      final int max = len == 0 ? 0 : part[0];
      final int min = len == 0 ? 0 : part[len - 1];
      switch (mStatistic) {
        case MAXIMUM:
          mValues.add(Z.valueOf(max));
          break;
        case MINIMUM:
          mValues.add(Z.valueOf(min));
          break;
        case RANGE:
          mValues.add(Z.valueOf(max - min));
          break;
        case LENGTH:
          mValues.add(Z.valueOf(mNoOnes && mN == 1 ? 0 : len));
          break;
        case RANK:
          mValues.add(Z.valueOf(max - (mNoOnes && mN == 1 ? 0 : len)));
          break;
        case EXCESS:
          mValues.add(Z.valueOf(mN - len));
          break;
        case EQUAL_INDEX:
          if (max == min) {
            mValues.add(Z.valueOf(rank));
          }
          break;
        case CONSECUTIVE_INDEX:
          if (consecutive(part)) {
            mValues.add(Z.valueOf(rank));
          }
          break;
        default:
          throw new IllegalStateException();
      }
    }
  }

  @Override
  public Z next() {
    while (mIndex == mValues.size()) {
      advance();
    }
    return mValues.get(mIndex++);
  }
}
