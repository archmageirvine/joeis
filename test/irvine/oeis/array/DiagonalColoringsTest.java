package irvine.oeis.array;

import irvine.math.z.Z;
import irvine.oeis.array.DiagonalColorings.Rule;
import irvine.oeis.array.DiagonalColorings.Side;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class DiagonalColoringsTest extends TestCase {

  public void testParity() {
    final DiagonalColorings s = new DiagonalColorings(3, 0, Side.BOTH, Rule.COMPLEMENT);
    assertEquals(Z.ZERO, s.matrixElement(1, 1));
    assertEquals(Z.valueOf(45), s.matrixElement(3, 3));
    assertEquals(Z.valueOf(9), s.matrixElement(2, 2));
    assertEquals(Z.ONE, new DiagonalColorings(3, 0, Side.BLACK, Rule.COMPLEMENT).matrixElement(1, 1));
  }

  public void testShift() {
    assertEquals(Z.valueOf(12), new DiagonalColorings(3, 3, Side.BOTH, Rule.CYCLIC).next());
    assertEquals(Z.valueOf(144), new DiagonalColorings(4, 2, Side.BOTH, Rule.PROPER).matrixElement(2, 2));
  }
}
