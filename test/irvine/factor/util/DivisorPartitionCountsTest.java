package irvine.factor.util;

import irvine.math.z.Z;
import irvine.oeis.a033.A033630;
import irvine.oeis.a083.A083206;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class DivisorPartitionCountsTest extends TestCase {

  public void testCounts() {
    final A033630 partitions = new A033630();
    partitions.next();
    final A083206 equal = new A083206();
    for (int n = 1; n <= 120; ++n) {
      assertEquals(partitions.next(), DivisorPartitionCounts.partitions(n));
      assertEquals(equal.next(), DivisorPartitionCounts.equalPartitions(n));
    }
  }

  public void testLargeCounts() {
    assertEquals(new Z("797283403391698984089609110797935"), DivisorPartitionCounts.partitions(83160));
    assertEquals(new Z("1022974937324891884260305756105861"), DivisorPartitionCounts.equalPartitions(83160));
  }
}
