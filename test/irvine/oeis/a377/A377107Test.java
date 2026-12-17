package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Test the coefficients before and during the second Gaussian summand.
 * @author Gregory Morse
 */
public class A377107Test extends TestCase {

  public void testInitial() {
    for (int m = 7; m <= 8; ++m) {
      final Sequence seq = new A377107(m);
      for (int i = 0; i < 3 * m - 1; ++i) {
        assertEquals(i == m - 1 || i >= 2 * m - 1 ? Z.ONE : Z.ZERO, seq.next());
      }
    }
  }
}
