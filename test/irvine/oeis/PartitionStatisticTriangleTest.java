package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PartitionStatisticTriangleTest extends TestCase {

  public void testRowSums() {
    for (final boolean strict : new boolean[] {false, true}) {
      final Sequence seq = new PartitionStatisticTriangle(0, strict, (n, p) -> PartitionStatisticTriangle.subsetSums(p));
      for (int n = 0; n <= 20; ++n) {
        Z sum = Z.ZERO;
        for (int k = 0; k <= n; ++k) {
          sum = sum.add(seq.next());
        }
        assertEquals((strict ? Functions.DISTINCT_PARTITIONS : Functions.PARTITIONS).z(n), sum);
      }
    }
  }

  public void testTies() {
    final int[] p = {5, 5, 3, 1, 1};
    assertEquals(1, PartitionStatisticTriangle.extremeMode(p, false));
    assertEquals(5, PartitionStatisticTriangle.extremeMode(p, true));
    assertEquals(6, PartitionStatisticTriangle.twiceMedian(p));
  }
}
