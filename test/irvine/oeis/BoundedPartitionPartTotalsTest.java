package irvine.oeis;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

import junit.framework.TestCase;

/**
 * Tests for total partition lengths at bounded multiplicity.
 * @author Gregory Morse
 */
public class BoundedPartitionPartTotalsTest extends TestCase {

  public void testAllSmallPartitions() {
    final BoundedPartitionPartTotals totals = new BoundedPartitionPartTotals();
    assertEquals(Z.ZERO, totals.atMost(0, 0));
    for (int n = 1; n <= 20; ++n) {
      final int[] expected = new int[n + 1];
      final IntegerPartition partitions = new IntegerPartition(n);
      int[] p;
      while ((p = partitions.next()) != null) {
        int max = 0;
        int run = 0;
        int previous = 0;
        for (final int part : p) {
          run = part == previous ? run + 1 : 1;
          max = Math.max(run, max);
          previous = part;
        }
        expected[max] += p.length;
      }
      int sum = 0;
      for (int k = 0; k <= n; ++k) {
        sum += expected[k];
        assertEquals(Z.valueOf(expected[k]), totals.exactly(n, k));
        assertEquals(Z.valueOf(sum), totals.atMost(n, k));
      }
    }
  }
}
