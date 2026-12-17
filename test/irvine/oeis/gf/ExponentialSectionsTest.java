package irvine.oeis.gf;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Test the logarithmic coefficient constructions.
 * @author Gregory Morse
 */
public class ExponentialSectionsTest extends TestCase {

  public void testGeometric() {
    // When all source coefficients are one each section is 1/(1-x).
    final Sequence seq = new ExponentialSections(k -> Z.ONE);
    for (int n = 1; n <= 50; ++n) {
      assertEquals(Functions.SIGMA1.z(n), seq.next());
    }
  }

  public void testFactorial() {
    // For r = 1 the series is 1/(1-x)^2.
    final Sequence seq = new LogarithmicFactorialProduct(1);
    for (int n = 1; n <= 20; ++n) {
      assertEquals(Z.TWO, seq.next());
    }
  }
}
