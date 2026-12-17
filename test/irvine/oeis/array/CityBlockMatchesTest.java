package irvine.oeis.array;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class CityBlockMatchesTest extends TestCase {

  private boolean valid(final int[] a, final int width) {
    for (int j = 0; j < a.length; ++j) {
      boolean found = false;
      for (int k = 0; k < a.length; ++k) {
        if (a[j] == a[k] && Math.abs(j / width - k / width) + Math.abs(j % width - k % width) == a[j]) {
          found = true;
          break;
        }
      }
      if (!found) {
        return false;
      }
    }
    return true;
  }

  private long count(final int[] a, final int width, final int k, final int min, final int max) {
    if (k == a.length) {
      return valid(a, width) ? 1 : 0;
    }
    long total = 0;
    for (int v = min; v <= max; ++v) {
      a[k] = v;
      total += count(a, width, k + 1, min, max);
    }
    return total;
  }

  public void testSmall() {
    for (int min = 0; min <= 1; ++min) {
      for (int max = 2; max <= 5; ++max) {
        final CityBlockMatches seq = new CityBlockMatches(min, max);
        assertTrue(seq.hasRAM());
        for (int n = 1; n <= 4; ++n) {
          final Z expected = Z.valueOf(count(new int[2 * n], 2, 0, min, max));
          assertEquals(expected, seq.matrixElement(n, 2));
          assertEquals(expected, seq.matrixElement(2, n));
        }
      }
    }
    assertEquals(Z.valueOf(5822), new CityBlockMatches(0, 5).matrixElement(3, 3));
  }
}
