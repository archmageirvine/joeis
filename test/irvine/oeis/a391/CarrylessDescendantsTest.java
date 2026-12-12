package irvine.oeis.a391;

import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a065.A065621;
import irvine.oeis.a114.A114388;
import irvine.oeis.a115.A115872;
import irvine.oeis.a277.A277820;
import junit.framework.TestCase;

/**
 * Tests for the cross-product arrays and interval count.
 * @author Gregory Morse
 */
public class CarrylessDescendantsTest extends TestCase {

  public void testTranspose() {
    final Sequence a = new A115872();
    final Sequence t = new A114388();
    for (int d = 0; d < 20; ++d) {
      final Z[] entries = new Z[d + 1];
      for (int k = 0; k <= d; ++k) {
        entries[k] = a.next();
      }
      for (int k = d; k >= 0; --k) {
        assertEquals(entries[k], t.next());
      }
    }
  }

  public void testRepeatedCarrylessProduct() {
    final A277820 a = new A277820();
    final A065621 p = new A065621();
    for (int n = 1; n <= 20; ++n) {
      Z expected = p.a(n);
      for (int k = 1; k <= n; ++k) {
        assertEquals(expected, a.a(n, k));
        expected = BinaryPolynomial.multiply(expected, Z.THREE);
      }
    }
  }

  public void testRowCount() {
    final Sequence a = new A391729();
    final A065621 p = new A065621();
    for (int n = 1; n <= 40; ++n) {
      int count = 0;
      final int limit = 2 * Integer.highestOneBit(n) - 1;
      for (int k = 1; k <= limit; ++k) {
        final Z t = BinaryPolynomial.multiply(p.a(n), Z.valueOf(k));
        if (t.equals(Z.valueOf((long) n * k))) {
          ++count;
        }
      }
      assertEquals(Z.valueOf(count), a.next());
    }
  }
}
