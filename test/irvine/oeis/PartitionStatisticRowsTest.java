package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PartitionStatisticRowsTest extends TestCase {

  public void testHoles() {
    final Sequence full = new PartitionStatisticRows(2, 2, false, PartitionStatisticRows::alternating);
    final Sequence sparse = new PartitionStatisticRows(2, 2, true, PartitionStatisticRows::alternating);
    assertEquals(Z.ONE, full.next());
    assertEquals(Z.ZERO, full.next());
    assertEquals(Z.ONE, full.next());
    assertEquals(Z.ONE, sparse.next());
    assertEquals(Z.ONE, sparse.next());
  }
}
