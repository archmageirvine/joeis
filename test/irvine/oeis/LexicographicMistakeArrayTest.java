package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test the counts against direct comparison of rows and columns.
 * @author Gregory Morse
 */
public class LexicographicMistakeArrayTest extends TestCase {

  private void check(final int n, final int k, final boolean reverse) {
    final int[] histogram = new int[n + k - 1];
    final int[] rows = new int[n];
    final int[] cols = new int[k];
    for (int b = 0; b < 1 << (n * k); ++b) {
      Arrays.fill(rows, 0);
      Arrays.fill(cols, 0);
      for (int i = 0; i < n; ++i) {
        for (int j = 0; j < k; ++j) {
          final int bit = (b >> (i * k + j)) & 1;
          rows[i] = 2 * rows[i] + bit;
          cols[j] = 2 * cols[j] + bit;
        }
      }
      int errors = 0;
      for (int i = 1; i < n; ++i) {
        if (rows[i] < rows[i - 1]) {
          ++errors;
        }
      }
      for (int j = 1; j < k; ++j) {
        if (reverse ? cols[j] > cols[j - 1] : cols[j] < cols[j - 1]) {
          ++errors;
        }
      }
      ++histogram[errors];
    }
    for (int e = 0; e < histogram.length; ++e) {
      assertEquals(Z.valueOf(histogram[e]), new LexicographicMistakeArray(2, e, reverse).matrixElement(n, k));
    }
  }

  public void testSmall() {
    for (int n = 1; n <= 4; ++n) {
      for (int k = 1; k <= 3; ++k) {
        check(n, k, true);
        check(n, k, false);
      }
    }
  }
}
