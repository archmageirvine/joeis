package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test compositions with changing part restrictions.
 * @author Gregory Morse
 */
public class SelectedPartCompositionsTest extends TestCase {

  private long count(final int n, final int left) {
    if (left == 0) {
      return 1;
    }
    long total = 0;
    for (int k = 1; k <= left; ++k) {
      if (n % k != 0) {
        total += count(n, left - k);
      }
    }
    return total;
  }

  public void testNondivisors() {
    final Sequence seq = new SelectedPartCompositions((n, k) -> n % k != 0);
    for (int n = 0; n <= 17; ++n) {
      assertEquals(Z.valueOf(count(n, n)), seq.next());
    }
  }

  public void testBound() {
    final Sequence seq = new SelectedPartCompositions((n, k) -> k * k <= n);
    for (final int value : new int[] {1, 1, 1, 1, 5, 8, 13, 21, 34, 149}) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }
}
