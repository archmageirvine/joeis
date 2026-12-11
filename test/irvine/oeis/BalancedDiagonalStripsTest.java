package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import junit.framework.TestCase;

/**
 * Check the independent checkerboard transfer against the full strip transfer.
 * @author Gregory Morse
 */
public class BalancedDiagonalStripsTest extends TestCase {

  private static void check(final int k, final int max, final Rule rule, final Direction first, final Direction... other) {
    final BalancedDiagonalStrips diagonal = new BalancedDiagonalStrips(k, rule, first, other);
    final BalancedDirectionalStrips general = new BalancedDirectionalStrips(k, rule, first, other);
    assertEquals(Z.ONE, diagonal.count(0));
    assertEquals(Functions.FACTORIAL.z(k - 1), diagonal.count(1));
    for (int n = 2; n <= max; ++n) {
      assertEquals(general.countWithQuotas(n), diagonal.count(n));
    }
  }

  public void testVerticalReflection() {
    check(4, 4, Rule.SAME_OR_NEXT, Direction.NORTHWEST, Direction.SOUTHWEST);
    check(5, 3, Rule.SAME_OR_NEXT, Direction.NORTHWEST, Direction.SOUTHWEST);
  }

  public void testHorizontalReflection() {
    check(3, 5, Rule.SAME_OR_NEXT, Direction.NORTHEAST, Direction.NORTHWEST);
    check(5, 4, Rule.SAME_OR_NEXT, Direction.NORTHEAST, Direction.NORTHWEST);
  }

  public void testOppositeDirections() {
    check(4, 4, Rule.NOT_NEXT, Direction.SOUTHEAST, Direction.NORTHWEST);
  }

  public void testAllDirections() {
    check(3, 4, Rule.NOT_NEXT, Direction.SOUTHWEST, Direction.NORTHWEST, Direction.NORTHEAST, Direction.SOUTHEAST);
  }
}
