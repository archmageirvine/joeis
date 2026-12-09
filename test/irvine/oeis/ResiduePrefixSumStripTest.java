package irvine.oeis;

import junit.framework.TestCase;

/**
 * Tests packed strip profiles against the boundary-by-boundary implementation.
 * @author Gregory Morse
 */
public class ResiduePrefixSumStripTest extends TestCase {

  public void testTall() {
    for (final int[] shifts : new int[][] {{1, 0, 2}, {0, 1, 1, 2}, {2, 1, 0, 0}}) {
      final ResiduePrefixSumArray expected = new ResiduePrefixSumArray(1, 1, 1, 4, shifts);
      final ResiduePrefixSumStrip actual = new ResiduePrefixSumStrip(4, shifts);
      for (int n = 1; n <= 6; ++n) {
        assertEquals(expected.matrixElement(n, 3), actual.matrixElement(n, 3));
      }
    }
  }

  public void testWide() {
    for (final int[] shifts : new int[][] {{0, 1, 0}, {0, 2, 1, 0}, {1, 1, 1, 1}}) {
      final ResiduePrefixSumArray expected = new ResiduePrefixSumArray(1, 1, 1, 3, shifts);
      final ResiduePrefixSumStrip actual = new ResiduePrefixSumStrip(3, shifts);
      for (int n = 3; n <= 7; ++n) {
        assertEquals(expected.matrixElement(3, n), actual.matrixElement(3, n));
      }
      assertEquals(expected.matrixElement(3, 5), actual.matrixElement(3, 5));
    }
  }

  public void testSingleRowOrColumn() {
    final int[] shifts = {1, 0, 2, 1};
    final ResiduePrefixSumArray expected = new ResiduePrefixSumArray(1, 1, 1, 4, shifts);
    final ResiduePrefixSumStrip actual = new ResiduePrefixSumStrip(4, shifts);
    for (int n = 1; n <= 10; ++n) {
      assertEquals(expected.matrixElement(1, n), actual.matrixElement(1, n));
      assertEquals(expected.matrixElement(n, 1), actual.matrixElement(n, 1));
    }
  }

  public void testPromotedCounts() {
    final int[] shifts = {0, 0, 0};
    final ResiduePrefixSumArray expected = new ResiduePrefixSumArray(1, 1, 1, 4, shifts);
    final ResiduePrefixSumStrip actual = new ResiduePrefixSumStrip(4, shifts);
    assertTrue(actual.matrixElement(80, 1).bitLength() > Long.SIZE);
    assertEquals(expected.matrixElement(80, 1), actual.matrixElement(80, 1));
  }
}
