package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Compare the block-size sum with explicit small set partitions.
 * @author Gregory Morse
 */
public class SetPartitionBlockSizeSequenceTest extends TestCase {

  private static void enumerate(final int next, final int size, final int[] blocks, final int used, final long[] totals) {
    if (next == size) {
      for (int k = 0; k < used; ++k) {
        final int group = blocks[k];
        totals[Integer.SIZE - Integer.numberOfLeadingZeros(group)] += Integer.bitCount(group);
      }
    } else {
      final int mask = 1 << next;
      for (int k = 0; k <= used; ++k) {
        blocks[k] |= mask;
        enumerate(next + 1, size, blocks, Math.max(k + 1, used), totals);
        blocks[k] ^= mask;
      }
    }
  }

  public void testLargestElement() {
    for (int n = 1; n <= 8; ++n) {
      final long[] totals = new long[n + 1];
      enumerate(0, n, new int[n], 0, totals);
      for (int k = 1; k <= n; ++k) {
        assertEquals(Z.valueOf(totals[k]), SetPartitionBlockSizeSequence.sizeSum(n, k));
      }
    }
  }
}
