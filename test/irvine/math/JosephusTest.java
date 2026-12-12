package irvine.math;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntToLongFunction;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Independent circle simulation for Josephus positions.
 * @author Gregory Morse
 */
public class JosephusTest extends TestCase {

  private int[] simulate(final int n, final IntToLongFunction step, final boolean reverse) {
    final List<Integer> circle = new ArrayList<>();
    for (int j = 0; j < n; ++j) {
      circle.add(j);
    }
    final int[] eliminated = new int[n];
    int p = 0;
    int direction = 1;
    for (int j = 0; j < n; ++j) {
      p = Math.floorMod(p + direction * ((step.applyAsLong(j + 1) - 1) % circle.size()), circle.size());
      eliminated[j] = circle.remove(p);
      if (reverse) {
        direction = -direction;
      }
      if (direction < 0) {
        --p;
      }
    }
    return eliminated;
  }

  public void testSchedules() {
    final IntToLongFunction[] steps = {
      j -> 2, j -> 6, j -> j + 1L, j -> (j & 1) + 1L, j -> j == 1 ? 1 : 3,
      j -> Long.MAX_VALUE - j,
    };
    for (int n = 1; n <= 49; ++n) {
      for (final IntToLongFunction step : steps) {
        final int[] e = simulate(n, step, false);
        final int[] p = Josephus.permutation(n, step);
        for (int k = 0; k < n; ++k) {
          assertEquals(e[k], p[k]);
          assertEquals(1 + e[k], Josephus.eliminated(n, k + 1, step));
          if (e[k] == 0) {
            assertEquals(k + 1, Josephus.firstRank(n, step));
          }
        }
      }
      for (int k = 1; k <= 9; ++k) {
        final int step = k;
        assertEquals(1 + simulate(n, j -> step, false)[n - 1], Josephus.survivor(n, Z.valueOf(step)));
      }
    }
  }

  public void testReversingDirection() {
    for (int n = 1; n < 85; ++n) {
      final int step = n;
      assertEquals(1 + simulate(n, j -> step, true)[n - 1], Josephus.reversingSurvivor(n));
    }
  }
}
