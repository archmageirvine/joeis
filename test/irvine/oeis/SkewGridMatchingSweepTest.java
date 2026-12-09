package irvine.oeis;

import junit.framework.TestCase;

/**
 * Tests for skew grid matching sweeps.
 * @author Gregory Morse
 */
public class SkewGridMatchingSweepTest extends TestCase {

  public void testSkewBoundaries() {
    final int[][][] moves = {
      {},
      {{0, 0}, {0, 1}, {0, -1}, {1, 2}, {-1, -2}},
      {{0, 0}, {0, 1}, {0, 2}, {1, 0}, {-1, -2}},
      {{0, 1}, {0, -1}, {1, 1}, {-2, 0}},
    };
    for (final int[][] steps : moves) {
      for (int width = 1; width <= 3; ++width) {
        for (int shear = -2; shear <= 2; ++shear) {
          final SkewGridMatchingSweep skew = new SkewGridMatchingSweep(width, shear, steps);
          for (int n = 0; n <= 4; ++n) {
            assertEquals(GridDisplacementPermutation.count(width, n, steps), skew.count(n));
          }
        }
      }
    }
  }

  public void testNarrowingSweep() {
    final int[][] moves = {{0, 0}, {0, 1}, {0, -1}, {1, 2}, {-1, -2}};
    final SkewGridMatchingSweep skew = new SkewGridMatchingSweep(6, -2, moves);
    for (int n = 0; n <= 4; ++n) {
      assertEquals(GridDisplacementPermutation.count(6, n, moves), skew.count(n));
    }
  }
}
