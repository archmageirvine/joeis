package irvine.oeis.gf;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Test the binary formula by multiplying the factors.
 * @author Gregory Morse
 */
public class DyadicTrinomialProductTest extends TestCase {

  public void testProduct() {
    for (int start = 0; start <= 3; ++start) {
      final Sequence seq = new DyadicTrinomialProduct(start, 2, 3);
      final Z[] c = new Z[1024];
      Arrays.fill(c, Z.ZERO);
      c[0] = Z.ONE;
      for (int d = 1 << start; d <= c.length; d *= 2) {
        for (int k = c.length - 1; k >= d - 1; --k) {
          c[k] = c[k].add(c[k - d + 1].multiply2());
          if (k >= d) {
            c[k] = c[k].add(c[k - d].multiply(3));
          }
        }
      }
      for (final Z v : c) {
        assertEquals(v, seq.next());
      }
    }
  }
}
