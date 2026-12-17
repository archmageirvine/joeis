package irvine.oeis.partition;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test sparse evaluation against ordinary coin change.
 * @author Gregory Morse
 */
public class RadixPartitionsTest extends TestCase {

  public void testCounts() {
    for (int b = 2; b <= 10; ++b) {
      final long[] counts = new long[501];
      counts[0] = 1;
      for (int coin = 1; coin < counts.length; coin *= b) {
        for (int n = coin; n < counts.length; ++n) {
          counts[n] += counts[n - coin];
        }
      }
      for (int n = 0; n < counts.length; ++n) {
        assertEquals(Z.valueOf(counts[n]), RadixPartitions.count(Z.valueOf(n), b));
      }
    }
  }
}
