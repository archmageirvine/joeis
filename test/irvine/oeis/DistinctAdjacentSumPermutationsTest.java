package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Check the path-forest count against literal enumeration.
 * @author Gregory Morse
 */
public class DistinctAdjacentSumPermutationsTest extends TestCase {

  private long brute(final int n, final int numerator, final int denominator) {
    final Permutation permuter = new Permutation(n);
    long count = 0;
    int[] p;
    while ((p = permuter.next()) != null) {
      final Set<Integer> sums = new HashSet<>();
      for (int k = 1; k < n; ++k) {
        sums.add(p[k - 1] * numerator / denominator + p[k] * numerator / denominator);
      }
      if (sums.size() == n - 1) {
        ++count;
      }
    }
    return count;
  }

  public void testForestCount() {
    for (final int[] r : new int[][] {{1, 1}, {5, 2}, {7, 6}, {9, 8}}) {
      final Sequence seq = new DistinctAdjacentSumPermutations(r[0], r[1]);
      for (int n = 1; n <= 8; ++n) {
        assertEquals(Z.valueOf(brute(n, r[0], r[1])), seq.next());
      }
    }
  }
}
