package irvine.oeis.array;

import irvine.oeis.array.OrderedSymmetricBinary.Rule;
import junit.framework.TestCase;

/**
 * Check all symmetric four-by-four binary matrices.
 * @author Gregory Morse
 */
public class OrderedSymmetricBinaryTest extends TestCase {

  private boolean valid(final int mask, final boolean gray, final boolean strict, final int limit) {
    int prev = -1;
    for (int i = 0; i < 4; ++i) {
      int row = 0;
      for (int j = 0; j < 4; ++j) {
        final int r = Math.max(i, j);
        row = 2 * row + ((mask >>> (r * (r + 1) / 2 + Math.min(i, j))) & 1);
      }
      if (Integer.bitCount(row) > limit) {
        return false;
      }
      if (gray) {
        row ^= row >>> 1;
        row ^= row >>> 2;
      }
      if (row < prev || (strict && row == prev)) {
        return false;
      }
      prev = row;
    }
    return true;
  }

  public void testOrder() {
    for (final boolean gray : new boolean[] {true, false}) {
      for (final boolean strict : new boolean[] {true, false}) {
        for (int k = 1; k <= 4; ++k) {
          int count = 0;
          for (int mask = 0; mask < 1024; ++mask) {
            if (valid(mask, gray, strict, k)) {
              ++count;
            }
          }
          final OrderedSymmetricBinary seq = new OrderedSymmetricBinary(gray, strict, Rule.LIMIT, k);
          seq.next();
          seq.next();
          seq.next();
          assertEquals(count, seq.next().intValueExact());
        }
      }
    }
  }
}
