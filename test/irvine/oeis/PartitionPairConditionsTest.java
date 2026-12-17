package irvine.oeis;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PartitionPairConditionsTest extends TestCase {

  public void testPairs() {
    assertTrue(PartitionPairConditions.partialGcd(new int[] {6, 4, 3}));
    assertFalse(PartitionPairConditions.partialGcd(new int[] {6, 4, 2}));
    final int[] p = {5, 5, 4, 3};
    assertTrue(PartitionPairConditions.repeatedEndpoint(p, true));
    assertFalse(PartitionPairConditions.repeatedEndpoint(p, false));
    assertTrue(PartitionPairConditions.balanced(p));
    assertFalse(PartitionPairConditions.balanced(new int[] {2, 1, 1, 1}));
  }
}
