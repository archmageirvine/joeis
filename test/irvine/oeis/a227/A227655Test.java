package irvine.oeis.a227;

import java.util.Arrays;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A227655Test extends TestCase {

  private long count(final int[] p, final int left) {
    if (left == 0) {
      return 1;
    }
    long total = 0;
    for (int i = 0; i < p.length; ++i) {
      if (p[i] > 0 && (i == 0 || p[i - 1] <= p[i]) && (i + 1 == p.length || p[i + 1] <= p[i])) {
        --p[i];
        total += count(p, left - 1);
        ++p[i];
      }
    }
    return total;
  }

  public void testShortWalks() {
    final A227655 s = new A227655();
    for (int n = 0; n <= 4; ++n) {
      for (int k = 1; k <= (n <= 2 ? 5 : 3); ++k) {
        final int[] p = new int[k];
        Arrays.fill(p, n);
        assertEquals(Z.valueOf(count(p, n * k)), s.matrixElement(n, k));
      }
    }
  }
}
