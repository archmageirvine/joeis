package irvine.oeis.a231;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks the strip and antidiagonal views of the majority counter.
 * @author Gregory Morse
 */
public class MajorityNeighborFamiliesTest extends TestCase {

  public void testStripAndTriangle() {
    final A231310 widthTwo = new A231310();
    final A231311 widthThree = new A231311();
    final A231315 table = new A231315();
    for (int n = 2; n <= 6; ++n) {
      assertEquals(table.matrixElement(n, 2), widthTwo.next());
      assertEquals(table.matrixElement(n, 3), widthThree.next());
    }
    assertEquals(Z.NINE, table.next());
    assertEquals(Z.valueOf(57), table.next());
    assertEquals(Z.valueOf(57), table.next());
  }
}
