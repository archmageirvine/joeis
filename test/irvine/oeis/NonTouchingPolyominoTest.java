package irvine.oeis;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.NonTouchingPolyominoSequence.Symmetry;
import junit.framework.TestCase;

/**
 * Independent tests for isolated polyominoes on small square boards.
 * @author Gregory Morse
 */
public class NonTouchingPolyominoTest extends TestCase {

  private static boolean symmetric(final int board, final int n, final Symmetry symmetry) {
    for (int r = 0; r < n; ++r) {
      for (int c = 0; c < n; ++c) {
        final int cell = (board >>> (r * n + c)) & 1;
        switch (symmetry) {
          case HORIZONTAL:
            if (cell != ((board >>> ((n - 1 - r) * n + c)) & 1)) {
              return false;
            }
            break;
          case AXES:
            if (cell != ((board >>> ((n - 1 - r) * n + c)) & 1)
                || cell != ((board >>> (r * n + n - 1 - c)) & 1)) {
              return false;
            }
            break;
          case DIAGONAL:
            if (cell != ((board >>> (c * n + r)) & 1)) {
              return false;
            }
            break;
          case DIAGONALS:
            if (cell != ((board >>> (c * n + r)) & 1)
                || cell != ((board >>> ((n - 1 - c) * n + n - 1 - r)) & 1)) {
              return false;
            }
            break;
          case DIHEDRAL:
            if (cell != ((board >>> (c * n + r)) & 1)
                || cell != ((board >>> (c * n + n - 1 - r)) & 1)) {
              return false;
            }
            break;
          case QUARTER_TURN:
            if (cell != ((board >>> (c * n + n - 1 - r)) & 1)) {
              return false;
            }
            break;
          case HALF_TURN:
            if (cell != ((board >>> ((n - 1 - r) * n + n - 1 - c)) & 1)) {
              return false;
            }
            break;
          default:
            break;
        }
      }
    }
    return true;
  }

  private static boolean triominoComponents(final int board, final int n, final int[] neighbors, final boolean straight) {
    int remaining = board;
    while (remaining != 0) {
      final int first = Integer.numberOfTrailingZeros(remaining);
      int frontier = 1 << first;
      int seen = 0;
      boolean row = true;
      boolean col = true;
      while (frontier != 0) {
        final int t = Integer.numberOfTrailingZeros(frontier);
        final int bit = 1 << t;
        seen |= bit;
        frontier = (frontier ^ bit) | (neighbors[t] & remaining & ~seen);
        row &= t / n == first / n;
        col &= t % n == first % n;
      }
      if (Integer.bitCount(seen) != 3 || (row || col) != straight) {
        return false;
      }
      remaining &= ~seen;
    }
    return true;
  }

  private void checkTriominoes(final String shape, final boolean straight) {
    final Symmetry[] modes = Symmetry.values();
    final Sequence[] seqs = new Sequence[modes.length];
    final Sequence[] placements = new Sequence[modes.length];
    for (int k = 0; k < modes.length; ++k) {
      seqs[k] = new NonTouchingPolyominoSequence(0, shape, modes[k]);
      placements[k] = new NonTouchingPolyominoSequence(0, shape, modes[k], true);
    }
    for (int n = 0; n <= 4; ++n) {
      final int[] counts = new int[modes.length];
      final int[] neighbors = new int[n * n];
      for (int a = 0; a < neighbors.length; ++a) {
        for (int b = 0; b < neighbors.length; ++b) {
          if (Math.abs(a / n - b / n) + Math.abs(a % n - b % n) == 1) {
            neighbors[a] |= 1 << b;
          }
        }
      }
      for (int bits = 0; bits < 1 << neighbors.length; ++bits) {
        if (triominoComponents(bits, n, neighbors, straight)) {
          for (int k = 0; k < modes.length; ++k) {
            if (symmetric(bits, n, modes[k])) {
              ++counts[k];
            }
          }
        }
      }
      for (int k = 0; k < modes.length; ++k) {
        assertEquals(Z.valueOf(counts[k]), seqs[k].next());
        assertEquals(Z.valueOf(counts[k]), placements[k].next());
      }
    }
  }

  public void testStraightComponents() {
    checkTriominoes("111", true);
  }

  public void testCornerComponents() {
    checkTriominoes("11-10", false);
  }

  public void testWideFrontier() {
    final String[] rows = new String[9];
    Arrays.fill(rows, "111111111");
    final Sequence seq = new NonTouchingPolyominoSequence(8, String.join("-", rows), Symmetry.NONE);
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.TWO, seq.next());
  }

  public void testPlacementFrontier() {
    for (final Symmetry sym : Symmetry.values()) {
      final Sequence cells = new NonTouchingPolyominoSequence(1, "110-111-011", sym);
      final Sequence placements = new NonTouchingPolyominoSequence(1, "110-111-011", sym, true);
      for (int n = 1; n <= 10; ++n) {
        assertEquals(cells.next(), placements.next());
      }
    }
  }

  public void testReusedSlots() {
    final int size = 200;
    // Independent sets on a path. Two slots suffice because a bit is
    // retired before its next use; exercise both packed widths and Z.
    for (final int first : new int[] {1, 63, 127}) {
      final NonTouchingPlacementCounter counter = new NonTouchingPlacementCounter();
      final Z[] live = new Z[size];
      for (int i = 0; i < size; ++i) {
        final Z footprint = i == 0 ? Z.ONE : Z.ONE.setBit(first + (i & 1));
        live[i] = i == size - 1 ? Z.ZERO : Z.ZERO.setBit(first + ((i + 1) & 1));
        counter.add(i, footprint, live[i]);
      }
      assertEquals(Functions.FIBONACCI.z(size + 2), counter.countFixedSlots(live));
    }
  }
}
