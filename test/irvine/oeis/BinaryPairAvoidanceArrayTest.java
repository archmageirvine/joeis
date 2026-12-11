package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for the pair reduction of forbidden binary triples.
 * @author Gregory Morse
 */
public class BinaryPairAvoidanceArrayTest extends TestCase {

  private static boolean accepts(final int bits, final int n, final int k, final int gap, final boolean diagonal) {
    for (int r = 0; r < n; ++r) {
      for (int c = 0; c < k; ++c) {
        final int i = r * k + c;
        for (int direction = 0; direction < (diagonal ? 3 : 2); ++direction) {
          final int dr = direction == 0 ? 0 : 1;
          final int dc = direction == 1 ? 0 : 1;
          if (r + 2 * dr < n && c + 2 * dc < k) {
            final int step = dr * k + dc;
            final int word = ((bits >>> i & 1) << 2) | ((bits >>> (i + step) & 1) << 1) | (bits >>> (i + 2 * step) & 1);
            if (word == 0 || word == gap) {
              return false;
            }
          }
        }
      }
    }
    return true;
  }

  public void testBruteForce() {
    for (int gap = 1; gap <= 2; ++gap) {
      for (final boolean diagonal : new boolean[] {false, true}) {
        final BinaryPairAvoidanceArray array = new BinaryPairAvoidanceArray(gap, diagonal);
        for (int n = 1; n <= 4; ++n) {
          for (int k = 1; k <= 4; ++k) {
            long total = 0;
            for (int bits = 0; bits < 1 << (n * k); ++bits) {
              if (accepts(bits, n, k, gap, diagonal)) {
                ++total;
              }
            }
            assertEquals(Z.valueOf(total), array.count(n, k));
          }
        }
      }
    }
  }

  public void testWideTransfer() {
    final BinaryPairAvoidanceArray array = new BinaryPairAvoidanceArray(1, false);
    for (int n = 1; n <= 6; ++n) {
      for (int k = 1; k <= 6; ++k) {
        assertEquals(array.count(n + 1, k + 1),
          BinaryPairAvoidanceArray.rookCount(n, k).multiply(Functions.FIBONACCI.z(n + 2))
            .multiply(Functions.FIBONACCI.z(k + 2)).multiply2());
      }
    }
  }
}
