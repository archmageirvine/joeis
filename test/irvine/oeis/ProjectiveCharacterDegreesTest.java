package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Checks the character degree sums of squares against group orders.
 * @author Gregory Morse
 */
public class ProjectiveCharacterDegreesTest extends TestCase {

  private void check(final int n, final int q, final boolean unitary) {
    final Sequence seq = new ProjectiveCharacterDegrees(n, q, unitary);
    Z order = Z.valueOf(q).pow(n * (n - 1) / 2);
    for (int i = 2; i <= n; ++i) {
      order = order.multiply(Z.valueOf(q).pow(i).add(unitary && (i & 1) != 0 ? 1 : -1));
    }
    Z sum = Z.ZERO;
    Z d;
    while ((d = seq.next()) != null) {
      sum = sum.add(d.square());
    }
    assertEquals(order, sum.multiply(Functions.GCD.i(n, unitary ? q + 1 : q - 1)));
  }

  public void testOrders() {
    for (final int q : new int[] {7, 8, 11, 13, 16, 17, 19, 23, 25, 27, 29, 31, 32}) {
      check(2, q, false);
    }
    for (final boolean unitary : new boolean[] {false, true}) {
      for (final int q : new int[] {3, 4, 5, 7, 8, 9, 11}) {
        check(3, q, unitary);
      }
      check(4, 2, unitary);
      check(4, 3, unitary);
      check(5, 2, unitary);
      check(6, 2, unitary);
    }
  }
}
