package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.lattice.DiamondPolytypeLattice;
import irvine.math.lattice.Lattice;
import irvine.math.lattice.Lattices;
import irvine.math.lattice.TetrastixLattice;
import irvine.math.z.Z;
import irvine.oeis.a008.A008253;
import irvine.oeis.a008.A008264;
import irvine.oeis.a336.A336627;
import irvine.oeis.a337.A337642;
import irvine.oeis.a342.A342235;
import junit.framework.TestCase;

/**
 * Check exact shell traversal, layer shifts and the expanding Conant construction.
 * @author Gregory Morse
 */
public class CoordinationShellSequenceTest extends TestCase {

  private void compare(final Sequence a, final Sequence b, final int terms) {
    for (int n = 0; n < terms; ++n) {
      assertEquals("index " + n, a.next(), b.next());
    }
  }

  public void testKnownLattices() {
    final Lattice manhattan = Lattices.MANHATTAN;
    compare(new A336627(), new CoordinationShellSequence(manhattan, manhattan.origin(), true), 36);
    final Lattice diamond = new DiamondPolytypeLattice("ABC");
    compare(new A008253(), new CoordinationShellSequence(diamond, diamond.origin(), false), 28);
    final Lattice lonsdaleite = new DiamondPolytypeLattice("AB");
    compare(new A008264(), new CoordinationShellSequence(lonsdaleite, lonsdaleite.origin(), false), 28);
  }

  public void testUndirectedFrontier() {
    final Lattice tetrastix = new TetrastixLattice();
    compare(new CoordinationShellSequence(tetrastix, tetrastix.origin(), true), new A342235(), 30);
  }

  private static void draw(final boolean[][] dots, final int step, final boolean transpose) {
    for (int a = step / 2; a < dots.length; a += step) {
      boolean before = false;
      boolean cut = false;
      for (int b = 0; b < dots.length; ++b) {
        final int x = transpose ? b : a;
        final int y = transpose ? a : b;
        final boolean crossing = dots[x][y];
        if (before && !crossing) {
          cut = !cut;
        }
        dots[x][y] |= cut;
        before = crossing;
      }
    }
  }

  public void testConantAgainstUncompressedPatch() {
    final int width = 128;
    final boolean[][] dots = new boolean[width][width];
    for (int i = 0; i < width; ++i) {
      dots[i][0] = true;
      dots[0][i] = true;
    }
    for (int step = width; step >= 4; step /= 2) {
      draw(dots, step, false);
      draw(dots, step, true);
    }
    final int[][] edges = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    Set<Integer> frontier = Set.of(0);
    final Set<Integer> seen = new HashSet<>(frontier);
    final Sequence seq = new A337642();
    for (int n = 0; n < 36; ++n) {
      assertEquals("index " + n, Z.valueOf(frontier.size()), seq.next());
      final Set<Integer> next = new HashSet<>();
      for (final int point : frontier) {
        for (final int[] edge : edges) {
          final int dx = edge[0];
          final int dy = edge[1];
          int x = point / width;
          int y = point % width;
          while (x + dx >= 0 && y + dy >= 0 && dots[x + dx][y + dy]) {
            x += 2 * dx;
            y += 2 * dy;
            final boolean horizontal = (x > 0 && dots[x - 1][y]) || dots[x + 1][y];
            final boolean vertical = (y > 0 && dots[x][y - 1]) || dots[x][y + 1];
            if (horizontal && vertical) {
              final int p = x * width + y;
              if (seen.add(p)) {
                next.add(p);
              }
              break;
            }
          }
        }
      }
      frontier = next;
    }
  }
}
