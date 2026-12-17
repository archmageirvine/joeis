package irvine.oeis;

import junit.framework.TestCase;

/**
 * Test conventions for differences of partitions in descending order.
 * @author Gregory Morse
 */
public class PartitionDifferenceSequenceTest extends TestCase {

  public void testGaps() {
    final int[] p = {3, 2, 1};
    assertTrue(PartitionDifferenceSequence.containsGaps(p, false));
    assertFalse(PartitionDifferenceSequence.containsGaps(p, true));
    assertTrue(PartitionDifferenceSequence.periodic(p, false));
    assertFalse(PartitionDifferenceSequence.periodic(p, true));
    assertTrue(PartitionDifferenceSequence.repeated(p));
    assertTrue(PartitionDifferenceSequence.zeroMedian(p));
    assertTrue(PartitionDifferenceSequence.equalMeans(new int[] {3, 1}));
    assertFalse(PartitionDifferenceSequence.integralMedian(new int[] {2, 1}, true));
    assertTrue(PartitionDifferenceSequence.integralMedian(new int[] {2, 1}, false));
  }
}
