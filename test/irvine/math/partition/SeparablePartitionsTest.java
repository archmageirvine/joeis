package irvine.math.partition;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the coefficient formulas with direct enumeration of integer partitions.
 * @author Gregory Morse
 */
public class SeparablePartitionsTest extends TestCase {

  private static boolean canArrange(final int[] counts, final int left, final int previous) {
    if (left == 0) {
      return true;
    }
    for (int k = 1; k < counts.length; ++k) {
      if (k != previous && counts[k] > 0) {
        --counts[k];
        final boolean found = canArrange(counts, left - 1, k);
        ++counts[k];
        if (found) {
          return true;
        }
      }
    }
    return false;
  }

  public void testSeparability() {
    final SeparablePartitions counter = new SeparablePartitions();
    for (int n = 0; n <= 14; ++n) {
      final IntegerPartition partitions = new IntegerPartition(n);
      final int[] counts = new int[n + 1];
      long bad = 0;
      long all = 0;
      int[] p;
      while ((p = partitions.next()) != null) {
        IntegerPartition.toCountForm(p, counts);
        ++all;
        if (!canArrange(counts, p.length, 0)) {
          ++bad;
        }
      }
      assertEquals(Z.valueOf(all - bad), counter.count(n));
      assertEquals(Z.valueOf(bad), counter.inseparable(n));
    }
  }

  public void testDistinct() {
    final SeparablePartitions counter = new SeparablePartitions();
    for (int n = 0; n <= 29; ++n) {
      final IntegerPartition partitions = new IntegerPartition(n);
      final int[] counts = new int[n + 1];
      final long[] bySize = new long[n + 1];
      int[] p;
      while ((p = partitions.next()) != null) {
        IntegerPartition.toCountForm(p, counts);
        int sizes = 0;
        int max = 0;
        for (final int count : counts) {
          if (count > 0) {
            ++sizes;
            max = Math.max(count, max);
          }
        }
        if (2 * max <= p.length + 1) {
          ++bySize[sizes];
        }
      }
      long total = 0;
      for (int k = 0; k <= 6; ++k) {
        final long exact = k <= n ? bySize[k] : 0;
        total += exact;
        assertEquals(Z.valueOf(exact), counter.distinct(n, k));
        assertEquals(Z.valueOf(total), counter.atMostDistinct(n, k));
      }
    }
  }

  public void testAlternating() {
    final SeparablePartitions counter = new SeparablePartitions();
    for (int n = 1; n <= 25; ++n) {
      for (int h = 1; h <= 5; ++h) {
        final IntegerPartition partitions = new IntegerPartition(n);
        final long[] byEnds = new long[3];
        int[] p;
        while ((p = partitions.next()) != null) {
          int copies = 0;
          for (final int part : p) {
            if (part == h) {
              ++copies;
            }
          }
          final int ends = 2 * copies + 1 - p.length;
          if (p.length >= 2 && copies > 0 && ends >= 0 && ends <= 2) {
            ++byEnds[ends];
          }
        }
        for (int e = 0; e < byEnds.length; ++e) {
          assertEquals(Z.valueOf(byEnds[e]), counter.alternating(n, h, e));
        }
        assertEquals(Z.valueOf(byEnds[0] + byEnds[1] + byEnds[2]), counter.alternating(n, h, -1));
      }
    }
  }
}
