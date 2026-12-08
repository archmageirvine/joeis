package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a245.A245377;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Tests the succession inclusion-exclusions by enumerating literal permutations.
 * @author Gregory Morse
 */
public class SuccessionRunCountsTest extends TestCase {

  public void testLiteralPermutations() {
    final SuccessionRunCounts runs = new SuccessionRunCounts(Integer.MAX_VALUE);
    final Sequence alternating = new A245377();
    assertEquals(Z.ONE, alternating.next());
    assertEquals(Z.ONE, runs.count(0, 0));
    for (int n = 1; n <= 8; ++n) {
      final long[] counts = new long[n / 2 + 1];
      final Permutation perm = new Permutation(n);
      long alternatingCount = 0;
      int[] next;
      while ((next = perm.next()) != null) {
        int k = 0;
        boolean previous = false;
        boolean alternates = true;
        for (int j = 1; j < n; ++j) {
          final int difference = next[j] - next[j - 1];
          final boolean unit = Math.abs(difference) == 1;
          if (unit && !previous) {
            ++k;
          }
          previous = unit;
          alternates &= (j & 1) == 1 ? difference < -1 : difference > 1;
        }
        ++counts[k];
        alternatingCount += alternates ? 1 : 0;
      }
      for (int k = 0; k < counts.length; ++k) {
        assertEquals(Z.valueOf(counts[k]), runs.count(n, k));
      }
      assertEquals(Z.valueOf(alternatingCount), alternating.next());
    }
  }

  public void testAllRowsCountPermutations() {
    final SuccessionRunCounts runs = new SuccessionRunCounts(Integer.MAX_VALUE);
    for (int n = 0; n <= 30; ++n) {
      Z total = Z.ZERO;
      for (int k = 0; k <= n / 2; ++k) {
        total = total.add(runs.count(n, k));
      }
      assertEquals(Functions.FACTORIAL.z(n), total);
    }
  }
}
