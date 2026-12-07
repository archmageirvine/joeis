package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a025.A025262;
import irvine.oeis.a124.A124027;
import irvine.oeis.a176.A176703;
import junit.framework.TestCase;

/**
 * Checks for the two S-expression coefficient arrays.
 * @author Gregory Morse
 */
public class SExpressionPolynomialsTest extends TestCase {

  private static long paths(final int steps, final int height, final int horizontal) {
    if (steps == 0) {
      return height == 0 && horizontal == 0 ? 1 : 0;
    }
    return paths(steps - 1, height + 1, horizontal)
      + (height > 0 ? paths(steps - 1, height - 1, horizontal) : 0)
      + (horizontal > 0 ? paths(steps - 1, height, horizontal - 1) : 0);
  }

  public void testMotzkinRows() {
    final Sequence seq = new A124027();
    assertEquals(Z.ZERO, seq.next());
    assertEquals(Z.ZERO, seq.next());
    assertEquals(Z.ONE, seq.next());
    for (int n = 0; n <= 8; ++n) {
      for (int k = 0; k <= n; ++k) {
        assertEquals(Z.valueOf(paths(n, 0, k)), seq.next());
      }
    }
  }

  public void testConvolutionRows() {
    final Sequence seq = new A176703();
    final Sequence sums = new A025262();
    for (int n = 0; n <= 14; ++n) {
      Z sum = Z.ZERO;
      for (int k = 0; k <= (n + 1) / 2; ++k) {
        sum = sum.add(seq.next());
      }
      assertEquals(sums.next(), sum);
    }
  }
}
