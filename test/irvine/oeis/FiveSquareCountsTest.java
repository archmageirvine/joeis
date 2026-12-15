package irvine.oeis;

import java.util.List;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class FiveSquareCountsTest extends TestCase {

  private void enumerate(final int[] counts, final int n, final int min, final int k) {
    if (k == 0) {
      ++counts[n];
    } else {
      for (int i = min; n + k * i * i < counts.length; ++i) {
        enumerate(counts, n + i * i, i, k - 1);
      }
    }
  }

  public void testCounts() {
    final int[] counts = new int[501];
    enumerate(counts, 0, 1, 5);
    for (int k = 1; k <= 10; ++k) {
      final List<Z> numbers = FiveSquareCounts.numbers(k);
      for (int n = 1; n < counts.length; ++n) {
        assertEquals(counts[n] == k, numbers.contains(Z.valueOf(n)));
      }
    }
  }
}
