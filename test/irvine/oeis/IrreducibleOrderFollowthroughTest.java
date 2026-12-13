package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a213.A213224;
import junit.framework.TestCase;

/**
 * Direct enumeration of minimum orders over small finite fields.
 * @author Gregory Morse
 */
public class IrreducibleOrderFollowthroughTest extends TestCase {

  private static int order(final int q, final int m) {
    if (m == 1) {
      return 1;
    }
    int e = 1;
    for (int value = q % m; value != 1; value = value * q % m) {
      ++e;
    }
    return e;
  }

  public void testMinimumOrders() {
    final A213224 minimum = new A213224();
    for (int column = 1; column <= 3; ++column) {
      final int q = new int[] {2, 3, 5}[column - 1];
      int power = 1;
      for (int d = 1; d <= 4; ++d) {
        power *= q;
        int first = 0;
        for (int m = 1; m < power; ++m) {
          if ((power - 1) % m == 0 && order(q, m) == d) {
            if (first == 0) {
              first = m;
            }
          }
        }
        assertEquals(Z.valueOf(first), minimum.matrixElement(d, column));
      }
    }
  }
}
