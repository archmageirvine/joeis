package irvine.oeis;

import irvine.math.z.Z;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Test heap defects against all permutations of small heaps.
 * @author Gregory Morse
 */
public class HeapDefectsTest extends TestCase {

  public void testSmall() {
    final HeapDefects[] seq = new HeapDefects[9];
    for (int k = 0; k < seq.length; ++k) {
      seq[k] = new HeapDefects(k);
    }
    assertEquals(Z.ONE, seq[0].next());
    final HeapDefects triangle = new HeapDefects();
    assertEquals(Z.ONE, triangle.next());
    for (int n = 1; n <= 8; ++n) {
      final int[] counts = new int[n + 1];
      final Permutation perm = new Permutation(n);
      int[] p;
      while ((p = perm.next()) != null) {
        int k = 0;
        for (int i = 2; i <= n; ++i) {
          if (p[i - 1] > p[i / 2 - 1]) {
            ++k;
          }
        }
        ++counts[k];
      }
      for (int k = 0; k <= n; ++k) {
        assertEquals(Z.valueOf(counts[k]), seq[k].next());
        if (k < n) {
          assertEquals(Z.valueOf(counts[k]), triangle.next());
        }
      }
    }
  }
}
