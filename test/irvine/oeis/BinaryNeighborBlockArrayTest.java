package irvine.oeis;

import junit.framework.TestCase;

/**
 * Checks the binary checkerboard reduction against the general exact block transfer.
 * @author Gregory Morse
 */
public class BinaryNeighborBlockArrayTest extends TestCase {

  public void testCheckerboards() {
    final BinaryNeighborBlockArray reduced = new BinaryNeighborBlockArray();
    final ClockwiseBlockArray general = new ClockwiseBlockArray(2, ClockwiseBlockArray.Rule.NEIGHBOR_DIFFERENT);
    for (int i = 1; i <= 9; ++i) {
      for (int j = 1; j <= 13; ++j) {
        assertEquals(i + "x" + j, general.matrixElement(i, j), reduced.matrixElement(i, j));
      }
    }
  }
}
