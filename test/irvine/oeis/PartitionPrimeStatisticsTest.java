package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PartitionPrimeStatisticsTest extends TestCase {

  public void testStatistics() {
    final int[] p = {4, 2, 2, 1};
    assertEquals(15L, PartitionPrimeStatistics.primeSum(p));
    assertEquals(Z.valueOf(126), PartitionPrimeStatistics.product(p, true));
    assertEquals(Z.valueOf(16), PartitionPrimeStatistics.product(p, false));
  }
}
