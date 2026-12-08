package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a308.A308317;
import irvine.oeis.a308.A308328;
import junit.framework.TestCase;

/**
 * Tests for inverting the squarefree-factor encoding.
 * @author Gregory Morse
 */
public class PrimeExponentInverseTest extends TestCase {

  public void testInverse() {
    final A308317 forward = new A308317();
    final A308328 inverse = new A308328();
    for (int n = 1; n <= 50; ++n) {
      assertEquals(Z.valueOf(n), forward.a(inverse.next()));
    }
  }
}
