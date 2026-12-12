package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the counts of compositions with bounded length.
 * @author Gregory Morse
 */
public class FixedPartCompositionTest extends TestCase {

  private int count(final int n, final int left, final int[] parts) {
    if (n == 0) {
      return 1;
    }
    int total = 0;
    if (left != 0) {
      for (final int part : parts) {
        if (part <= n) {
          total += count(n - part, left - 1, parts);
        }
      }
    }
    return total;
  }

  public void testBruteForce() {
    for (final int[] parts : new int[][] {{1, 2, 4}, {2, 3, 5, 7}, {4}}) {
      for (int k = 0; k <= 6; ++k) {
        final Sequence seq = new FixedPartComposition(new FiniteSequence(parts), k);
        for (int n = 0; n <= 24; ++n) {
          assertEquals(Z.valueOf(count(n, k, parts)), seq.next());
        }
      }
    }
  }
}
