package irvine.oeis.a238;

import irvine.math.z.Z;
import irvine.oeis.a000.A000085;
import junit.framework.TestCase;

/**
 * Test row sums against the involution numbers.
 * @author Gregory Morse
 */
public class A238794Test extends TestCase {

  public void testSums() {
    final A000085 involutions = new A000085();
    final A238794 seq = new A238794();
    for (int n = 0; n <= 14; ++n) {
      Z sum = Z.ZERO;
      for (int k = 0; k <= n; ++k) {
        sum = sum.add(seq.next());
      }
      assertEquals(involutions.next(), sum);
    }
  }
}
