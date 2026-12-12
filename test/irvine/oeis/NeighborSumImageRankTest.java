package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborSumImageRank.Constraint;
import junit.framework.TestCase;

/**
 * Tests for the ranks of the binary equality maps.
 * @author Gregory Morse
 */
public class NeighborSumImageRankTest extends TestCase {

  private int direct(final int rows, final int cols, final Directions dirs) {
    final int[] equations = new int[rows * cols];
    for (int i = 0; i < equations.length; ++i) {
      final int r = i / cols;
      final int c = i % cols;
      equations[i] = 1 << i;
      for (int j = 0; j < equations.length; ++j) {
        final int dr = j / cols - r;
        final int dc = j % cols - c;
        if (Math.abs(dr) <= 1 && Math.abs(dc) <= 1 && dirs.includes(dr, dc)) {
          equations[i] |= 1 << j;
        }
      }
    }
    final Set<Integer> images = new HashSet<>();
    for (int in = 0; in < 1 << equations.length; ++in) {
      int out = 0;
      for (int i = 0; i < equations.length; ++i) {
        if ((Integer.bitCount(in & equations[i]) & 1) == 0) {
          out |= 1 << i;
        }
      }
      images.add(out);
    }
    return images.size();
  }

  public void testImages() {
    for (final Directions dirs : Directions.values()) {
      for (int r = 1; r <= 4; ++r) {
        for (int c = 1; c <= 4; ++c) {
          if (r * c <= 12) {
            assertEquals(Z.valueOf(direct(r, c, dirs)), Z.ONE.shiftLeft(NeighborSumImageRank.rank(r, c, dirs).intValueExact()));
          }
        }
      }
    }
  }

  private boolean matches(final Constraint rule, final int dr, final int dc) {
    final int r = Math.abs(dr);
    final int c = Math.abs(dc);
    switch (rule) {
      case DIAGONALS:
        return r == 1 && c == 1;
      case KING:
        return Math.max(r, c) == 1;
      case KNIGHT:
        return r + c == 3 && Math.max(r, c) == 2;
      default:
        return r + c == 1;
    }
  }

  public void testAffineConstraints() {
    for (final Constraint rule : Constraint.values()) {
      for (int rows = 1; rows <= 3; ++rows) {
        for (int cols = 1; cols <= 4; ++cols) {
          final int size = rows * cols;
          final int[] neighbors = new int[size];
          for (int i = 0; i < size; ++i) {
            for (int j = 0; j < size; ++j) {
              if (matches(rule, j / cols - i / cols, j % cols - i % cols)) {
                neighbors[i] |= 1 << j;
              }
            }
          }
          int count = 0;
          for (int board = 0; board < 1 << size; ++board) {
            boolean ok = true;
            final int corner = Integer.bitCount(board & neighbors[0]) & 1;
            for (int i = 0; i < size && ok; ++i) {
              final int s = Integer.bitCount(board & neighbors[i]) & 1;
              ok = rule == Constraint.ROOK_ALTERNATION
                ? (corner ^ s) == ((i / cols + i % cols) & 1)
                : (board >> i & 1) != s;
            }
            if (ok) {
              ++count;
            }
          }
          assertEquals(Z.valueOf(count), Z.ONE.shiftLeft(NeighborSumImageRank.logCount(rows, cols, rule).intValueExact()));
        }
      }
    }
  }
}
