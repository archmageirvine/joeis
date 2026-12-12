package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for balanced monotone arrays.
 * @author Gregory Morse
 */
public class BalancedMonotoneArrayTest extends TestCase {

  private long brute(final int cols, final int q, final int[] cells, final int pos) {
    if (pos == cells.length) {
      final int[] counts = new int[q];
      for (final int value : cells) {
        ++counts[value];
      }
      for (final int count : counts) {
        if (count < cells.length / q || count > (cells.length + q - 1) / q) {
          return 0;
        }
      }
      return 1;
    }
    final int left = pos % cols == 0 ? 0 : cells[pos - 1];
    final int up = pos < cols ? 0 : cells[pos - cols];
    long count = 0;
    for (int v = Math.max(left, up); v < q; ++v) {
      cells[pos] = v;
      count += brute(cols, q, cells, pos + 1);
    }
    return count;
  }

  public void testBruteForce() {
    for (int h = 1; h <= 3; ++h) {
      for (int w = 1; w <= 3; ++w) {
        for (int q = 2; q <= 8; ++q) {
          assertEquals(Z.valueOf(brute(w, q, new int[h * w], 0)), BalancedMonotoneArray.count(h, w, q));
        }
      }
    }
    assertEquals(Z.ONE, BalancedMonotoneArray.count(0, 7, 3));
  }
}
