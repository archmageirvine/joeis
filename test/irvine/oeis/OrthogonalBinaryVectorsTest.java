package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests for orthogonal two-valued vectors.
 * @author Gregory Morse
 */
public class OrthogonalBinaryVectorsTest extends TestCase {

  private static long literal(final int n, final int a, final int b) {
    final int length = n * (a + b);
    final int size = 1 << length;
    long count = 0;
    for (int u = 0; u < size; ++u) {
      for (int v = u + 1; v < size; ++v) {
        int dot = 0;
        for (int k = 0; k < length; ++k) {
          final int bit = 1 << k;
          dot += ((u & bit) == 0 ? -a : b) * ((v & bit) == 0 ? -a : b);
        }
        if (dot == 0) {
          ++count;
        }
      }
    }
    return count;
  }

  public void testLiteral() {
    for (int n = 1; n <= 4; ++n) {
      for (int a = 1; a <= 3; ++a) {
        for (int b = a; b <= 7 && (a + b) * n <= 9; ++b) {
          if (a == 1 || (a == 2 && (b & 1) != 0) || (a == 3 && b % 3 != 0)) {
            assertEquals(Z.valueOf(literal(n, a, b)), OrthogonalBinaryVectors.count(n, a, b));
          }
        }
      }
    }
  }

  public void testRatioOrder() {
    final OrthogonalBinaryVectors.ByRatio ratios = new OrthogonalBinaryVectors.ByRatio();
    assertEquals(Z.valueOf(literal(1, 2, 5)), ratios.count(8, 1));
    assertEquals(Z.valueOf(literal(1, 1, 2)), ratios.count(2, 1));
    assertEquals(Z.valueOf(literal(1, 1, 1)), ratios.count(1, 1));
  }
}
