package irvine.oeis;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.KaprekarMap;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests exact iteration and cycle enumeration against a direct scan.
 * @author Gregory Morse
 */
public class KaprekarMapTest extends TestCase {

  private static int step(final int base, final int n) {
    final char[] digits = Integer.toString(n, base).toCharArray();
    Arrays.sort(digits);
    int up = 0;
    int down = 0;
    for (int j = 0; j < digits.length; ++j) {
      up = up * base + Character.digit(digits[j], base);
      down = down * base + Character.digit(digits[digits.length - j - 1], base);
    }
    return down - up;
  }

  public void testReducedGraph() {
    for (int b = 2; b <= 10; ++b) {
      int low = 0;
      int high = b;
      for (int w = 1; w <= 4; ++w) {
        final Map<Z, Integer> expected = new TreeMap<>();
        final int[] seen = new int[high];
        for (int n = low; n < high; ++n) {
          int t = n;
          int p = 0;
          do {
            seen[t] = n + 1;
            t = step(b, t);
            ++p;
          } while (t >= low && seen[t] != n + 1);
          if (t == n) {
            expected.put(Z.valueOf(n), p);
          }
          assertEquals(Z.valueOf(step(b, n)), KaprekarMap.step(b, Z.valueOf(n)));
        }
        final Map<Z, Integer> projected = new TreeMap<>();
        for (final List<Z> cycle : KaprekarMap.cycles(b, w)) {
          for (int j = 0; j < cycle.size(); ++j) {
            final Z t = cycle.get(j);
            assertNull(projected.put(t, cycle.size()));
            assertEquals(KaprekarMap.step(b, t), cycle.get((j + 1) % cycle.size()));
          }
        }
        assertEquals(expected, projected);
        low = high;
        high *= b;
      }
    }
  }

  public void testOrbit() {
    assertEquals(Arrays.asList(Z.valueOf(102), Z.valueOf(198), Z.valueOf(792), Z.valueOf(693),
      Z.valueOf(594), Z.valueOf(495)), KaprekarMap.orbit(10, Z.valueOf(102)));
    assertEquals(2, KaprekarMap.period(3, Z.valueOf(32)));
    assertEquals(Z.valueOf(32), KaprekarMap.minimum(3, Z.valueOf(52)));
  }
}
