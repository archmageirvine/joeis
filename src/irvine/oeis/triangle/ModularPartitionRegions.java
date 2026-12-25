package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Regions of the modular partition table, and their row statistics.
 * @author Gregory Morse
 */
public class ModularPartitionRegions extends Sequence1 {

  /** Output associated with a region. */
  protected enum Statistic {
    /** Region row. */
    ROW,
    /** Reflected region row. */
    REFLECTED,
    /** Number of positive parts. */
    LENGTH,
    /** Number of parts above one. */
    HEAD_LENGTH,
    /** Largest part minus the number of positive parts. */
    RANK,
    /** Largest part minus the number of parts above one. */
    HEAD_RANK,
    /** Largest part plus the number of positive parts. */
    SUM,
    /** Column heights from the largest to the smallest column. */
    HEIGHTS
  }

  private final Statistic mStatistic;
  private List<int[]> mCohort = Collections.emptyList();
  private List<List<int[]>> mScheduled = Collections.emptyList();
  private int mN = 0;
  private int mOld = 0;
  private int mLocal = -1;
  private int[] mRow = {};
  private int mIndex = 0;

  /**
   * Construct the stream of regions or regional statistics.
   * @param statistic output mode
   */
  protected ModularPartitionRegions(final Statistic statistic) {
    mStatistic = statistic;
  }

  private static boolean samePrefix(final int[] a, final int[] b, final int length) {
    if (b.length < length) {
      return false;
    }
    for (int j = 1; j <= length; ++j) {
      if (a[a.length - j] != b[b.length - j]) {
        return false;
      }
    }
    return true;
  }

  private void schedule() {
    final int size = mCohort.size();
    mScheduled = new ArrayList<>(size);
    for (int k = 0; k < size; ++k) {
      mScheduled.add(new ArrayList<>());
    }
    // Position each part at the end of the colex block that agrees on
    // the parts preceding it when read from smallest to largest.
    for (int rank = 0; rank < size; ++rank) {
      final int[] p = mCohort.get(rank);
      for (int j = 0; j < p.length; ++j) {
        int lo = rank;
        int hi = size;
        while (lo + 1 < hi) {
          final int mid = (lo + hi) >>> 1;
          if (samePrefix(p, mCohort.get(mid), p.length - j - 1)) {
            lo = mid;
          } else {
            hi = mid;
          }
        }
        mScheduled.get(lo).add(new int[] {lo - rank, p[j]});
      }
    }
  }

  private void advance() {
    if (++mLocal >= mCohort.size()) {
      mOld = Math.addExact(mOld, mCohort.size());
      mCohort = ColexPartitionStatistic.partitions(++mN, true);
      mLocal = 0;
      schedule();
    }
    // The first p(n-1) colex ranks gain one part 1 in the last
    // region of n. The new ranks are exactly the partitions without 1,
    // whose parts are scheduled on their respective diagonals.
    final int max = mCohort.get(mLocal)[0];
    final int[] heads = new int[mLocal + 1];
    final List<int[]> placed = mScheduled.get(mLocal);
    int large = 0;
    for (final int[] part : placed) {
      heads[part[0]] = part[1];
      if (part[1] > 1) {
        ++large;
      }
    }
    final int ones = mLocal == mCohort.size() - 1 ? mOld : 0;
    final int length = placed.size() + ones;
    switch (mStatistic) {
      case ROW:
      case REFLECTED:
        mRow = new int[Math.addExact(heads.length, mOld)];
        System.arraycopy(heads, 0, mRow, 0, heads.length);
        for (int j = 0; j < ones; ++j) {
          mRow[heads.length + j] = 1;
        }
        break;
      case LENGTH:
        mRow = new int[] {length};
        break;
      case HEAD_LENGTH:
        mRow = new int[] {large};
        break;
      case RANK:
        mRow = new int[] {max - length};
        break;
      case HEAD_RANK:
        mRow = new int[] {max - large};
        break;
      case SUM:
        mRow = new int[] {max + length};
        break;
      case HEIGHTS:
        mRow = new int[max];
        for (final int t : heads) {
          for (int j = max - t; j < max; ++j) {
            ++mRow[j];
          }
        }
        mRow[max - 1] += ones;
        break;
      default:
        throw new IllegalStateException();
    }
    mIndex = 0;
  }

  @Override
  public Z next() {
    if (mIndex == mRow.length) {
      advance();
    }
    final int k = mIndex++;
    return Z.valueOf(mRow[mStatistic == Statistic.REFLECTED ? mRow.length - k - 1 : k]);
  }
}
