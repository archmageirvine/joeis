package irvine.oeis;

import irvine.math.z.Z;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Check finite step sets by literal permutation enumeration.
 * @author Gregory Morse
 */
public class AllowedStepPermutationsTest extends TestCase {

  public void testAllowedSteps() {
    final int[][] tests = {{1, 2, 3, 4, 5}, {2, 3}, {2, 3, 4}, {2, 3, 4, 5}, {3, 4}, {3, 4, 5}, {4, 5}, {2, 5}, {2, 7}};
    for (final int[] steps : tests) {
      final Sequence seq = BoundedStepPermutations.withAllowedSteps(0, steps);
      int mask = 0;
      for (final int d : steps) {
        mask |= 1 << d;
      }
      assertEquals(Z.ONE, seq.next());
      for (int n = 1; n <= 8; ++n) {
        final Permutation perm = new Permutation(n);
        int[] p;
        int count = 0;
        while ((p = perm.next()) != null) {
          boolean valid = true;
          for (int k = 1; k < n; ++k) {
            if ((mask & (1 << Math.abs(p[k] - p[k - 1]))) == 0) {
              valid = false;
              break;
            }
          }
          if (valid) {
            ++count;
          }
        }
        assertEquals(Z.valueOf(count), seq.next());
      }
    }
  }

  public void testLegacyBoundedSteps() {
    final Sequence legacy = new BoundedStepPermutations(1, 4);
    final Sequence explicit = BoundedStepPermutations.withAllowedSteps(0, 1, 2, 3, 4);
    for (int n = 0; n <= 35; ++n) {
      assertEquals(legacy.next(), explicit.next());
    }
  }
}
