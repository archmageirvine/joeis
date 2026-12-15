package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test integer partition statistics, including ties and boundary values.
 * @author Gregory Morse
 */
public class PartitionStatisticsSequenceTest extends TestCase {

  public void testDeviation() {
    final int[] p = {5, 1};
    assertEquals(0, PartitionStatisticsSequence.deviation(p, 2));
    assertEquals(1, PartitionStatisticsSequence.deviation(p, 1));
    assertEquals(-1, PartitionStatisticsSequence.deviation(p, 3));
    assertEquals(-1, PartitionStatisticsSequence.deviation(p, Integer.MAX_VALUE));
    assertEquals(6, PartitionStatisticsSequence.median2(p));
    assertTrue(PartitionStatisticsSequence.centered(p));
  }

  public void testModes() {
    final int[] p = {6, 6, 4, 3, 3, 3, 1};
    assertEquals(3, PartitionStatisticsSequence.mode(p));
    assertEquals(3, PartitionStatisticsSequence.runMedian2(p));
    assertEquals(7, PartitionStatisticsSequence.median2(PartitionStatisticsSequence.distinct(p)));
    assertEquals(0, PartitionStatisticsSequence.mode(new int[] {4, 4, 2, 2, 1}));
    assertTrue(PartitionStatisticsSequence.modalMean(new int[] {5, 3, 1}));
  }

  public void testStrict() {
    final Sequence s = new PartitionStatisticsSequence(1, false, PartitionStatisticsSequence::strict);
    for (final int count : new int[] {1, 1, 2, 2, 3, 4, 5, 6, 8, 10}) {
      assertEquals(Z.valueOf(count), s.next());
    }
  }
}
