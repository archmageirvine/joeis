package irvine.oeis.triangle;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Direct divisibility check for both denominator signs.
 * @author Gregory Morse
 */
public class IntegralQuotientsTest extends TestCase {

  public void testRows() {
    for (int n = 1; n <= 24; ++n) {
      for (int factor = 1; factor <= 2; ++factor) {
        for (final boolean difference : new boolean[] {true, false}) {
          final List<Z> expected = new ArrayList<>();
          for (int m = 1; m <= n + factor * n * n; ++m) {
            final int den = difference ? n - m : n + m;
            if (den == 0 || factor * n * m % den == 0) {
              expected.add(Z.valueOf(m));
            }
          }
          assertEquals(expected, IntegralQuotients.row(n, factor, difference));
        }
      }
    }
  }
}
