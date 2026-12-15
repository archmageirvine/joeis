package irvine.oeis.triangle;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PolynomialFusionTest extends TestCase {

  public void testGeometric() {
    final PolynomialFusion f = new PolynomialFusion((n, k) -> Z.ONE);
    assertEquals(Z.ONE, f.next());
    for (int n = 1; n <= 12; ++n) {
      for (int k = 0; k <= n; ++k) {
        assertEquals(Z.valueOf(Math.min(n, k + 1)), f.next());
      }
    }
  }
}
