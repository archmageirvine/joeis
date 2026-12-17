package irvine.oeis.gf;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class ImplicitBinomialPowersTest extends TestCase {

  public void testGeometric() {
    // When the inner exponent is 1, A = 1 + x A.
    final ImplicitBinomialPowers seq = new ImplicitBinomialPowers(0, 1);
    for (int k = 0; k < 15; ++k) {
      assertEquals(Z.ONE, seq.next());
    }
  }
}
