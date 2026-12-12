package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for directional prefix-sum avoidance arrays.
 * @author Gregory Morse
 */
public class DirectionalPrefixAvoidanceSequenceTest extends TestCase {

  private long brute(final int rows, final int cols, final int q, final int[] shifts, final int[][] grid, final int cell) {
    if (cell == rows * cols) {
      return 1;
    }
    final int r = cell / cols;
    final int c = cell % cols;
    int west = 0;
    int north = 0;
    int nw = 0;
    int ne = 0;
    for (int k = 0; k < c; ++k) {
      west += grid[r][k];
    }
    for (int k = 0; k < r; ++k) {
      north += grid[k][c];
    }
    for (int k = 1; k <= r && k <= c; ++k) {
      nw += grid[r - k][c - k];
    }
    for (int k = 1; k <= r && k + c < cols; ++k) {
      ne += grid[r - k][c + k];
    }
    long count = 0;
    for (int x = 0; x < q; ++x) {
      if (x != (west + shifts[0]) % q && x != (north + shifts[1]) % q
          && (shifts[2] < 0 || x != (nw + shifts[2]) % q) && (shifts[3] < 0 || x != (ne + shifts[3]) % q)) {
        grid[r][c] = x;
        count += brute(rows, cols, q, shifts, grid, cell + 1);
      }
    }
    return count;
  }

  public void testDirections() {
    final int[][] cases = {{3, 0, 1, 1, -1}, {4, 0, 1, 2, 3}, {4, 1, 2, -1, -1}, {4, 1, 1, 0, 1}, {5, 2, 1, 3, 0}};
    for (final int[] a : cases) {
      final int[] shifts = {a[1], a[2], a[3], a[4]};
      for (int r = 1; r <= 3; ++r) {
        for (int c = 1; c <= 4; ++c) {
          if (r * c <= 9) {
            final Z expected = Z.valueOf(brute(r, c, a[0], shifts, new int[r][c], 0));
            final Sequence rows = new DirectionalPrefixAvoidanceSequence(c, a[0], a[1], a[2], a[3], a[4], false);
            final Sequence cols = new DirectionalPrefixAvoidanceSequence(r, a[0], a[1], a[2], a[3], a[4], true);
            assertEquals(expected, rows.skip(r - 1L).next());
            assertEquals(expected, cols.skip(c - 1L).next());
          }
        }
      }
    }
  }

  public void testTable() {
    final Sequence table = new DirectionalPrefixAvoidanceSequence.Table(4, 1, 0, 1, 0);
    final int[] shifts = {1, 0, 1, 0};
    for (int diagonal = 2; diagonal <= 6; ++diagonal) {
      for (int r = 1; r < diagonal; ++r) {
        final int c = diagonal - r;
        assertEquals(Z.valueOf(brute(r, c, 4, shifts, new int[r][c], 0)), table.next());
      }
    }
  }

  public void testWideFrontier() {
    final int[] shifts = {0, 1, 2, 2};
    final Sequence seq = new DirectionalPrefixAvoidanceSequence(11, 4, 0, 1, 2, 2, false);
    assertEquals(Z.valueOf(brute(1, 11, 4, shifts, new int[1][11], 0)), seq.next());
  }

  public void testPromotion() {
    // At width one, a northwest constraint forbids the value zero,
    // so four column-prefix residues suffice for this independent check.
    final Sequence seq = new DirectionalPrefixAvoidanceSequence(1, 4, 0, 0, 0, -1, false);
    final Sequence dense = new DirectionalPrefixAvoidanceSequence(1, 4, 0, 0, -1, -1, false);
    Z[] totals = {Z.ONE, Z.ZERO, Z.ZERO, Z.ZERO};
    for (int n = 0; n < 180; ++n) {
      final Z[] next = {Z.ZERO, Z.ZERO, Z.ZERO, Z.ZERO};
      for (int r = 0; r < totals.length; ++r) {
        for (int x = 1; x < totals.length; ++x) {
          if (x != r) {
            final int t = (r + x) & 3;
            next[t] = next[t].add(totals[r]);
          }
        }
      }
      Z total = Z.ZERO;
      for (final Z value : next) {
        total = total.add(value);
      }
      assertEquals(total, seq.next());
      assertEquals(total, dense.next());
      totals = next;
    }
  }
}
