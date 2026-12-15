package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class BinaryHeapLabelsTest extends TestCase {

  private long brute(final int[] heap, final int k, final int pos, final int missing) {
    if (pos == heap.length) {
      return missing == 0 ? 1 : 0;
    }
    long res = 0;
    for (int j = pos == 0 ? 0 : heap[(pos - 1) / 2]; j < k; ++j) {
      heap[pos] = j;
      res += brute(heap, k, pos + 1, missing & ~(1 << j));
    }
    return res;
  }

  public void testCounts() {
    final BinaryHeapLabels h = new BinaryHeapLabels();
    for (int n = 0; n <= 8; ++n) {
      for (int k = 0; k <= 4; ++k) {
        assertEquals(Z.valueOf(brute(new int[n], k, 0, 0)), h.get(n, k));
        assertEquals(Z.valueOf(brute(new int[n], k, 0, (1 << k) - 1)), h.onto(n, k));
      }
      assertEquals(Z.valueOf(n == 0 ? 0 : 1), h.onto(n, 1));
    }
  }
}
