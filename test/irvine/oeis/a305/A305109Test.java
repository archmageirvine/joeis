package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.gf.ImplicitExponentialProduct;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class A305109Test extends TestCase {

  public void testRows() {
    final Sequence triangle = new A305109();
    final Sequence sums = new ImplicitExponentialProduct(n -> n, n -> n.add(1), n -> Z.ONE, false);
    final Sequence first = new ImplicitExponentialProduct(n -> n, n -> n, n -> Z.ONE, false);
    for (int n = 0; n <= 10; ++n) {
      Z sum = triangle.next();
      assertEquals(first.next(), sum);
      for (int k = 1; k <= n; ++k) {
        sum = sum.add(triangle.next());
      }
      assertEquals(sums.next(), sum);
    }
  }
}
