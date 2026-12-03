package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the overlap and disjoint cases of the three-layer subblock count.
 * @author Gregory Morse
 */
public class EqualSquareSubblockThreeTest extends TestCase {

  public void testSideFive() {
    assertEquals(Z.valueOf(140), new EqualSquareSubblockSumSequence(5, 5, 3).next());
    assertEquals(Z.valueOf(62), new EqualSquareSubblockSumSequence(5, 8, 3).next());
  }

  public void testSingleCellWindows() {
    assertEquals(Z.ONE, new EqualSquareSubblockSumSequence(4, 4, 3).next());
    assertEquals(Z.ZERO, new EqualSquareSubblockSumSequence(4, 5, 3).next());
  }
}
