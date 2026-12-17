package irvine.oeis;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class LargestPartDivisorPartitionsTest extends TestCase {

  public void testLargestPart() {
    for (final boolean strict : new boolean[] {false, true}) {
      final Sequence seq = new LargestPartDivisorPartitions(strict, 1);
      assertEquals(Z.ONE, seq.next());
      for (int n = 1; n <= 24; ++n) {
        assertEquals(IntegerPartition.count(n, p -> (!strict || PartitionStatisticsSequence.strict(p))
          && PartitionStatisticsSequence.greatestMultiple(p)), seq.next());
      }
    }
  }
}
