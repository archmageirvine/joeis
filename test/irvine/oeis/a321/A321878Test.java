package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Independent enumeration of equal-size blocks and their colorings.
 * @author Gregory Morse
 */
public class A321878Test extends TestCase {

  private static void counts(final int n, final int min, final int blocks, final long[] counts) {
    if (n == 0) {
      ++counts[blocks];
    } else {
      for (int part = min; part <= n; ++part) {
        for (int k = 1; k * part <= n; ++k) {
          counts(n - k * part, part + 1, blocks + 1, counts);
        }
      }
    }
  }

  public void testColorings() {
    final A321878 seq = new A321878();
    for (int n = 0; n <= 17; ++n) {
      final long[] sizes = new long[n + 1];
      counts(n, 1, 0, sizes);
      for (int k = 0; k <= 6; ++k) {
        Z labeled = Z.ZERO;
        Z canonical = Z.ZERO;
        for (int j = 0; j <= n; ++j) {
          labeled = labeled.add(Z.valueOf(k).pow(j).multiply(sizes[j]));
          canonical = canonical.add(Functions.STIRLING2.z(j, k).multiply(sizes[j]));
        }
        assertEquals(labeled, seq.labeled(n, k));
        assertEquals(canonical, seq.a(n, k));
      }
    }
  }
}
