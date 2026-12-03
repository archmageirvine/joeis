package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.UniformMultisetWordSequence.Layout;
import junit.framework.TestCase;

/**
 * Tests balanced words by literal first-occurrence enumeration.
 * @author Gregory Morse
 */
public class UniformMultisetWordTest extends TestCase {

  private static long literal(final int[] left, final int length, final int used, final int first, final int last, final boolean cyclic) {
    if (length == 0) {
      return !cyclic || first != last ? 1 : 0;
    }
    long count = 0;
    for (int i = 0; i < Math.min(left.length, used + 1); ++i) {
      if (left[i] > 0 && i != last) {
        --left[i];
        count += literal(left, length - 1, Math.max(i + 1, used), first < 0 ? i : first, i, cyclic);
        ++left[i];
      }
    }
    return count;
  }

  public void testWordCounts() {
    for (int r = 1; r <= 4; ++r) {
      for (int k = 1; k <= 4; ++k) {
        if (r * k <= 12) {
          final int[] left = new int[k];
          Arrays.fill(left, r);
          for (final boolean cyclic : new boolean[] {false, true}) {
            assertEquals(Z.valueOf(literal(left, r * k, 0, -1, -1, cyclic)),
              UniformMultisetWordSequence.count(r, k, cyclic));
          }
        }
      }
    }
  }

  public void testTableOrder() {
    final Sequence table = new UniformMultisetWordSequence(1, Layout.ANTIDIAGONAL, 0, false);
    for (final long value : new long[] {1, 1, 0, 1, 1, 0, 1, 5, 1, 0}) {
      assertEquals(Z.valueOf(value), table.next());
    }
  }
}
