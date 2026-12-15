package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a233.A233271;
import irvine.oeis.a269.A269381;
import irvine.oeis.a273.A273670;
import irvine.oeis.a276.A276950;
import junit.framework.TestCase;

/**
 * Test the binary trunk and the factorial digit partition.
 * @author Gregory Morse
 */
public class BeanstalkAndFactorialTest extends TestCase {

  public void testTrunk() {
    final Sequence trunk = new A233271();
    final Sequence inverse = new A269381();
    int k = 0;
    for (int n = 0; n < 1000; ++n) {
      assertEquals(Z.valueOf(k), trunk.next());
      final int next = k == 0 ? 1 : k + 1 + Integer.toBinaryString(k).replace("1", "").length();
      while (k < next) {
        assertEquals(Z.valueOf(n), inverse.next());
        ++k;
      }
    }
  }

  public void testMaximalDigit() {
    final Sequence numbers = new A273670();
    final Sequence indicator = new A276950();
    for (int n = 0; n < 1000; ++n) {
      boolean maximal = false;
      int m = n;
      for (int b = 2; m > 0; ++b) {
        maximal |= m % b == b - 1;
        m /= b;
      }
      assertEquals(maximal ? Z.ONE : Z.ZERO, indicator.next());
      if (maximal) {
        assertEquals(Z.valueOf(n), numbers.next());
      }
    }
  }
}
