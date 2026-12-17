package irvine.oeis;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PartitionRunStatisticsTest extends TestCase {

  public void testRuns() {
    final int[] p = {5, 4, 4, 3};
    assertTrue(PartitionRunStatistics.unimodal(p, false));
    assertFalse(PartitionRunStatistics.unimodal(p, true));
    assertFalse(PartitionRunStatistics.monotone(p, false));
    assertTrue(PartitionRunStatistics.lengths(p, d -> d == 1, true));
    assertFalse(PartitionRunStatistics.lengths(p, d -> d == 1, false));
    assertTrue(PartitionRunStatistics.singleton(new int[] {4, 2, 1, 1}));
    assertFalse(PartitionRunStatistics.singleton(new int[] {4, 1, 1}));
  }
}
