package irvine.oeis;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.a094.A094447;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Check cubic residue filters and the adjacent-difference count independently.
 * @author Gregory Morse
 */
public class CubeAndDifferenceTest extends TestCase {

  public void testDifferenceCounts() {
    assertEquals(Z.ONE, ForbiddenAdjacentDifferenceSequence.count(0, 3));
    for (int n = 1; n <= 8; ++n) {
      final Permutation perm = new Permutation(n);
      final int[] totals = new int[n + 1];
      int[] p;
      while ((p = perm.next()) != null) {
        int mask = 0;
        for (int i = 1; i < n; ++i) {
          mask |= 1 << Math.abs(p[i] - p[i - 1]);
        }
        for (int k = 0; k <= n; ++k) {
          if ((mask & (1 << k)) == 0) {
            ++totals[k];
          }
        }
      }
      for (int k = 0; k <= n; ++k) {
        assertEquals(Z.valueOf(totals[k]), ForbiddenAdjacentDifferenceSequence.count(n, k));
      }
    }
  }

  public void testCubes() {
    final Sequence seq = new A094447();
    final TreeSet<Long> expected = new TreeSet<>();
    for (long x = 1; x <= 30; ++x) {
      for (long y = x; y <= 30; ++y) {
        final long sum = x * x * x + y * y * y;
        if (sum < 31L * 31 * 31 && sum % 13 == 0) {
          expected.add(sum);
        }
      }
    }
    final List<Long> terms = new ArrayList<>(expected);
    assertTrue(terms.size() > 25);
    for (final long term : terms) {
      assertEquals(Z.valueOf(term), seq.next());
    }
  }
}
