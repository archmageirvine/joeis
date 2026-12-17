package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Test logarithmic derivatives.
 * @author Gregory Morse
 */
public class LogarithmicDerivativeTest extends TestCase {

  public void testGeometric() {
    final Sequence seq = new LogarithmicDerivative(1, (n, sum) -> Z.ONE);
    for (int k = 1; k < 50; ++k) {
      assertEquals(Z.ONE, seq.next());
    }
  }

  public void testImplicit() {
    final Sequence seq = new LogarithmicDerivative(2);
    assertEquals(Z.ONE, seq.next());
    assertEquals(Z.valueOf(7), seq.next());
    assertEquals(Z.valueOf(187), seq.next());
  }
}
