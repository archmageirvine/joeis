package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

public class FixedStepDiagonalWalkTest extends TestCase {
  private static final int[] EAST = {1, 0};
  private static final int[] NORTH = {0, 1};
  private static final int[] UP = {1, 1};
  private static final int[] DOWN = {1, -1};

  private void check(final Sequence seq, final long... expected) {
    for (final long value : expected) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testBoundingDiagonal() {
    check(new FixedStepDiagonalWalk(false, false, EAST, NORTH), 1, 2, 6, 20, 70);
    check(new FixedStepDiagonalWalk(true, false, EAST, NORTH), 1, 1, 2, 5, 14);
  }

  public void testNodesAndDownSteps() {
    check(new FixedStepDiagonalWalk(true, false, UP, DOWN, NORTH), 1, 1, 2, 7, 33);
    check(new FixedStepDiagonalWalk(true, true, UP, DOWN, NORTH), 1, 2, 8, 44, 285);
  }

  public void testJumpLengths() {
    check(new FixedStepDiagonalWalk(true, false, EAST, NORTH, new int[] {2, 0}, new int[] {0, 2}, UP),
      1, 2, 9, 50, 314);
  }
}
