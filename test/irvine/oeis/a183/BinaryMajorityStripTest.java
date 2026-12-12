package irvine.oeis.a183;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Checks binary strip counts against colorings with upper-left cell fixed.
 * @author Gregory Morse
 */
public class BinaryMajorityStripTest extends TestCase {

  private static long count(final int rows, final int cols, final boolean king) {
    long total = 0;
    for (int mask = 0; mask < 1 << (rows * cols); mask += 2) {
      boolean valid = true;
      for (int i = 0; i < rows * cols && valid; ++i) {
        final int y = i / cols;
        final int x = i % cols;
        int degree = 0;
        int equal = 0;
        for (int r = Math.max(0, y - 1); r <= Math.min(rows - 1, y + 1); ++r) {
          for (int c = Math.max(0, x - 1); c <= Math.min(cols - 1, x + 1); ++c) {
            if ((r != y || c != x) && (king || r == y || c == x)) {
              ++degree;
              final int j = r * cols + c;
              if (((mask >>> i ^ mask >>> j) & 1) == 0) {
                ++equal;
              }
            }
          }
        }
        valid = 2 * equal <= degree;
      }
      if (valid) {
        ++total;
      }
    }
    return total;
  }

  private void check(final Sequence seq, final int cols, final boolean king) {
    for (int rows = 1; rows <= 2; ++rows) {
      assertEquals(Z.valueOf(count(rows, cols, king)), seq.next());
    }
  }

  public void testStrips() {
    check(new A183307(), 6, false);
    check(new A183308(), 7, false);
    check(new A183384(), 5, true);
  }
}
