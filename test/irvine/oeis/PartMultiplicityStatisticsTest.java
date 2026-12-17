package irvine.oeis;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PartMultiplicityStatisticsTest extends TestCase {

  public void testRuns() {
    final int[] p = {5, 5, 3, 2, 1, 1};
    assertEquals(2, PartMultiplicityStatistics.extremes(p, false));
    assertEquals(2, PartMultiplicityStatistics.extremes(p, true));
    assertTrue(PartMultiplicityStatistics.oddInterior(p));
    assertFalse(PartMultiplicityStatistics.containsRuns(p));
    assertTrue(PartMultiplicityStatistics.containsRuns(new int[] {2, 2, 1, 1}));
    assertTrue(PartMultiplicityStatistics.initial(new int[] {2, 2, 1}));
    assertFalse(PartMultiplicityStatistics.initial(p));
    final int[] r = PartMultiplicityStatistics.sortedRuns(p);
    assertTrue(PartMultiplicityStatistics.initial(r));
    assertEquals(2, PartMultiplicityStatistics.sortedRuns(r).length);
  }
}
