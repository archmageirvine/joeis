package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class HeapCountsTest extends TestCase {

  private long brute(final int[] heap, final int k, final int[] remaining, final int pos) {
    if (pos == heap.length) {
      return 1;
    }
    long res = 0;
    for (int i = pos == 0 ? 0 : heap[(pos - 1) / k]; i < remaining.length; ++i) {
      if (remaining[i] > 0) {
        heap[pos] = i;
        --remaining[i];
        res += brute(heap, k, remaining, pos + 1);
        ++remaining[i];
      }
    }
    return res;
  }

  public void testHeaps() {
    for (int k = 2; k <= 6; ++k) {
      for (int copies = 1; copies <= 4; ++copies) {
        for (int n = 1; n * copies <= 8; ++n) {
          final int[] remaining = new int[n];
          Arrays.fill(remaining, copies);
          assertEquals(Z.valueOf(brute(new int[n * copies], k, remaining, 0)), HeapCounts.count(n, k, copies));
        }
      }
    }
    assertEquals(Z.valueOf(80), HeapCounts.levels(3, 2));
    assertEquals(Z.ZERO, HeapCounts.count(2, 0));
    assertEquals(Z.ONE, HeapCounts.count(0, 0));
  }
}
