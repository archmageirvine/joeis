package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.SymmetricSquareMatrixMarginSequence.Symmetry;
import junit.framework.TestCase;

/**
 * Counts literal cell orbits to verify the paired-margin specializations.
 * @author Gregory Morse
 */
public class SquareMarginSymmetriesTest extends TestCase {

  private List<int[]> orbits(final int side, final Symmetry mode) {
    final List<int[]> result = new ArrayList<>();
    final Set<Integer> seen = new HashSet<>();
    for (int r = 0; r < side; ++r) {
      for (int c = 0; c < side; ++c) {
        if (!seen.contains(r * side + c)) {
          final int u = side - 1 - r;
          final int v = side - 1 - c;
          final int[] cells;
          if (mode == Symmetry.DIHEDRAL) {
            cells = new int[] {r * side + c, c * side + u, u * side + v, v * side + r,
              c * side + r, u * side + c, v * side + u, r * side + v};
          } else if (mode == Symmetry.QUARTER_TURN) {
            cells = new int[] {r * side + c, c * side + u, u * side + v, v * side + r};
          } else {
            cells = new int[] {r * side + c, c * side + r, u * side + v, v * side + u};
          }
          final int[] multiplicity = new int[side];
          for (final int cell : cells) {
            if (seen.add(cell)) {
              ++multiplicity[cell / side];
            }
          }
          result.add(multiplicity);
        }
      }
    }
    return result;
  }

  private long brute(final List<int[]> orbits, final int orbit, final int[] remaining) {
    if (orbit == orbits.size()) {
      for (final int sum : remaining) {
        if (sum != 0) {
          return 0;
        }
      }
      return 1;
    }
    final int[] multiplicity = orbits.get(orbit);
    int bound = Integer.MAX_VALUE;
    for (int r = 0; r < remaining.length; ++r) {
      if (multiplicity[r] != 0) {
        bound = Math.min(bound, remaining[r] / multiplicity[r]);
      }
    }
    long count = 0;
    for (int root = 0; root * root <= bound; ++root) {
      final int square = root * root;
      for (int r = 0; r < remaining.length; ++r) {
        remaining[r] -= square * multiplicity[r];
      }
      count += brute(orbits, orbit + 1, remaining);
      for (int r = 0; r < remaining.length; ++r) {
        remaining[r] += square * multiplicity[r];
      }
    }
    return count;
  }

  private void check(final Symmetry mode) {
    for (int side = 1; side <= 5; ++side) {
      final List<int[]> orbits = orbits(side, mode);
      for (int margin = 0; margin <= 6; ++margin) {
        final int[] remaining = new int[side];
        Arrays.fill(remaining, margin);
        final Sequence seq = new SymmetricSquareMatrixMarginSequence(side, margin, mode);
        assertEquals(Z.valueOf(brute(orbits, 0, remaining)), seq.next());
      }
    }
  }

  public void testBothDiagonals() {
    check(Symmetry.BOTH_DIAGONALS);
  }

  public void testQuarterTurn() {
    check(Symmetry.QUARTER_TURN);
  }

  public void testDihedral() {
    check(Symmetry.DIHEDRAL);
  }
}
