package irvine.oeis.array;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class DecrementPathsTest extends TestCase {

  public void testPaths() {
    final DecrementPaths border = new DecrementPaths(true);
    final DecrementPaths origin = new DecrementPaths(false);
    assertEquals(Z.ONE, border.matrixElement(5, 0));
    assertEquals(Z.valueOf(7), border.matrixElement(1, 3));
    assertEquals(Z.valueOf(13), origin.matrixElement(1, 3));
    assertEquals(Z.valueOf(157), border.matrixElement(2, 3));
    for (int n = 0; n < 8; ++n) {
      assertEquals(origin.matrixElement(n, 2), border.matrixElement(n, 2));
    }
  }
}
