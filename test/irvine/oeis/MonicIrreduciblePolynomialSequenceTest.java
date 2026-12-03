package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Test multivariate polynomial counts against low-degree products and the univariate formula.
 * @author Gregory Morse
 */
public class MonicIrreduciblePolynomialSequenceTest extends TestCase {

  public void testUnivariate() {
    for (final int q : new int[] {2, 3, 5, 7}) {
      final MonicIrreduciblePolynomialSequence seq = new MonicIrreduciblePolynomialSequence(1, q, 1);
      assertEquals(Z.ONE, seq.next());
      for (int n = 1; n <= 10; ++n) {
        Z sum = Z.ZERO;
        for (int d = 1; d <= n; ++d) {
          if (n % d == 0) {
            sum = sum.add(Z.valueOf(q).pow(n / d).multiply(Functions.MOBIUS.i(d)));
          }
        }
        assertEquals(sum.divide(n), seq.next());
      }
    }
  }

  public void testBivariate() {
    for (int q = 2; q <= 5; ++q) {
      final Z field = Z.valueOf(q);
      final Z linear = field.pow(3).subtract(field).divide(q - 1);
      final Z quadratic = field.pow(6).subtract(field.pow(3)).divide(q - 1)
        .subtract(Binomial.binomial(linear.add(1), Z.TWO));
      final Z cubic = field.pow(10).subtract(field.pow(6)).divide(q - 1)
        .subtract(quadratic.multiply(linear)).subtract(Binomial.binomial(linear.add(2), Z.THREE));
      final MonicIrreduciblePolynomialSequence seq = new MonicIrreduciblePolynomialSequence(2, q, 0);
      assertEquals(Z.ZERO, seq.next());
      assertEquals(linear, seq.next());
      assertEquals(quadratic, seq.next());
      assertEquals(cubic, seq.next());
      final MonicIrreduciblePolynomialSequence varying = new MonicIrreduciblePolynomialSequence(3, n -> 2, n -> field);
      assertEquals(cubic, varying.next());
    }
  }
}
