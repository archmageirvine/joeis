package irvine.oeis.array;

import irvine.math.z.Z;

import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class NonreflectingBlockArrayTest extends TestCase {

  public void testSmallBoards() {
    for (int q = 2; q <= 4; ++q) {
      final NonreflectingBlockArray array = new NonreflectingBlockArray(q);
      assertEquals(Z.ONE, array.next());
      assertEquals(Z.valueOf(q * q - 1).pow(4), array.matrixElement(2, 6));
      assertEquals(array.matrixElement(3, 5), array.matrixElement(5, 3));
    }
  }
}
