package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for weighted column orbit transfers.
 * @author Gregory Morse
 */
public class ExchangeableModularLineArrayTest extends TestCase {

  private boolean accepts(final int value, final int target, final boolean equal) {
    return (value == target) == equal;
  }

  private long brute(final int height, final int width, final boolean rowEqual, final boolean colEqual) {
    final int configurations = 1 << (height * width);
    long count = 0;
    final int[] columns = new int[width];
    for (int id = 0; id < configurations; ++id) {
      Arrays.fill(columns, 0);
      int code = id;
      boolean valid = true;
      for (int i = 0; i < height && valid; ++i) {
        int row = 0;
        for (int j = 0; j < width; ++j) {
          final int d = code & 1;
          code >>>= 1;
          row = (2 * row + d) % 3;
          columns[j] = (2 * columns[j] + d) % 3;
        }
        valid = accepts(row, 1, rowEqual);
      }
      for (int j = 0; j < width && valid; ++j) {
        valid = accepts(columns[j], 2, colEqual);
      }
      if (valid) {
        ++count;
      }
    }
    return count;
  }

  public void testBruteForce() {
    for (final boolean rowEqual : new boolean[] {false, true}) {
      for (final boolean colEqual : new boolean[] {false, true}) {
        final ExchangeableModularLineArray seq = new ExchangeableModularLineArray(1, 1, 1, 2, 2, 3, 1, rowEqual, 3, 2, colEqual);
        for (int h = 1; h <= 4; ++h) {
          for (int w = 1; w <= 4; ++w) {
            assertEquals(Z.valueOf(brute(h, w, rowEqual, colEqual)), seq.matrixElement(h, w));
          }
        }
      }
    }
  }

  public void testDenseReference() {
    final int[][] parameters = {{2, 2, 3, 3}, {2, 2, 3, 5}, {3, 4, 3, 5}, {2, 3, 3, 5}, {2, 2, 1, 5}};
    for (final int[] p : parameters) {
      final ModularLineArray plain = new ModularLineArray(1, 1, 1, p[0], p[1], p[2], 0, true, p[3], 1, false);
      final ExchangeableModularLineArray seq = new ExchangeableModularLineArray(1, 1, 1, p[0], p[1], p[2], 0, true, p[3], 1, false);
      for (int h = 1; h <= 6; ++h) {
        for (int w = 1; w <= 6; ++w) {
          assertEquals(plain.matrixElement(h, w), seq.matrixElement(h, w));
        }
      }
    }
  }
}
