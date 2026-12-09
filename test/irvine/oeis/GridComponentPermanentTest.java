package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for component and interval grid matching sweeps.
 * @author Gregory Morse
 */
public class GridComponentPermanentTest extends TestCase {

  public void testAgainstBandCounter() {
    final int[][][] moves = {
      {},
      {{0, 0}, {0, 1}, {0, -1}, {1, 2}, {-1, -2}},
      {{0, 0}, {0, 1}, {0, 2}, {1, 0}, {-1, -2}},
      {{0, 1}, {0, -1}, {1, 1}, {-2, 0}},
      {{-1, 0}, {0, -1}, {0, 1}, {1, 0}},
    };
    for (final int[][] steps : moves) {
      for (int rows = 0; rows <= 4; ++rows) {
        for (int columns = 0; columns <= 4; ++columns) {
          assertEquals(GridDisplacementPermutation.count(rows, columns, steps), GridComponentPermanent.count(rows, columns, steps));
        }
      }
    }
  }

  public void testIndependentComponents() {
    final int[][] horizontal = {{0, 0}, {0, 1}, {0, -1}};
    assertEquals(Z.THREE.pow(24), GridComponentPermanent.count(24, 3, horizontal));
    final int[][] shifted = {{0, 0}, {1, 2}, {-1, -2}};
    assertEquals(Z.FOUR, GridComponentPermanent.count(3, 3, shifted));
  }

  public void testAntidiagonal() {
    final GridDisplacementTable seq = new GridDisplacementTable(1, 0, 0,
      new int[] {0, 0}, new int[] {0, 1}, new int[] {0, -1});
    for (final int count : new int[] {1, 2, 1, 3, 4, 1}) {
      assertEquals(Z.valueOf(count), seq.next());
    }
  }
}
