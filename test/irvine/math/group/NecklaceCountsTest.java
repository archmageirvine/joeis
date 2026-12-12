package irvine.math.group;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the Burnside formulas with explicit orbits on small alphabets.
 * @author Gregory Morse
 */
public class NecklaceCountsTest extends TestCase {

  private static String representative(final int[] word, final boolean reversal) {
    String min = null;
    for (int d = 0; d < word.length; ++d) {
      for (int dir = reversal ? -1 : 1; dir <= 1; dir += 2) {
        final StringBuilder key = new StringBuilder();
        for (int i = 0; i < word.length; ++i) {
          key.append(word[(d + dir * i + word.length) % word.length]).append(',');
        }
        final String s = key.toString();
        if (min == null || s.compareTo(min) < 0) {
          min = s;
        }
      }
    }
    return min;
  }

  public void testNeighborWalks() {
    for (int n = 1; n <= 6; ++n) {
      for (int k = 1; k <= 4; ++k) {
        for (int mode = 0; mode < 4; ++mode) {
          final boolean equal = (mode & 1) != 0;
          final boolean reversal = (mode & 2) != 0;
          final Set<String> orbits = new HashSet<>();
          for (int code = 0; code < Math.pow(k, n); ++code) {
            final int[] word = new int[n];
            int x = code;
            for (int j = 0; j < n; ++j) {
              word[j] = x % k;
              x /= k;
            }
            boolean ok = true;
            for (int j = 0; j < n; ++j) {
              final int diff = Math.abs(word[j] - word[(j + 1) % n]);
              ok &= diff == 1 || equal && diff == 0;
            }
            if (ok) {
              orbits.add(representative(word, reversal));
            }
          }
          assertEquals(Z.valueOf(orbits.size()), NecklaceCounts.neighborWalks(n, k, equal, reversal));
        }
      }
    }
  }

  public void testZeroSum() {
    for (int n = 1; n <= 6; ++n) {
      for (int k = 0; k <= 2; ++k) {
        final Set<String> necklaces = new HashSet<>();
        final Set<String> bracelets = new HashSet<>();
        for (int code = 0; code < Math.pow(2 * k + 1, n); ++code) {
          final int[] word = new int[n];
          int x = code;
          int sum = 0;
          for (int j = 0; j < n; ++j) {
            word[j] = x % (2 * k + 1) - k;
            x /= 2 * k + 1;
            sum += word[j];
          }
          if (sum == 0) {
            necklaces.add(representative(word, false));
            bracelets.add(representative(word, true));
          }
        }
        assertEquals(Z.valueOf(necklaces.size()), NecklaceCounts.zeroSum(n, k, false));
        assertEquals(Z.valueOf(bracelets.size()), NecklaceCounts.zeroSum(n, k, true));
      }
    }
  }
}
