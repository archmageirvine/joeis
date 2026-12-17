package irvine.oeis.array;

import irvine.oeis.RunningAverageGrid;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class RunningAverageRectanglesTest extends TestCase {

  public void testRectangles() {
    for (int q = 2; q <= 6; ++q) {
      final RunningAverageGrid ref = new RunningAverageGrid(1, 1, 1, q, RunningAverageGrid.Condition.NONE);
      final RunningAverageRectangles grid = new RunningAverageRectangles(q);
      for (int n = 1; n <= 5; ++n) {
        for (int k = 1; k <= 3; ++k) {
          assertEquals(ref.matrixElement(n, k), grid.matrixElement(k, n));
        }
      }
    }
  }
}
