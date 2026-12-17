package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.a317.A317347;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class ImplicitLogarithmTest extends TestCase {

  public void testExponential() {
    final Sequence ref = new A317347();
    final Sequence seq = new ImplicitLogarithm(n -> n, (n, k) -> k == 1 ? n.pow(3) : Z.ZERO);
    for (int k = 1; k <= 18; ++k) {
      assertEquals(ref.next(), seq.next());
    }
  }
}
