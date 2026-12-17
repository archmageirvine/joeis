package irvine.oeis;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the coefficients by counting subsets of the exponents.
 * @author Gregory Morse
 */
public class FiniteBinomialProductTest extends TestCase {

  private void check(final int start, final int step, final int count, final int extra) {
    final Sequence seq = new FiniteBinomialProduct(start, step, count, extra);
    final int[] freq = new int[1 + extra + count * start + step * count * (count - 1) / 2];
    for (int mask = 0; mask < 1 << count; ++mask) {
      int sum = 0;
      for (int j = 0; j < count; ++j) {
        if ((mask & (1 << j)) != 0) {
          sum += start + step * j;
        }
      }
      ++freq[sum];
      if (extra != 0) {
        ++freq[sum + extra];
      }
    }
    for (final int n : freq) {
      assertEquals(Z.valueOf(n), seq.next());
    }
    assertNull(seq.next());
  }

  public void testExponents() {
    final Sequence seq = new FiniteBinomialProduct(new int[] {2, 3, 5, 7});
    final Sequence ref = new FiniteBinomialProduct(3, 2, 3, 2);
    for (int n = 0; n <= 17; ++n) {
      assertEquals(ref.next(), seq.next());
    }
    assertNull(seq.next());
  }

  public void testProducts() {
    for (int m = 1; m <= 12; ++m) {
      check(1, 2, m, 0);
      check(1, 4, m, 0);
      check(3, 4, m, 0);
      check(3, 4, m - 1, 2 * m - 1);
    }
  }
}
