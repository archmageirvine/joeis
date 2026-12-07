package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the window count against literal sliding sums.
 * @author Gregory Morse
 */
public class DistinctWindowSumsTest extends TestCase {

  private static int check(final int[] values, final int width, final int length) {
    if (length == values.length) {
      final Set<Integer> sums = new HashSet<>();
      for (int k = 0; k + width <= values.length; ++k) {
        int sum = 0;
        for (int j = k; j < k + width; ++j) {
          sum += values[j];
        }
        if (!sums.add(sum)) {
          return 0;
        }
      }
      return 1;
    }
    int total = 0;
    final Set<Integer> used = new HashSet<>();
    for (int k = length; k < values.length; ++k) {
      if (used.add(values[k])) {
        final int t = values[k];
        values[k] = values[length];
        values[length] = t;
        total += check(values, width, length + 1);
        values[length] = values[k];
        values[k] = t;
      }
    }
    return total;
  }

  public void testConsecutive() {
    for (int n = 2; n <= 8; ++n) {
      final int[] values = new int[n];
      final Z[] entries = new Z[n];
      for (int k = 0; k < n; ++k) {
        values[k] = k;
        entries[k] = Z.valueOf(k);
      }
      for (int w = (n + 1) / 2; w <= n; ++w) {
        assertEquals(Z.valueOf(check(values, w, 0)), DistinctWindowSums.count(entries, w));
      }
    }
  }

  public void testMultiset() {
    final int[] values = {0, 0, 1, 1, 2, 2};
    final Z[] entries = {Z.ZERO, Z.ZERO, Z.ONE, Z.ONE, Z.TWO, Z.TWO};
    for (int w = 2; w <= values.length; ++w) {
      assertEquals(Z.valueOf(check(values, w, 0)), DistinctWindowSums.count(entries, w));
    }
  }

  public void testUnevenLabels() {
    final int[] values = {-2, -1, 3, 7, 10, 13, 25, 30};
    final Z[] entries = new Z[values.length];
    for (int j = 0; j < entries.length; ++j) {
      entries[j] = Z.valueOf(values[j]);
    }
    for (int w = 3; w <= values.length; ++w) {
      assertEquals(Z.valueOf(check(values, w, 0)), DistinctWindowSums.count(entries, w));
    }
  }
}
