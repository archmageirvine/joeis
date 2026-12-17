package irvine.oeis;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PartitionSumConditionsTest extends TestCase {

  public void testReuse() {
    final int[] p = {9, 7, 5, 2};
    assertFalse(PartitionSumConditions.lengthSum(p, false));
    assertTrue(PartitionSumConditions.lengthSum(p, true));
    assertFalse(PartitionSumConditions.pair(p, 4));
    assertTrue(PartitionSumConditions.pair(p, 7));
    assertFalse(PartitionSumConditions.interval(p));
    assertTrue(PartitionSumConditions.interval(new int[] {3, 2, 2, 1}));
  }
}
