package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks the color rule by enumerating complete arrays.
 * @author Gregory Morse
 */
public class RankedBlockColorArrayTest extends TestCase {

  private static int score(final int[] a, final int w, final int p, final int[] coefficients) {
    final int[] v = {a[p], a[p + 1], a[p + w], a[p + w + 1]};
    Arrays.sort(v);
    int s = 0;
    for (int j = 0; j < v.length; ++j) {
      s += v[j] * coefficients[j];
    }
    return s;
  }

  private static long brute(final int q, final int height, final int width, final int[] coefficients) {
    final int[] a = new int[height * width];
    final int limit = Z.valueOf(q).pow(a.length).intValueExact();
    long count = 0;
    for (int packed = 0; packed < limit; ++packed) {
      int n = packed;
      for (int j = 0; j < a.length; ++j, n /= q) {
        a[j] = n % q;
      }
      boolean valid = true;
      for (int i = 0; i + 1 < height && valid; ++i) {
        for (int j = 0; j + 1 < width; ++j) {
          final int p = i * width + j;
          final int score = score(a, width, p, coefficients);
          if ((j > 0 && score == score(a, width, p - 1, coefficients))
            || (i > 0 && score == score(a, width, p - width, coefficients))) {
            valid = false;
            break;
          }
        }
      }
      if (valid) {
        ++count;
      }
    }
    return count;
  }

  public void testColorings() {
    final int[][] specs = {{0, 0, 1, 0}, {0, 0, 1, 1}, {-1, 1, 0, 1}, {1, -1, -1, 1}};
    for (final int[] coefs : specs) {
      for (int q = 2; q <= 4; ++q) {
        final RankedBlockColorArray a = new RankedBlockColorArray(q, coefs[0], coefs[1], coefs[2], coefs[3]);
        assertEquals(Z.valueOf(brute(q, 2, 3, coefs)), a.matrixElement(1, 2));
        if (q < 4) {
          assertEquals(Z.valueOf(brute(q, 3, 3, coefs)), a.matrixElement(2, 2));
        }
        assertEquals(a.matrixElement(25, 2), a.wideCount(25, 2));
      }
    }
  }
}
