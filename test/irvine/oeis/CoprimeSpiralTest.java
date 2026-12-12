package irvine.oeis;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CoprimeSpiral.Distinct;
import irvine.util.Pair;
import junit.framework.TestCase;

/**
 * Checks the spiral walk and greedy choice with direct shell coordinates.
 * @author Gregory Morse
 */
public class CoprimeSpiralTest extends TestCase {

  private static Pair<Integer, Integer> cell(final int i) {
    if (i == 0) {
      return new Pair<>(0, 0);
    }
    int r = 1;
    while ((2 * r + 1) * (2 * r + 1) <= i) {
      ++r;
    }
    final int t = i - (2 * r - 1) * (2 * r - 1);
    final int k = t % (2 * r);
    switch (t / (2 * r)) {
      case 0:
        return new Pair<>(r, r - 1 - k);
      case 1:
        return new Pair<>(r - 1 - k, -r);
      case 2:
        return new Pair<>(-r, -r + 1 + k);
      default:
        return new Pair<>(-r + 1 + k, r);
    }
  }

  private static boolean admissible(final Map<Pair<Integer, Integer>, Integer> grid, final boolean diagonal,
                                    final int x, final int y, final int value) {
    for (final Map.Entry<Pair<Integer, Integer>, Integer> e : grid.entrySet()) {
      final int u = Math.abs(e.getKey().left() - x);
      final int v = Math.abs(e.getKey().right() - y);
      if ((diagonal ? Math.max(u, v) : u + v) == 1 && Functions.GCD.i(e.getValue(), value) > 1) {
        return false;
      }
    }
    return true;
  }

  public void testSingleSpiral() {
    for (final boolean diagonal : new boolean[] {false, true}) {
      final Map<Pair<Integer, Integer>, Integer> grid = new HashMap<>();
      final Set<Integer> used = new HashSet<>();
      final CoprimeSpiral seq = new CoprimeSpiral(diagonal);
      for (int i = 0; i < 160; ++i) {
        final Pair<Integer, Integer> p = cell(i);
        int v = 1;
        while (used.contains(v) || !admissible(grid, diagonal, p.left(), p.right(), v)) {
          ++v;
        }
        assertEquals(Z.valueOf(v), seq.next());
        grid.put(p, v);
        used.add(v);
      }
    }
  }

  public void testArmProjections() {
    for (final boolean diagonal : new boolean[] {false, true}) {
      for (final Distinct policy : Distinct.values()) {
        final CoprimeSpiral full = new CoprimeSpiral(diagonal, policy, -1);
        final CoprimeSpiral[] arms = new CoprimeSpiral[4];
        for (int j = 0; j < arms.length; ++j) {
          arms[j] = new CoprimeSpiral(diagonal, policy, j);
        }
        for (int n = 0; n < 100; ++n) {
          for (final CoprimeSpiral arm : arms) {
            assertEquals(full.next(), arm.next());
          }
        }
      }
    }
  }
}
