package irvine.math.group;

import irvine.math.group.TripleNecklaces.Rule;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Validate the triple transfer by exhaustive orbit representatives.
 * @author Gregory Morse
 */
public class TripleNecklacesTest extends TestCase {

  private static boolean allowed(final int[] word, final int k, final Rule rule) {
    for (int j = 0; j < word.length; ++j) {
      final int u = word[(j + 1) % word.length] - word[j];
      final int v = word[(j + 2) % word.length] - word[(j + 1) % word.length];
      if (rule == Rule.SECOND && (Math.abs(u) > k || Math.abs(v - u) > k)
          || rule == Rule.NO_CONSTANT && word.length >= 3 && u == 0 && v == 0
          || rule == Rule.NO_RISE && u == 1 && v == 1
          || rule == Rule.NO_RUN && u == v && Math.abs(u) == 1) {
        return false;
      }
    }
    return true;
  }

  private static boolean least(final int[] word, final int code, final int radix, final boolean mirror) {
    for (int d = 0; d < word.length; ++d) {
      for (int dir = mirror ? -1 : 1; dir <= 1; dir += 2) {
        int image = 0;
        for (int i = word.length - 1; i >= 0; --i) {
          image = image * radix + word[(d + dir * i + word.length) % word.length];
        }
        if (image < code) {
          return false;
        }
      }
    }
    return true;
  }

  private static long count(final int n, final int k, final Rule rule, final boolean mirror) {
    final int radix = 2 * k + 1;
    long result = 0;
    for (int code = 0; code < Math.pow(radix, n); ++code) {
      final int[] word = new int[n];
      int x = code;
      int sum = 0;
      for (int i = 0; i < n; ++i) {
        word[i] = x % radix;
        sum += word[i] - k;
        x /= radix;
      }
      if (sum == 0 && allowed(word, k, rule) && least(word, code, radix, mirror)) {
        ++result;
      }
    }
    return result;
  }

  public void testTripleRules() {
    for (final Rule rule : Rule.values()) {
      for (final int k : new int[] {1, 2, 5}) {
        for (int m = 0; m <= (rule == Rule.NO_RISE ? 0 : 1); ++m) {
          final boolean mirror = m != 0;
          final TripleNecklaces sequence = new TripleNecklaces(k, rule, mirror);
          for (int n = 1; n <= (k == 5 ? 4 : 7); ++n) {
            assertEquals(rule + " " + n + " " + k + " " + m, Z.valueOf(count(n, k, rule, mirror)), sequence.count(n));
          }
        }
      }
    }
  }
}
