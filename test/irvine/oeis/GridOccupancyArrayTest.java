package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for the corresponding class.
 * @author Gregory Morse
 */
public class GridOccupancyArrayTest extends TestCase {

  public void testTranspose() {
    final GridOccupancyArray seq = new GridOccupancyArray(GridOccupancyArray.SKEW, 9, false);
    assertEquals(Z.ONE, seq.matrixElement(1, 2));
    assertEquals(Z.ZERO, seq.matrixElement(2, 1));
    assertEquals(Z.valueOf(24), seq.matrixElement(2, 3));
    assertEquals(Z.valueOf(16), seq.matrixElement(3, 2));
  }
}
