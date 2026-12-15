package irvine.oeis;

import irvine.math.z.Z;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Test heap inversions against all permutations of small heaps.
 * @author Gregory Morse
 */
public class HeapInversionsTest extends TestCase {

  public void testSmall() {
    final HeapInversions seq = new HeapInversions();
    assertEquals(Z.ONE, seq.next());
    for (int n = 1; n <= 8; ++n) {
      final int[] counts = new int[n * n];
      int max = 0;
      final Permutation perm = new Permutation(n);
      int[] p;
      while ((p = perm.next()) != null) {
        int k = 0;
        for (int i = 2; i <= n; ++i) {
          for (int j = i / 2; j > 0; j /= 2) {
            if (p[i - 1] > p[j - 1]) {
              ++k;
            }
          }
        }
        ++counts[k];
        max = Math.max(max, k);
      }
      for (int k = 0; k <= max; ++k) {
        assertEquals(Z.valueOf(counts[k]), seq.next());
      }
    }
  }
}
