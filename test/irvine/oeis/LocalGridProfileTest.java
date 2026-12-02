package irvine.oeis;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Direct enumeration tests for local color and window constraints.
 * @author Gregory Morse
 */
public class LocalGridProfileTest extends TestCase {

  private static Z brute(final int size, final int alphabet, final Predicate<int[]> test) {
    final int[] a = new int[size];
    final int limit = Z.valueOf(alphabet).pow(size).intValueExact();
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

  private static boolean colors(final int[] a, final List<int[]> sites, final int[] target) {
    for (int i = 0; i < a.length; ++i) {
      int count = 0;
      for (int j = 0; j < a.length; ++j) {
        final int y = sites.get(j)[0] - sites.get(i)[0];
        final int x = sites.get(j)[1] - sites.get(i)[1];
        if (Math.abs(y) + Math.abs(x) == 1 && a[j] == target[a[i]]) {
          ++count;
        }
      }
      if (count != a[i]) {
        return false;
      }
    }
    return true;
  }

  public void testNeighborColors() {
    final int[] target = {1, 0, 2};
    final NeighborColorCountArray rectangles = new NeighborColorCountArray(1, 1, 1, target);
    for (int h = 2; h <= 3; ++h) {
      for (int w = 2; w <= 3; ++w) {
        final List<int[]> sites = new ArrayList<>();
        for (int r = 0; r < h; ++r) {
          for (int c = 0; c < w; ++c) {
            sites.add(new int[] {r, c});
          }
        }
        assertEquals(brute(h * w, 3, a -> colors(a, sites, target)), rectangles.matrixElement(h, w));
      }
    }
  }

  private static boolean window(final int[] a, final int width, final String rotations, final boolean perimeter) {
    for (int i = 0; i + 2 * width < a.length; ++i) {
      if (i % width + 2 < width) {
        if (perimeter) {
          final int[] path = {i, i + 1, i + 2, i + width + 2, i + 2 * width + 2,
            i + 2 * width + 1, i + 2 * width, i + width};
          final StringBuilder p = new StringBuilder();
          for (final int j : path) {
            p.append(a[j]);
          }
          if (!rotations.contains(p)) {
            return false;
          }
        } else {
          for (int j = 0; j < 3; ++j) {
            final int row = i + j * width;
            if (a[row] + a[row + 1] + a[row + 2] == 2
              || a[i + j] + a[i + width + j] + a[i + 2 * width + j] == 3) {
              return false;
            }
          }
          if (a[i] + a[i + width + 1] + a[i + 2 * width + 2] == 0
            || a[i + 2] + a[i + width + 1] + a[i + 2 * width] == 1) {
            return false;
          }
        }
      }
    }
    return true;
  }

  public void testLocalWindowOrientation() {
    final LocalLineSumArray lines = new LocalLineSumArray(1, 1, 1, 2, 0b1011, 0b0111, 0b1110, 0b1101);
    final LocalLineSumArray perimeters = new LocalLineSumArray(1, 1, 1, "00010111");
    // The doubled word contains every cyclic shift of length eight.
    final String rotations = "0001011100010111";
    for (int w = 3; w <= 4; ++w) {
      final int width = w;
      assertEquals(brute(3 * w, 2, a -> window(a, width, rotations, false)), lines.matrixElement(3, w));
      assertEquals(brute(3 * w, 2, a -> window(a, 3, rotations, false)), lines.matrixElement(w, 3));
      assertEquals(brute(3 * w, 2, a -> window(a, width, rotations, true)), perimeters.matrixElement(3, w));
      assertEquals(brute(3 * w, 2, a -> window(a, 3, rotations, true)), perimeters.matrixElement(w, 3));
    }
  }
}
