package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a106.A106240;
import irvine.oeis.a215.A215977;
import irvine.oeis.a215.A215978;
import irvine.oeis.a403.A403281;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class MultisetComponentsTest extends TestCase {

  public void testCographs() {
    final A106240 components = new A106240();
    final A403281 independence = new A403281();
    for (int n = 1; n <= 20; ++n) {
      Z difference = Z.ZERO;
      for (int k = 1; k <= n; ++k) {
        difference = difference.add(components.next()).subtract(independence.next());
      }
      assertEquals(Z.ZERO, difference);
    }
  }

  public void testRows() {
    final A215977 t = new A215977();
    final A215978 sums = new A215978();
    for (int n = 0; n <= 20; ++n) {
      Z sum = Z.ZERO;
      for (int k = 0; k <= n; ++k) {
        sum = sum.add(t.next());
      }
      assertEquals(sums.next(), sum);
    }
  }
}
