package irvine.oeis;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.DurfeePartitionStatistics.Mode;
import irvine.oeis.DurfeePartitionStatistics.Weight;

import junit.framework.TestCase;

/**
 * Exhaustive tests of the Durfee-square partition statistics.
 * @author Gregory Morse
 */
public class DurfeePartitionStatisticsTest extends TestCase {

  public void testStatistics() {
    final DurfeePartitionStatistics all = new DurfeePartitionStatistics(Mode.ALL);
    final DurfeePartitionStatistics odd = new DurfeePartitionStatistics(Mode.ODD);
    final DurfeePartitionStatistics distinct = new DurfeePartitionStatistics(Mode.DISTINCT);
    final DurfeePartitionStatistics noLeg = new DurfeePartitionStatistics(Mode.NO_LEG);
    final DurfeePartitionStatistics noSide = new DurfeePartitionStatistics(Mode.NO_SIDE_PART);
    final DurfeePartitionStatistics parts = new DurfeePartitionStatistics(Mode.PART_COUNT);
    final DurfeePartitionStatistics balanced = new DurfeePartitionStatistics(Mode.BALANCED_TAILS);
    final DurfeePartitionStatistics area = new DurfeePartitionStatistics(Mode.ALL, Weight.SQUARE_AREA);
    final DurfeePartitionStatistics leg = new DurfeePartitionStatistics(Mode.ALL, Weight.LEG_AREA);
    final DurfeePartitionStatistics even = new DurfeePartitionStatistics(Mode.ALL, Weight.EVEN_SIDE);
    assertEquals(Z.ONE, all.bySide(0, 0));
    assertEquals(Z.ONE, all.legLength(0, 0));
    assertEquals(Z.ONE, all.sideMultiplicity(0, 0));
    assertEquals(Z.ONE, even.a(0));
    for (int n = 1; n <= 23; ++n) {
      final int[] sideCounts = new int[n + 1];
      final int[] oddCounts = new int[n + 1];
      final int[] distinctCounts = new int[n + 1];
      final int[] noLegCounts = new int[n + 1];
      final int[] partCounts = new int[n + 1];
      final int[] areas = new int[n + 1];
      final int[] lengths = new int[n + 1];
      final int[] multiplicities = new int[n + 1];
      int balance = 0;
      int areaSum = 0;
      int legAreaSum = 0;
      int evenCount = 0;
      final IntegerPartition partitions = new IntegerPartition(n);
      int[] p;
      while ((p = partitions.next()) != null) {
        int k = 0;
        while (k < p.length && p[k] > k) {
          ++k;
        }
        ++sideCounts[k];
        partCounts[k] += p.length;
        if (p.length == k) {
          ++noLegCounts[k];
        }
        int legArea = 0;
        int multiplicity = 0;
        boolean allOdd = true;
        boolean allDistinct = true;
        for (int j = 0; j < p.length; ++j) {
          if (j >= k) {
            legArea += p[j];
          }
          if (p[j] == k) {
            ++multiplicity;
          }
          allOdd &= (p[j] & 1) != 0;
          allDistinct &= j == 0 || p[j] != p[j - 1];
        }
        if (allOdd) {
          ++oddCounts[k];
        }
        if (allDistinct) {
          ++distinctCounts[k];
        }
        ++areas[legArea];
        ++lengths[p.length - k];
        ++multiplicities[multiplicity];
        if (2 * legArea == n - k * k) {
          ++balance;
        }
        areaSum += k * k;
        legAreaSum += legArea;
        if ((k & 1) == 0) {
          ++evenCount;
        }
      }
      for (int k = 0; k <= n; ++k) {
        assertEquals(Z.valueOf(sideCounts[k]), all.bySide(n, k));
        assertEquals(Z.valueOf(oddCounts[k]), odd.bySide(n, k));
        assertEquals(Z.valueOf(distinctCounts[k]), distinct.bySide(n, k));
        assertEquals(Z.valueOf(noLegCounts[k]), noLeg.bySide(n, k));
        assertEquals(Z.valueOf(partCounts[k]), parts.bySide(n, k));
        assertEquals(Z.valueOf(areas[k]), all.legArea(n, k));
        assertEquals(Z.valueOf(lengths[k]), all.legLength(n, k));
        assertEquals(Z.valueOf(multiplicities[k]), all.sideMultiplicity(n, k));
      }
      assertEquals(Z.valueOf(multiplicities[0]), noSide.a(n));
      assertEquals(Z.valueOf(balance), balanced.a(n));
      assertEquals(Z.valueOf(areaSum), area.a(n));
      assertEquals(Z.valueOf(legAreaSum), leg.a(n));
      assertEquals(Z.valueOf(evenCount), even.a(n));
    }
  }
}
