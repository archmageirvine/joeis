package irvine.math.partition;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Brute-force comparison for factorizations with coprime distinct parts.
 * @author Gregory Morse
 */
public class CoprimeFactorizationsTest extends TestCase {

  private long brute(final int n, final int low, final List<Integer> path, final boolean nonconstant) {
    if (n == 1) {
      return !nonconstant || !path.get(0).equals(path.get(path.size() - 1)) ? 1 : 0;
    }
    long count = 0;
    for (int d = low; d <= n; ++d) {
      if (n % d == 0) {
        boolean ok = true;
        for (final int e : path) {
          if (e != d && Functions.GCD.i(e, d) != 1) {
            ok = false;
            break;
          }
        }
        if (ok) {
          path.add(d);
          count += brute(n / d, d, path, nonconstant);
          path.remove(path.size() - 1);
        }
      }
    }
    return count;
  }

  public void testCounts() {
    assertEquals(Z.ONE, CoprimeFactorizations.count(1, false));
    assertEquals(Z.ZERO, CoprimeFactorizations.count(1, true));
    for (int n = 2; n <= 200; ++n) {
      for (final boolean nonconstant : new boolean[] {false, true}) {
        final long expected = brute(n, 2, new ArrayList<>(), nonconstant);
        assertEquals(Z.valueOf(expected), CoprimeFactorizations.count(n, nonconstant));
      }
    }
  }
}
