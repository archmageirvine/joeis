package irvine.oeis.array;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray.Rule;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class QuarterBlockArrayTest extends TestCase {

  public void testCounts() {
    final QuarterBlockArray seq = new QuarterBlockArray(4, Rule.DISTINCT_EDGE_SUMS, 4);
    assertEquals(Z.valueOf(22), seq.next());
    assertEquals(Z.valueOf(124), seq.next());
    assertEquals(Z.valueOf(1096), seq.matrixElement(3, 3));
    assertEquals(Z.valueOf(24), new QuarterBlockArray(4, Rule.DISTINCT_EDGE_DIFFERENCES, 4).next());
  }
}
