package irvine.oeis.a285;

import irvine.math.z.Z;
import irvine.oeis.a106.A106651;
import junit.framework.TestCase;

/**
 * Tests for c-net totals and outer face sizes.
 * @author Gregory Morse
 */
public class A285165Test extends TestCase {

  public void testRefinement() {
    final A106651 totals = new A106651();
    final A285165 triangle = new A285165();
    assertEquals(totals.next(), triangle.get(0, 0));
    for (int d = 1; d <= 32; ++d) {
      Z total = Z.ZERO;
      for (int j = 1; j <= d; ++j) {
        total = total.add(triangle.get(d, j));
      }
      assertEquals(totals.next(), total);
      assertEquals(total, triangle.get(d, 0));
      assertEquals(Z.ONE, triangle.get(d, d));
      if (d >= 2) {
        assertEquals(Z.valueOf(2L * d * d - 2), triangle.get(d, d - 1));
      }
    }
  }
}
