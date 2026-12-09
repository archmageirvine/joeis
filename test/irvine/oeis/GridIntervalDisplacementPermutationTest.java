package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for early expiration and strip boundary handling.
 * @author Gregory Morse
 */
public class GridIntervalDisplacementPermutationTest extends TestCase {

  public void testAgainstFiniteComponents() {
    final int[][][] moves = {
      {},
      {{0, 0}, {0, 1}, {-1, -2}, {1, 0}},
      {{0, 0}, {0, 1}, {0, 2}, {1, 0}, {-1, -2}},
      {{0, 1}, {0, -1}, {1, 1}, {-2, 0}},
      {{-1, 0}, {0, -1}, {0, 1}, {1, 0}},
    };
    for (final int[][] steps : moves) {
      for (int width = 1; width <= 3; ++width) {
        for (int shear = -2; shear <= 2; ++shear) {
          final Sequence ordinary = new GridIntervalDisplacementPermutation(1, width, 0, false, shear, steps);
          final Sequence transposed = new GridIntervalDisplacementPermutation(1, width, 0, true, shear, steps);
          for (int length = 0; length <= 4; ++length) {
            assertEquals(GridComponentPermanent.count(width, length, steps), ordinary.next());
            assertEquals(GridComponentPermanent.count(length, width, steps), transposed.next());
          }
        }
      }
    }
  }

  public void testNoIncomingTarget() {
    final Sequence seq = new GridIntervalDisplacementPermutation(1, 3, 0, false, 1,
      new int[] {0, 1}, new int[] {1, 0});
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.ZERO, seq.next());
    assertEquals(Z.ZERO, seq.next());
  }
}
