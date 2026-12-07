package irvine.oeis;

import java.util.function.Predicate;

import irvine.math.z.Z;
import irvine.oeis.BlockConstraintArray.Rule;
import junit.framework.TestCase;

/**
 * Independent enumeration tests for local array rules and uniform margins.
 * @author Gregory Morse
 */
public class GridCountingTest extends TestCase {

  private static Z brute(final int rows, final int cols, final int alphabet, final Predicate<int[]> test) {
    final int[] a = new int[rows * cols];
    final int limit = Z.valueOf(alphabet).pow(a.length).intValueExact();
    int total = 0;
    for (int code = 0; code < limit; ++code) {
      int n = code;
      for (int i = 0; i < a.length; ++i, n /= alphabet) {
        a[i] = n % alphabet;
      }
      if (test.test(a)) {
        ++total;
      }
    }
    return Z.valueOf(total);
  }

  private static boolean stress(final int[] a, final int width) {
    for (int i = 0; i + width < a.length; ++i) {
      if (i % width != width - 1) {
        final int y = a[i + 1];
        final int z = a[i + width];
        final int w = a[i + width + 1];
        if (Math.abs(a[i] + w - y - z) != 1 || a[i] == y || a[i] == z || y == w || z == w) {
          return false;
        }
      }
    }
    return true;
  }

  private static boolean avoid(final int[] a, final int width) {
    for (int i = 0; i < a.length; ++i) {
      if (i % width + 2 < width && a[i] == 0 && a[i + 1] == 0 && a[i + 2] == 1) {
        return false;
      }
      if (i + 2 * width < a.length && a[i] == 1 && a[i + width] == 0 && a[i + 2 * width] == 0) {
        return false;
      }
    }
    return true;
  }

  private static boolean margins(final int[] a, final int width, final int r, final int s) {
    final int[] rows = new int[a.length / width];
    final int[] cols = new int[width];
    for (int i = 0; i < a.length; ++i) {
      rows[i / width] += a[i];
      cols[i % width] += a[i];
    }
    for (final int n : rows) {
      if (n != r) {
        return false;
      }
    }
    for (final int n : cols) {
      if (n != s) {
        return false;
      }
    }
    return true;
  }

  public void testBlocksAndTriples() {
    final BlockConstraintArray blocks = new BlockConstraintArray(1, 1, 1, 3, Rule.STRESS, true, 1);
    final BinaryPatternArray triples = new BinaryPatternArray(1, 1, 1, "001", "100");
    for (int h = 2; h <= 3; ++h) {
      for (int w = 2; w <= 3; ++w) {
        final int width = w;
        assertEquals(brute(h, w, 3, a -> stress(a, width)), blocks.matrixElement(h, w));
      }
      for (int w = 2; w <= 4; ++w) {
        final int width = w;
        assertEquals(brute(h, w, 2, a -> avoid(a, width)), triples.matrixElement(h, w));
        final int transpose = h;
        assertEquals(brute(w, h, 2, a -> avoid(a, transpose)), triples.matrixElement(w, h));
      }
    }
  }

  public void testBoundedMargins() {
    for (int r = 0; r <= 6; ++r) {
      for (int s = 0; s <= 4; ++s) {
        final int rowSum = r;
        final int colSum = s;
        assertEquals(brute(2, 3, 3, a -> margins(a, 3, rowSum, colSum)), UniformMarginMatrix.count(2, 3, r, s, 2));
      }
    }
  }

  public void testBinaryMargins() {
    for (int h = 1; h <= 4; ++h) {
      for (int w = 1; w <= 4; ++w) {
        final int width = w;
        for (int r = 0; r <= w; ++r) {
          for (int s = 0; s <= h; ++s) {
            final int rowSum = r;
            final int colSum = s;
            final Z expected = h * r == w * s ? brute(h, w, 2, a -> margins(a, width, rowSum, colSum)) : Z.ZERO;
            assertEquals(expected, UniformMarginMatrix.count(h, w, r, s, 1));
          }
        }
      }
    }
  }
}
