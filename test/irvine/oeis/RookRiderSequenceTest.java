package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks the residue decomposition against literal rook permutations.
 * @author Gregory Morse
 */
public class RookRiderSequenceTest extends TestCase {

  private long count(final int a, final int b, final boolean semi, final int[] p, final int i) {
    if (i == p.length) {
      for (int r = 0; r < p.length; ++r) {
        for (int s = r + 1; s < p.length; ++s) {
          for (int k = 1; k < p.length; ++k) {
            final int dc = semi ? p[s] - p[r] : Math.abs(p[s] - p[r]);
            if (s - r == a * k && dc == b * k || s - r == b * k && dc == a * k) {
              return 0;
            }
          }
        }
      }
      return 1;
    }
    long result = 0;
    for (int j = i; j < p.length; ++j) {
      final int t = p[j];
      p[j] = p[i];
      p[i] = t;
      result += count(a, b, semi, p, i + 1);
      p[i] = p[j];
      p[j] = t;
    }
    return result;
  }

  private void check(final int a, final int b, final boolean semi) {
    final RookRiderSequence seq = new RookRiderSequence(a, b, semi);
    for (int n = 1; n <= 8; ++n) {
      final int[] p = new int[n];
      for (int k = 0; k < n; ++k) {
        p[k] = k;
      }
      assertEquals(Z.valueOf(count(a, b, semi, p, 0)), seq.next());
    }
  }

  public void testResidueClasses() {
    check(2, 2, false);
    check(2, 2, true);
    check(2, 4, false);
    check(3, 3, true);
    check(1, 2, false);
  }
}
