package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a127.A127899;
import irvine.oeis.a128.A128262;
import irvine.oeis.a130.A130069;
import irvine.oeis.a130.A130070;
import junit.framework.TestCase;

/**
 * Tests of the divisor-matrix products by direct row summation.
 * @author Gregory Morse
 */
public class MobiusMatrixFamiliesTest extends TestCase {

  public void testUnsignedRows() {
    final A127899 base = new A127899();
    final A128262 transform = new A128262();
    for (int n = 1; n <= 24; ++n) {
      for (int k = 1; k <= n; ++k) {
        Z sum = Z.ZERO;
        for (int d = k; d <= n; ++d) {
          if (n % d == 0) {
            sum = sum.add(base.a(d, k).abs());
          }
        }
        assertEquals(sum, transform.next());
      }
    }
  }

  public void testMobiusInverse() {
    final A130069 base = new A130069();
    final A130070 transform = new A130070();
    for (int n = 1; n <= 24; ++n) {
      for (int k = 1; k <= n; ++k) {
        Z sum = Z.ZERO;
        for (int d = k; d <= n; ++d) {
          if (n % d == 0) {
            sum = sum.add(transform.a(d, k));
          }
        }
        assertEquals(base.next(), sum);
      }
    }
  }
}
