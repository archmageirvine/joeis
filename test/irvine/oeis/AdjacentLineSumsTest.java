package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.AdjacentLineSums.Rule;
import junit.framework.TestCase;

/**
 * Test both orientations against all small rectangles.
 * @author Gregory Morse
 */
public class AdjacentLineSumsTest extends TestCase {

  private long brute(final Rule rule, final int rows, final int cols, final int base) {
    final int[] sums = new int[cols];
    long count = 0;
    for (int t = Z.valueOf(base).pow(rows * cols).intValueExact() - 1; t >= 0; --t) {
      int v = t;
      Arrays.fill(sums, 0);
      int target = 0;
      boolean valid = true;
      for (int i = 0; i < rows; ++i) {
        int sum = 0;
        for (int j = 0; j < cols; ++j) {
          sum += v % base;
          sums[j] += v % base;
          v /= base;
        }
        valid &= i == 0 || (rule == Rule.EQUAL_ROWS ? target == sum : rule == Rule.UNEQUAL ? target != sum : target <= sum);
        target = sum;
      }
      for (int j = 1; j < cols; ++j) {
        valid &= rule == Rule.NONDECREASING ? sums[j] >= sums[j - 1] : sums[j] != sums[j - 1];
      }
      if (valid) {
        ++count;
      }
    }
    return count;
  }

  public void testSmall() {
    for (final Rule rule : Rule.values()) {
      for (int base = 2; base <= 4; ++base) {
        final AdjacentLineSums array = new AdjacentLineSums(rule, base - 1);
        for (int n = 1; n <= 4; ++n) {
          for (int k = 1; k <= 4 && n * k <= 8; ++k) {
            assertEquals(Z.valueOf(brute(rule, n, k, base)), array.matrixElement(n, k));
          }
        }
      }
    }
  }
}
