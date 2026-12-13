package irvine.oeis.ca;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a385.A385414;
import junit.framework.TestCase;

/**
 * Tests of toroidal Life against cell-by-cell simulation.
 * @author Gregory Morse
 */
public class ToroidalLifeTest extends TestCase {

  private static boolean[] step(final boolean[] state, final int width) {
    final boolean[] next = new boolean[state.length];
    for (int y = 0; y < width; ++y) {
      for (int x = 0; x < width; ++x) {
        int count = 0;
        for (int dy = -1; dy <= 1; ++dy) {
          for (int dx = -1; dx <= 1; ++dx) {
            if ((dx != 0 || dy != 0) && state[(y + dy + width) % width * width + (x + dx + width) % width]) {
              ++count;
            }
          }
        }
        next[y * width + x] = count == 3 || (count == 2 && state[y * width + x]);
      }
    }
    return next;
  }

  private static void compare(final int width, final boolean[] start) {
    final ToroidalLife game = new ToroidalLife(width);
    for (int i = 0; i < start.length; ++i) {
      if (start[i]) {
        game.setAlive(i % width, i / width);
      }
    }
    final Set<String> seen = new HashSet<>();
    boolean[] state = start;
    while (seen.add(Arrays.toString(state))) {
      state = step(state, width);
    }
    assertEquals(seen.size(), game.countDistinct());
  }

  public void testSmallTori() {
    final Random random = new Random(385414);
    for (int width = 1; width <= 7; ++width) {
      for (int i = 0; i < 10; ++i) {
        final boolean[] cells = new boolean[width * width];
        for (int j = 0; j < cells.length; ++j) {
          cells[j] = random.nextBoolean();
        }
        compare(width, cells);
      }
    }
  }

  public void testWordAndTorusBoundaries() {
    final int width = 127;
    final boolean[] cells = new boolean[width * width];
    // Independent oscillators cross a word boundary and the toroidal seam.
    for (int k = 62; k <= 64; ++k) {
      cells[width * 24 + k] = true;
    }
    cells[3 * width] = true;
    cells[3 * width + 1] = true;
    cells[4 * width - 1] = true;
    compare(width, cells);
  }

  public void testHilbertExample() {
    final A385414 seq = new A385414();
    for (final long expected : new long[] {2, 2, 3, 24, 70}) {
      assertEquals(Z.valueOf(expected), seq.next());
    }
  }
}
