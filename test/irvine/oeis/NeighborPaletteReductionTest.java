package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests reduced target palettes against enumeration in the original palette.
 * @author Gregory Morse
 */
public class NeighborPaletteReductionTest extends TestCase {

  private static long literal(final int[] a, final int pos, final int rows, final int cols, final int[] target) {
    if (pos == a.length) {
      for (int k = 0; k < a.length; ++k) {
        final int t = target[a[k]];
        final int found = (k % cols > 0 && a[k - 1] == t ? 1 : 0)
          + (k % cols + 1 < cols && a[k + 1] == t ? 1 : 0)
          + (k >= cols && a[k - cols] == t ? 1 : 0)
          + (k / cols + 1 < rows && a[k + cols] == t ? 1 : 0);
        if (found != a[k]) {
          return 0;
        }
      }
      return 1;
    }
    long count = 0;
    for (int x = 0; x < target.length; ++x) {
      a[pos] = x;
      count += literal(a, pos + 1, rows, cols, target);
    }
    return count;
  }

  private static void check(final int[] original, final int... reduced) {
    final NeighborColorCountArray a = new NeighborColorCountArray(1, 1, 1, reduced);
    for (int r = 1; r <= 2; ++r) {
      for (int c = 1; c <= 3; ++c) {
        assertEquals(Z.valueOf(literal(new int[r * c], 0, r, c, original)), a.matrixElement(r, c));
        assertEquals(a.matrixElement(r, c), a.wideStrip(c).a(r));
      }
    }
  }

  public void testReducedPalettes() {
    // Components of any color contain a cell with at most two same-color
    // neighbors. A zero also forbids adjacency with its target in both directions.
    check(new int[] {2, 0, 1, 3, 4}, 2, 0, 1);
    check(new int[] {2, 1, 0, 3, 4}, 2, 1);
    check(new int[] {2, 3, 0, 1, 4}, 2, 3, 0, 1);
    check(new int[] {3, 2, 1, 0, 4}, 3, 2, 1);
    // Neither member of the closed 3/4 pair can occur at the first
    // occupied cell of its top row, which has at most two such neighbors.
    check(new int[] {2, 1, 0, 4, 3}, 2, 1, 0);
    // A four requires all its neighbors to be ones, so it cannot
    // supply the required four-neighbor of a three.
    check(new int[] {2, 1, 0, 4, 1}, 2, 1, 0, 4, 1);
  }

  public void testBinaryDimers() {
    final NeighborColorCountArray a = new NeighborColorCountArray(0, 0, 0, 2, 1);
    for (int n = 0; n <= 3; ++n) {
      assertEquals(Z.valueOf(literal(new int[n * n], 0, n, n, new int[] {2, 1})), a.matrixElement(n, n));
    }
  }

  public void testMiddleRow() {
    final int[] target = {2, 1, 0, 3, 4};
    final NeighborColorCountArray a = new NeighborColorCountArray(1, 1, 1, target);
    for (int n = 1; n <= 3; ++n) {
      final Z expected = Z.valueOf(literal(new int[n * n], 0, n, n, target));
      assertEquals(expected, a.square(n));
      assertEquals(expected, a.matrixElement(n, n));
    }
    // Both halves may carry unequal numbers of open rows.
    final int[] simpler = {2, 0, 1};
    final NeighborColorCountArray b = new NeighborColorCountArray(1, 1, 1, simpler);
    assertEquals(Z.valueOf(literal(new int[8], 0, 4, 2, simpler)), b.matrixElement(4, 2));
  }

  public void testWideStrip() {
    // A one-color board whose cells all require zero neighbors of an
    // unavailable color has exactly one filling at any dimensions.
    final NeighborColorCountArray a = new NeighborColorCountArray(1, 1, 1, 1);
    assertEquals(Z.ONE, a.matrixElement(64, 65));
    assertEquals(Z.ONE, a.wideStrip(64).a(65));
  }

  public void testPackedPromotion() {
    final PackedProfileCounts counts = new PackedProfileCounts();
    counts.add(0, Long.MAX_VALUE, null);
    counts.add(0, 7, null);
    for (int k = 1; k < 80; ++k) {
      counts.add(k, k, null);
    }
    assertEquals(Z.valueOf(Long.MAX_VALUE).add(7), counts.get(0));
    assertEquals(Z.valueOf(79), counts.get(79));
    assertEquals(Z.ZERO, counts.get(80));
  }
}
