package irvine.oeis.array;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class BoundedDotProductsTest extends TestCase {

  private boolean witness(final int[] a, final int k, final int j, final int target) {
    if (j == a.length) {
      return target == 0;
    }
    for (int v = -k; v <= k; ++v) {
      if (witness(a, k, j + 1, target - v * a[j])) {
        return true;
      }
    }
    return false;
  }

  private int count(final int[] a, final int k, final int j, final int min) {
    if (j == a.length) {
      return witness(a, k, 0, a.length) ? 1 : 0;
    }
    int result = 0;
    for (int v = min; v <= k; ++v) {
      a[j] = v;
      result += count(a, k, j + 1, v);
    }
    return result;
  }

  public void testSmall() {
    final BoundedDotProducts seq = new BoundedDotProducts();
    for (int k = 1; k <= 4; ++k) {
      for (int n = 1; n <= 4; ++n) {
        assertEquals(Z.valueOf(count(new int[n], k, 0, -k)), seq.matrixElement(n, k));
      }
    }
  }
}
