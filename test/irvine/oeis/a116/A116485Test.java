package irvine.oeis.a116;

import irvine.math.z.Z;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Independent enumeration of 12453-avoiding permutations.
 * @author Gregory Morse
 */
public class A116485Test extends TestCase {

  private static boolean contains12453(final int[] p) {
    for (int a = 0; a + 4 < p.length; ++a) {
      for (int b = a + 1; b + 3 < p.length; ++b) {
        for (int c = b + 1; c + 2 < p.length; ++c) {
          for (int d = c + 1; d + 1 < p.length; ++d) {
            for (int e = d + 1; e < p.length; ++e) {
              if (p[a] < p[b] && p[b] < p[e] && p[e] < p[c] && p[c] < p[d]) {
                return true;
              }
            }
          }
        }
      }
    }
    return false;
  }

  public void testBruteForce() {
    final A116485 sequence = new A116485();
    for (int n = 0; n <= 8; ++n) {
      final Permutation permutation = new Permutation(n);
      long avoiders = 0;
      int[] p;
      while ((p = permutation.next()) != null) {
        if (!contains12453(p)) {
          ++avoiders;
        }
      }
      assertEquals(Z.valueOf(avoiders), sequence.next());
    }
  }
}
