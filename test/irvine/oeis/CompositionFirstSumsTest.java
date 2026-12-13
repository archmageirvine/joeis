package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Independent enumeration of the inverse choices for short rows.
 * @author Gregory Morse
 */
public class CompositionFirstSumsTest extends TestCase {

  private long brute(final int[] row, final int minimum, final int j, final int previous) {
    if (j == row.length) {
      return 1;
    }
    int total = 0;
    for (int v = minimum; v <= row[j]; ++v) {
      if (v + previous == row[j]) {
        total += brute(row, minimum, j + 1, v);
      }
    }
    return total;
  }

  public void testInverseCounts() {
    for (int n = 1; n < 512; ++n) {
      final int[] row = CompositionRankFilter.composition(Z.valueOf(n));
      for (int minimum = 0; minimum <= 2; ++minimum) {
        long count = 0;
        for (int first = minimum; first <= row[0]; ++first) {
          count += brute(row, minimum, 0, first);
        }
        assertEquals(count, CompositionFirstSums.preimages(row, minimum));
      }
    }
  }

  public void testAdjacentSumRoundTrip() {
    for (int n = 1; n < 512; ++n) {
      final int[] parts = CompositionRankFilter.composition(Z.valueOf(n));
      final int[] sums = CompositionFirstSums.firstSums(parts);
      final int[] inverse = CompositionFirstSums.alternating(sums, true, false);
      for (int j = 0; j < inverse.length; ++j) {
        inverse[j] += (j & 1) == 0 ? parts[0] : -parts[0];
      }
      assertTrue(Arrays.equals(parts, inverse));
    }
  }
}
