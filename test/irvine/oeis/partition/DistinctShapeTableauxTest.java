package irvine.oeis.partition;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test the shape constraints on standard Young tableaux.
 * @author Gregory Morse
 */
public class DistinctShapeTableauxTest extends TestCase {

  public void testCounts() {
    assertEquals(Z.ONE, DistinctShapeTableaux.count(0, 0, 1, 0));
    // At size 5 the two-row shapes (4,1) and (3,2) have 4 and 5 tableaux.
    assertEquals(Z.valueOf(9), DistinctShapeTableaux.count(5, 2, 1, 4));
    assertEquals(Z.FIVE, DistinctShapeTableaux.count(5, 2, 1, 3));
    assertEquals(Z.FOUR, DistinctShapeTableaux.count(5, 2, 2, 4));
    assertEquals(Z.ZERO, DistinctShapeTableaux.count(5, 2, 2, 3));
  }
}
