package irvine.math.z;

import irvine.oeis.a003.A003714;
import junit.framework.TestCase;

/**
 * Independent word-tree and polynomial checks.
 * @author Gregory Morse
 */
public class FibonacciWordTest extends TestCase {

  public void testDistance() {
    final A003714 words = new A003714();
    final String[] digits = new String[80];
    digits[0] = words.next().isZero() ? "" : "0";
    for (int k = 1; k < digits.length; ++k) {
      digits[k] = words.next().toString(2);
    }
    for (int m = 0; m < digits.length; ++m) {
      for (int n = 0; n < digits.length; ++n) {
        String a = digits[m];
        String b = digits[n];
        int steps = 0;
        while (!a.equals(b)) {
          if (a.length() >= b.length()) {
            a = a.substring(0, a.length() - 1);
          } else {
            b = b.substring(0, b.length() - 1);
          }
          ++steps;
        }
        assertEquals(Z.valueOf(steps), FibonacciWord.distance(Z.valueOf(m), Z.valueOf(n)));
      }
    }
  }

  public void testPolynomials() {
    // x^2 + 1 and x^3 + 1 have distinct factors at i and -1.
    assertTrue(FibonacciWord.dividesByCyclotomic4(Z.FIVE));
    assertFalse(FibonacciWord.dividesByCyclotomic4(Z.NINE));
    assertEquals(Z.TWO, FibonacciWord.atMinusOne(Z.FIVE));
    assertEquals(Z.ZERO, FibonacciWord.atMinusOne(Z.NINE));
  }
}
