package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check the walk against literal words and verify all index orientations.
 * @author Gregory Morse
 */
public class PartialSumDeviationSequenceTest extends TestCase {

  private long brute(final int length, final int k, final int squared, final int j, final int sum) {
    if (j == length) {
      return 1;
    }
    long count = 0;
    for (int i = 0; i <= k; ++i) {
      final long d = 2L * (sum + i) - (j + 1L) * k;
      if (3 * d * d <= (long) squared * (j + 1) * k * (k + 2)) {
        count += brute(length, k, squared, j + 1, sum + i);
      }
    }
    return count;
  }

  public void testColumns() {
    for (int d = 2; d <= 4; ++d) {
      for (int k = 1; k <= 6; ++k) {
        final Sequence seq = new PartialSumDeviationSequence(d, k, PartialSumDeviationSequence.Mode.ALPHABET);
        for (int n = 1; n <= 6; ++n) {
          assertEquals(Z.valueOf(brute(n, k, d, 0, 0)), seq.next());
        }
      }
    }
  }

  public void testRowsAndArray() {
    final int squared = 3;
    final Sequence row = new PartialSumDeviationSequence(squared, 4, PartialSumDeviationSequence.Mode.LENGTH);
    final Sequence array = new PartialSumDeviationSequence(squared, 0, PartialSumDeviationSequence.Mode.ARRAY);
    for (int k = 1; k <= 6; ++k) {
      assertEquals(Z.valueOf(brute(4, k, squared, 0, 0)), row.next());
    }
    for (int n = 1; n <= 7; ++n) {
      for (int j = 1; j <= n; ++j) {
        assertEquals(Z.valueOf(brute(j, n + 1 - j, squared, 0, 0)), array.next());
      }
    }
  }
}
