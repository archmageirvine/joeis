package irvine.oeis.gf;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Test the logarithmic recurrence by direct multiplication.
 * @author Gregory Morse
 */
public class SelfWeightedProductTest extends TestCase {

  public void testQuotient() {
    final Sequence seq = new SelfWeightedProduct(1, 1, 1, 1);
    final Z[] c = new Z[40];
    Arrays.fill(c, Z.ZERO);
    c[0] = Z.ONE;
    for (int k = 1; k <= c.length; ++k) {
      final Z w = c[k - 1];
      assertEquals(w, seq.next());
      for (int i = c.length - 1; i >= k; --i) {
        c[i] = c[i].add(w.multiply(c[i - k]));
      }
      for (int i = k; i < c.length; ++i) {
        c[i] = c[i].add(w.multiply(c[i - k]));
      }
    }
  }
}
