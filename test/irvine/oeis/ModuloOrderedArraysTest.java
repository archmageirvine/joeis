package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for residue-ordered permutation arrays.
 * @author Gregory Morse
 */
public class ModuloOrderedArraysTest extends TestCase {

  private long brute(final int[] a, final int columns, final int across, final int down, final int pos, final int used) {
    if (pos == a.length) {
      return 1;
    }
    long count = 0;
    for (int k = 0; k < a.length; ++k) {
      if ((used & (1 << k)) == 0
        && (pos % columns == 0 || a[pos - 1] % across <= k % across)
        && (pos < columns || a[pos - columns] % down <= k % down)) {
        a[pos] = k;
        count += brute(a, columns, across, down, pos + 1, used | (1 << k));
      }
    }
    return count;
  }

  public void testBruteForce() {
    for (int cols = 1; cols <= 4; ++cols) {
      for (int rows = 1; rows * cols <= 8; ++rows) {
        for (int p = 1; p <= 5; ++p) {
          for (int q = 1; q <= 5; ++q) {
            assertEquals(Z.valueOf(brute(new int[rows * cols], cols, p, q, 0, 0)),
              ModuloOrderedArrays.count(rows, cols, p, q));
          }
        }
      }
    }
  }

  public void testTransposition() {
    for (int p = 2; p <= 6; ++p) {
      for (int q = 2; q <= 6; ++q) {
        assertEquals(ModuloOrderedArrays.count(3, 5, p, q), ModuloOrderedArrays.count(5, 3, q, p));
      }
    }
  }

  public void testWideKey() {
    // Both sorts compare the full labels; these are the tableaux of shape 3 by 3.
    assertEquals(Z.valueOf(42), ModuloOrderedArrays.count(3, 3, 10, Integer.MAX_VALUE));
  }
}
