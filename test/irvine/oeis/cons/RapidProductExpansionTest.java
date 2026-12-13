package irvine.oeis.cons;

import irvine.math.cr.CR;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a048.A048651;
import irvine.oeis.a081.A081845;
import junit.framework.TestCase;

/**
 * Tests exact intervals and decimal scaling for rapidly converging products.
 * @author Gregory Morse
 */
public class RapidProductExpansionTest extends TestCase {

  private static Q finiteProduct(final int base, final int multiplier, final int start, final int sign) {
    Q p = Q.ONE;
    for (int k = start; k < 100; ++k) {
      final Z d = Z.valueOf(base).pow(k).multiply(multiplier);
      p = p.multiply(new Q(d.add(sign), d));
    }
    return p;
  }

  public void testGeometric() {
    final Z scale = Z.ONE.shiftLeft(72);
    for (final int b : new int[] {-5, -2, 2, 3, 10}) {
      for (final int d : new int[] {1, 2}) {
        for (int k = 0; k <= 1; ++k) {
          for (final int s : new int[] {-1, 1}) {
            final CR x = RapidProductExpansion.geometric(b, d, s, k);
            final Q product = finiteProduct(b, d, k, s);
            assertTrue(product.multiply(scale).subtract(new Q(x.getApprox(-72))).abs().compareTo(Q.ONE) < 0);
          }
        }
      }
    }
  }

  public void testReciprocalStream() {
    final CR x = RapidProductExpansion.reciprocals(k -> Z.TWO.pow(k), 1, k -> true, 1);
    final CR y = RapidProductExpansion.reciprocals(k -> Z.TWO.pow(k), 0, k -> false, 1);
    final A048651 refMinus = new A048651();
    final A081845 refPlus = new A081845();
    final RapidProductExpansion a = new RapidProductExpansion(0, x);
    final RapidProductExpansion b = new RapidProductExpansion(1, y);
    for (int k = 0; k < 65; ++k) {
      assertEquals(refMinus.next(), a.next());
      assertEquals(refPlus.next(), b.next());
    }
  }
}
