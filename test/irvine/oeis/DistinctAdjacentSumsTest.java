package irvine.oeis;

import java.util.HashSet;
import java.util.Set;
import java.util.function.IntUnaryOperator;

import irvine.math.z.Z;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Tests for exact counts of distinct adjacent sums.
 * @author Gregory Morse
 */
public class DistinctAdjacentSumsTest extends TestCase {

  private void check(final IntUnaryOperator value) {
    final Sequence seq = new DistinctAdjacentSums(k -> Z.valueOf(value.applyAsInt(k)));
    for (int n = 1; n <= 8; ++n) {
      final int[] entries = new int[n];
      for (int k = 0; k < n; ++k) {
        entries[k] = value.applyAsInt(k);
      }
      final Permutation perm = new Permutation(entries);
      long result = 0;
      int[] p;
      while ((p = perm.next()) != null) {
        final Set<Integer> sums = new HashSet<>();
        for (int k = 1; k < n; ++k) {
          sums.add(p[k - 1] + p[k]);
        }
        if (sums.size() == n - 1) {
          ++result;
        }
      }
      assertEquals(Z.valueOf(result), seq.next());
    }
  }

  public void testPairs() {
    check(k -> k * k);
    check(k -> k);
    check(k -> k / 2);
  }
}
