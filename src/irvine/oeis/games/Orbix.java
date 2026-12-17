package irvine.oeis.games;

import java.util.ArrayDeque;
import java.util.Arrays;

import irvine.oeis.FiniteSequence;

/**
 * Orbix positions by minimum number of presses needed to light every button.
 * @author Gregory Morse
 */
public class Orbix extends FiniteSequence {

  private static final int ALL = (1 << 12) - 1;

  private static void fixed(final long[] counts, final int size, final int... cycles) {
    final long[] p = new long[counts.length];
    p[0] = size;
    for (final int cycle : cycles) {
      for (int j = 12; j >= cycle; --j) {
        p[j] += p[j - cycle];
      }
    }
    for (int j = 0; j <= 12; ++j) {
      counts[j] += p[j];
    }
  }

  private static long[] orbits(final boolean reflections) {
    // In type 1 every position corresponds to a unique subset of buttons.
    // Apply Burnside to the action on the twelve faces of a dodecahedron.
    final long[] counts = new long[13];
    fixed(counts, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1);
    fixed(counts, 15, 2, 2, 2, 2, 2, 2);
    fixed(counts, 20, 3, 3, 3, 3);
    fixed(counts, 24, 1, 1, 5, 5);
    if (reflections) {
      fixed(counts, 1, 2, 2, 2, 2, 2, 2);
      fixed(counts, 15, 1, 1, 1, 1, 2, 2, 2, 2);
      fixed(counts, 20, 6, 6);
      fixed(counts, 24, 2, 10);
    }
    for (int j = 0; j <= 12; ++j) {
      counts[j] /= reflections ? 120 : 60;
    }
    return counts;
  }

  private static int[] neighbours() {
    // Opposite faces differ by six. Each pole is surrounded by a pentagon.
    final int[] adj = new int[12];
    for (int pole = 0; pole < 12; pole += 6) {
      for (int i = 0; i < 5; ++i) {
        adj[pole] |= 1 << (pole + 1 + i);
        int mask = 1 << pole;
        for (int k = 1; k <= 4; ++k) {
          final int ring = k == 1 || k == 4 ? pole : 6 - pole;
          mask |= 1 << (ring + 1 + (i + k) % 5);
        }
        adj[pole + 1 + i] = mask;
      }
    }
    return adj;
  }

  private static long[] distances(final int type) {
    final int[] adj = neighbours();
    final long[] counts = new long[ALL + 1];
    final boolean[] seen = new boolean[ALL + 1];
    final ArrayDeque<Integer> queue = new ArrayDeque<>();
    queue.add(ALL);
    seen[ALL] = true;
    int depth = 0;
    while (!queue.isEmpty()) {
      counts[depth++] = queue.size();
      for (int left = queue.size(); left > 0; --left) {
        final int state = queue.remove();
        // Search backwards. A pressed button is lit after any legal move.
        for (int bits = state; bits != 0; bits &= bits - 1) {
          final int i = Integer.numberOfTrailingZeros(bits);
          if (type == 4 && (state & (1 << ((i + 6) % 12))) == 0) {
            continue;
          }
          for (int j = 0; j < (type == 4 ? 2 : 1); ++j) {
            final int change = j == 1 ? ALL ^ (1 << i) : type == 3 ? ALL ^ adj[i] : adj[i];
            final int prev = state ^ change;
            if (!seen[prev]) {
              seen[prev] = true;
              queue.add(prev);
            }
          }
        }
      }
    }
    return Arrays.copyOf(counts, depth);
  }

  /**
   * Construct the distribution for game type 1.
   * @param reflections identify mirror images as well as rotations
   */
  protected Orbix(final boolean reflections) {
    super(0, FINITE, orbits(reflections));
  }

  /**
   * Construct the distribution for a restricted game.
   * @param type game type (2, 3 or 4)
   */
  protected Orbix(final int type) {
    super(0, FINITE, distances(type));
  }
}
