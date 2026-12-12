package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import junit.framework.TestCase;

/**
 * Check the color-normalized transfer by exhaustively filling small strips.
 * @author Gregory Morse
 */
public class BalancedDirectionalStripsTest extends TestCase {

  private static final int[] ROW = {-1, 1, 0, 0, -1, -1, 1, 1};
  private static final int[] COL = {0, 0, 1, -1, -1, 1, -1, 1};

  private static long brute(final int[] grid, final int[] remaining, final int n, final int pos, final Rule rule,
                            final Direction first, final Direction... other) {
    final int k = remaining.length;
    if (pos == grid.length) {
      for (int i = 0; i < grid.length; ++i) {
        final int y = i / n;
        final int x = i % n;
        for (final Direction dir : Direction.values()) {
          if (dir == first || Arrays.asList(other).contains(dir)) {
            final int t = y + ROW[dir.ordinal()];
            final int u = x + COL[dir.ordinal()];
            if (t >= 0 && t < k && u >= 0 && u < n) {
              final int delta = (grid[i] - grid[t * n + u] + k) % k;
              if (rule == Rule.SAME_OR_NEXT ? delta > 1 : delta == 1) {
                return 0;
              }
            }
          }
        }
      }
      return 1;
    }
    long count = 0;
    for (int a = 0; a < (pos == 0 ? 1 : k); ++a) {
      if (remaining[a] > 0) {
        --remaining[a];
        grid[pos] = a;
        count += brute(grid, remaining, n, pos + 1, rule, first, other);
        ++remaining[a];
      }
    }
    return count;
  }

  private static void testRules(final int k, final Rule rule, final Direction first, final Direction... other) {
    final BalancedDirectionalStrips solver = new BalancedDirectionalStrips(k, rule, first, other);
    for (int n = 1; n <= (k == 3 ? 3 : 2); ++n) {
      final int[] rem = new int[k];
      Arrays.fill(rem, n);
      assertEquals(Z.valueOf(brute(new int[k * n], rem, n, 0, rule, first, other)), solver.count(n));
    }
  }

  public void testTransfers() {
    for (final Rule rule : Rule.values()) {
      for (int k = 3; k <= 4; ++k) {
        testRules(k, rule, Direction.NORTH);
        testRules(k, rule, Direction.NORTHWEST, Direction.SOUTHWEST);
        testRules(k, rule, Direction.NORTH, Direction.WEST, Direction.SOUTHEAST, Direction.NORTHEAST);
        testRules(k, rule, Direction.SOUTH, Direction.EAST);
      }
    }
    testRules(5, Rule.NOT_NEXT, Direction.WEST, Direction.NORTHWEST, Direction.NORTH);
    testRules(5, Rule.NOT_NEXT, Direction.SOUTHWEST, Direction.NORTHWEST, Direction.NORTH);
  }

  public void testQuaternaryGrowth() {
    for (final Rule rule : Rule.values()) {
      final BalancedDirectionalStrips strip = new BalancedDirectionalStrips(4, rule, Direction.WEST, Direction.NORTHWEST);
      for (int n = 1; n <= 8; ++n) {
        assertEquals(strip.countWithQuotas(n), strip.count(n));
      }
      assertEquals(strip.countWithQuotas(10), strip.count(10));
      assertEquals(strip.countWithQuotas(6), strip.count(6));
    }
  }

  public void testPackedHalfJoin() {
    for (final Rule rule : Rule.values()) {
      final BalancedDirectionalStrips strip = new BalancedDirectionalStrips(5, rule, Direction.WEST, Direction.NORTHWEST, Direction.SOUTH);
      for (int n = 1; n <= 4; ++n) {
        assertEquals(strip.countWithQuotas(n), strip.count(n));
      }
    }
    final BalancedDirectionalStrips strip = new BalancedDirectionalStrips(6, Rule.SAME_OR_NEXT,
      Direction.NORTH, Direction.NORTHWEST, Direction.NORTHEAST);
    assertEquals(strip.countWithQuotas(3), strip.count(3));
    assertEquals(strip.countWithQuotas(4), strip.count(4));
  }

  public void testPathCoefficient() {
    for (final Rule rule : Rule.values()) {
      for (final Direction direction : new Direction[] {Direction.NORTH, Direction.WEST, Direction.NORTHEAST}) {
        final BalancedDirectionalStrips paths = new BalancedDirectionalStrips(4, rule, direction);
        for (final int n : new int[] {1, 2, 4, 5, 6, 9, 3}) {
          assertEquals(paths.countWithQuotas(n), paths.count(n));
        }
      }
    }
  }

  public void testCellwiseTransfer() {
    for (final Rule rule : Rule.values()) {
      for (final Direction diagonal : new Direction[] {Direction.NORTHWEST, Direction.NORTHEAST, Direction.SOUTHEAST}) {
        final BalancedDirectionalStrips sweep = BalancedDirectionalStrips.cellwise(5, rule, Direction.NORTH, Direction.WEST, diagonal);
        final BalancedDirectionalStrips plain = new BalancedDirectionalStrips(5, rule, Direction.NORTH, Direction.WEST, diagonal);
        for (int n = 1; n <= 5; ++n) {
          assertEquals(plain.countWithQuotas(n), sweep.count(n));
        }
      }
    }
  }
}
