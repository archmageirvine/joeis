package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a172.A172562;
import junit.framework.TestCase;

/**
 * Test the power-sum margin method against entry enumeration and the histogram implementation.
 * @author Gregory Morse
 */
public class SmallMarginMatrixTest extends TestCase {

  private static long brute(final int i, final int j, final int bound, final int[] rows, final int[] cols) {
    if (i == rows.length) {
      return 1;
    }
    long result = 0;
    for (int v = 0; v <= Math.min(bound, Math.min(rows[i], cols[j])); ++v) {
      if ((j < cols.length - 1 || v == rows[i]) && (i < rows.length - 1 || v == cols[j])) {
        rows[i] -= v;
        cols[j] -= v;
        result += j == cols.length - 1 ? brute(i + 1, 0, bound, rows, cols) : brute(i, j + 1, bound, rows, cols);
        rows[i] += v;
        cols[j] += v;
      }
    }
    return result;
  }

  public void testSmallCounts() {
    final SmallMarginMatrix seq = new SmallMarginMatrix(1, 1, n -> n, n -> n, n -> 0, n -> 0);
    for (int h = 1; h <= 4; ++h) {
      for (int w = 1; w <= 4; ++w) {
        for (int q = 1; q <= 3; ++q) {
          for (int r = 0; r <= Math.min(4, w * q); ++r) {
            if (h * r % w == 0) {
              final int s = h * r / w;
              final int[] rows = new int[h];
              final int[] cols = new int[w];
              java.util.Arrays.fill(rows, r);
              java.util.Arrays.fill(cols, s);
              final Z expected = Z.valueOf(brute(0, 0, q, rows, cols));
              assertEquals(expected, seq.count(h, w, r, s, q));
              assertEquals(expected, seq.count(w, h, s, r, q));
            }
          }
        }
      }
    }
  }

  public void testSequentialPowers() {
    final SmallMarginMatrix seq = new SmallMarginMatrix(1, 1, n -> 3 * n, n -> n, n -> 2, n -> 6);
    final A172562 reference = new A172562();
    for (int n = 1; n <= 12; ++n) {
      assertEquals(reference.next(), seq.next());
    }
  }
}
