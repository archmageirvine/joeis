package irvine.math.group;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a037.A037144;
import irvine.oeis.a128.A128644;
import irvine.oeis.a375.A375483;
import irvine.oeis.a375.A375491;
import junit.framework.TestCase;

/**
 * Test the squarefree-order and three-prime-factor group counts.
 * @author Gregory Morse
 */
public class SquarefreeGroupCountTest extends TestCase {

  private static Z divisorSum(final long order) {
    Z result = Z.ZERO;
    for (long d = 1; d <= order; ++d) {
      if (order % d == 0) {
        Z product = Z.ONE;
        for (long p = 2; p <= order / d; ++p) {
          if (order / d % p == 0 && Z.valueOf(p).isProbablePrime()) {
            long actions = 0;
            for (long q = p + 1; q <= d; ++q) {
              if (d % q == 0 && q % p == 1 && Z.valueOf(q).isProbablePrime()) {
                ++actions;
              }
            }
            product = product.multiply(Z.valueOf(p).pow(actions).subtract(1).divide(p - 1));
          }
        }
        result = result.add(product);
      }
    }
    return result;
  }

  public void testDivisorSum() {
    assertEquals(Z.ONE, SquarefreeGroupCount.count());
    assertEquals(divisorSum(42), SquarefreeGroupCount.count(Z.SEVEN, Z.TWO, Z.THREE));
    assertEquals(divisorSum(2310), SquarefreeGroupCount.count(Z.TWO, Z.THREE, Z.FIVE, Z.SEVEN, Z.valueOf(11)));
  }

  public void testGroupCatalogue() {
    final Sequence orders = new A037144();
    final Sequence counts = new A128644();
    long order;
    while ((order = orders.next().longValueExact()) <= 60) {
      assertEquals("Order " + order, Z.valueOf(GroupFactory.smallGroupNames((int) order).length), counts.next());
    }
  }

  public void testNonabelianGroups() {
    final Sequence all = new A375491();
    final Sequence nonabelian = new A375483();
    for (int k = 0; k < 100; ++k) {
      assertEquals(all.next().subtract(1), nonabelian.next());
    }
  }
}
