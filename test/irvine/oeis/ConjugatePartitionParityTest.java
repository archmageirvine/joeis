package irvine.oeis;

import irvine.math.partition.IntegerPartition;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class ConjugatePartitionParityTest extends TestCase {

  public void testColumns() {
    for (int n = 1; n <= 20; ++n) {
      final IntegerPartition ip = new IntegerPartition(n);
      int[] p;
      while ((p = ip.next()) != null) {
        final int[] dual = IntegerPartition.dual(p);
        assertEquals(HeinzPartitionSequence.even(dual), ConjugatePartitionParity.evenColumns(p));
        assertEquals(HeinzPartitionSequence.odd(dual), PartitionStatisticsSequence.alternating(p));
      }
    }
  }
}
