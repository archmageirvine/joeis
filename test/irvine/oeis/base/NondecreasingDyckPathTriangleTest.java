package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.base.NondecreasingDyckPathTriangle.Statistic;
import junit.framework.TestCase;

/**
 * Tests nondecreasing Dyck-path distributions.
 * @author Gregory Morse
 */
public class NondecreasingDyckPathTriangleTest extends TestCase {

  public void testSmallRows() {
    // Independent enumeration of 4-up paths with nondecreasing valley heights.
    final long[][] rows = {
      {4, 2, 3, 3, 1},
      {4, 1, 0, 0, 8},
      {0, 0, 0, 0, 1, 0, 3, 0, 2, 0, 3, 0, 2, 0, 1, 0, 1},
      {4, 6, 2, 1},
      {0, 1, 5, 6, 1},
      {1, 6, 5, 1},
      {1, 10, 2},
      {7, 6},
      {0, 1, 6, 5, 1},
    };
    for (final Statistic statistic : Statistic.values()) {
      final Z[] row = NondecreasingDyckPathTriangle.distribution(4, statistic);
      assertEquals(Arrays.asList(ZUtils.toZ(rows[statistic.ordinal()])), Arrays.asList(row));
    }
  }

  public void testRowSums() {
    for (final Statistic statistic : Statistic.values()) {
      for (int n = 1; n <= 6; ++n) {
        Z total = Z.ZERO;
        for (final Z value : NondecreasingDyckPathTriangle.distribution(n, statistic)) {
          total = total.add(value);
        }
        assertEquals(Functions.FIBONACCI.z(2L * n - 1), total);
      }
    }
  }
}
