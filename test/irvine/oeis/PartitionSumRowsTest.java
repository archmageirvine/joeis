package irvine.oeis;

import java.util.BitSet;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PartitionSumRowsTest extends TestCase {

  public void testMultiplicity() {
    final int[] p = {3, 1, 1, 1};
    final BitSet unique = PartitionSumRows.unique(6, p);
    assertEquals(6, unique.cardinality());
    assertFalse(unique.get(3));
    assertTrue(unique.get(2));
    assertEquals(7, PartitionSumRows.unbounded(6, p).cardinality());
    assertEquals(2, PartitionSumRows.pairs(6, p).cardinality());
  }
}
