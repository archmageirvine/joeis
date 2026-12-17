package irvine.oeis.array;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.array.OrderedDotProducts.Order;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class OrderedDotProductsTest extends TestCase {

  private boolean witness(final int[] a, final int[] b, final int j, final int k, final int min, final int target, final Order order) {
    if (j == a.length) {
      return target == 0 && (order != Order.LEXICOGRAPHIC || Arrays.compare(b, a) >= 0);
    }
    for (int v = min; v <= k; ++v) {
      b[j] = v;
      if (witness(a, b, j + 1, k, v, target - v * a[j], order)) {
        return true;
      }
    }
    return false;
  }

  private int count(final int[] a, final int k, final int j, final int min, final Order order) {
    if (j == a.length) {
      return witness(a, new int[j], 0, k, -k, order == Order.DECREASING ? -j : j, order) ? 1 : 0;
    }
    int total = 0;
    for (int v = min; v <= k; ++v) {
      a[j] = v;
      total += count(a, k, j + 1, v, order);
    }
    return total;
  }

  public void testSmall() {
    for (final Order order : Order.values()) {
      final OrderedDotProducts seq = new OrderedDotProducts(order);
      for (int n = 1; n <= 6; ++n) {
        for (int k = 1; k <= (n <= 3 ? 8 : 3); ++k) {
          assertEquals(Z.valueOf(count(new int[n], k, 0, -k, order)), seq.matrixElement(n, k));
        }
      }
    }
  }
}
