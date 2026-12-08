package irvine.oeis;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.PartitionGapStatistics.Gaps;
import irvine.oeis.PartitionGapStatistics.Weight;

import junit.framework.TestCase;

/**
 * Exhaustive tests of the adjacent-gap partition model.
 * @author Gregory Morse
 */
public class PartitionGapStatisticsTest extends TestCase {

  private boolean matches(final int[] p, final Gaps gaps) {
    for (int j = 1; j < p.length; ++j) {
      if (gaps == Gaps.FLAT && p[j - 1] - p[j] > 1 || gaps == Gaps.STRICT && p[j - 1] == p[j]) {
        return false;
      }
    }
    return true;
  }

  private int value(final int[] p, final Weight weight) {
    switch (weight) {
      case LENGTH:
        return p.length;
      case MINIMUM:
        return p[p.length - 1];
      case MAXIMUM:
        return p[0];
      case RANGE:
        return p[0] - p[p.length - 1];
      default:
        return 1;
    }
  }

  public void testWeightedSums() {
    for (final Gaps gaps : Gaps.values()) {
      for (final Weight weight : Weight.values()) {
        for (int even = -1; even <= 1; ++even) {
          final PartitionGapStatistics stats = new PartitionGapStatistics(gaps, weight, even, 1);
          for (int n = 1; n <= 22; ++n) {
            long expected = 0;
            final IntegerPartition partitions = new IntegerPartition(n);
            int[] p;
            while ((p = partitions.next()) != null) {
              if (matches(p, gaps)) {
                expected += value(p, weight) * ((p.length & 1) == 0 ? even : 1);
              }
            }
            assertEquals(Z.valueOf(expected), stats.a(n));
          }
        }
      }
    }
  }

  public void testTablesAndOddGaps() {
    final PartitionGapStatistics flat = new PartitionGapStatistics(Gaps.FLAT, Weight.COUNT, 1, 1);
    final PartitionGapStatistics all = new PartitionGapStatistics(Gaps.UNRESTRICTED, Weight.COUNT, 1, 1);
    final OddGapPartitionCounts odd = new OddGapPartitionCounts(1);
    final OddGapPartitionCounts even = new OddGapPartitionCounts(2);
    for (int n = 1; n <= 24; ++n) {
      final int[] byLength = new int[n + 1];
      final int[] byMinimum = new int[n + 1];
      final int[] byRange = new int[n + 1];
      final int[] allRanges = new int[n + 1];
      final int[] oddGapCounts = new int[2];
      int equal = 0;
      final IntegerPartition partitions = new IntegerPartition(n);
      int[] p;
      while ((p = partitions.next()) != null) {
        final int min = p[p.length - 1];
        final int d = p[0] - min;
        ++allRanges[d];
        if (matches(p, Gaps.FLAT)) {
          ++byLength[p.length];
          ++byMinimum[min];
          ++byRange[d];
        }
        boolean oddGaps = true;
        boolean equalGaps = true;
        for (int j = 1; j < p.length; ++j) {
          final int gap = p[j - 1] - p[j];
          oddGaps &= (gap & 1) == 1;
          equalGaps &= gap == 3;
        }
        if (oddGaps) {
          ++oddGapCounts[min & 1];
        }
        if (equalGaps) {
          ++equal;
        }
      }
      for (int k = 0; k <= n; ++k) {
        assertEquals(Z.valueOf(byLength[k]), flat.byLength(n, k));
        assertEquals(Z.valueOf(byMinimum[k]), flat.byMinimum(n, k));
        assertEquals(Z.valueOf(byRange[k]), flat.byRange(n, k));
        assertEquals(Z.valueOf(allRanges[k]), all.byRange(n, k));
      }
      assertEquals(Z.valueOf(oddGapCounts[0]), even.a(n));
      assertEquals(Z.valueOf(oddGapCounts[1]), odd.a(n));
      assertEquals(Z.valueOf(equal), PartitionGapStatistics.equalGaps(n, 3));
    }
  }
}
