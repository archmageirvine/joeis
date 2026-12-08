package irvine.oeis;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

import junit.framework.TestCase;

/**
 * Tests for sliding products for largest and smallest parts.
 * @author Gregory Morse
 */
public class PartitionExtremalPartCountsTest extends TestCase {

  private int exhaustive(final int n, final int cap, final int minCap, final int ratio, final int shift, final boolean exact) {
    int result = 0;
    final IntegerPartition partitions = new IntegerPartition(n);
    int[] p;
    while ((p = partitions.next()) != null) {
      final int min = p[p.length - 1];
      final int bound = ratio * min + shift;
      if (exact ? p[0] != bound : p[0] > bound) {
        continue;
      }
      final int[] freq = new int[n + 1];
      boolean ok = true;
      for (final int part : p) {
        final int allowed = part == min ? minCap : cap;
        if (++freq[part] > allowed && allowed != 0) {
          ok = false;
          break;
        }
      }
      if (ok) {
        ++result;
      }
    }
    return result;
  }

  public void testAllSmallPartitions() {
    for (int cap = 0; cap <= 3; ++cap) {
      for (final boolean exact : new boolean[] {false, true}) {
        final PartitionExtremalPartCounts counts = new PartitionExtremalPartCounts(cap, 2, m -> 2L * m + 1, exact);
        for (int n = 1; n <= 22; ++n) {
          assertEquals(Z.valueOf(exhaustive(n, cap, 2, 2, 1, exact)), counts.a(n));
        }
      }
    }
  }
}
