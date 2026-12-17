package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class ImplicitExponentialQuotientTest extends TestCase {

  public void testGeometric() {
    // exp(n x) (1 - x) has zero coefficient at degree n.
    final Sequence seq = new ImplicitExponentialQuotient(n -> n, n -> Z.ONE, 0, false, 1);
    for (int k = 0; k < 15; ++k) {
      assertEquals(Z.ONE, seq.next());
    }
  }

  public void testIntegral() {
    // A = 1/(1-x), B = -log(1-x), so (1-x) exp(B) = 1.
    final Sequence seq = new ImplicitExponentialQuotient(n -> Z.ONE, n -> Z.ONE, 1, true, 1);
    for (int k = 0; k < 15; ++k) {
      assertEquals(Z.ONE, seq.next());
    }
  }
}
