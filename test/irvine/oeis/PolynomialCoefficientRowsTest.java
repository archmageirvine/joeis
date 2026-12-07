package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a136.A136388;
import irvine.oeis.a327.A327320;
import junit.framework.TestCase;

/**
 * Tests for coefficient rows and their evaluation.
 * @author Gregory Morse
 */
public class PolynomialCoefficientRowsTest extends TestCase {

  public void testChebyshevLike() {
    final Sequence seq = new A136388();
    for (int n = 2; n <= 24; ++n) {
      for (int r = Math.min(n / 2, n - 2); r >= 0; --r) {
        final int pairs = n - r - 2;
        Z sum = Z.ZERO;
        // Inclusion-exclusion over the pairs entirely omitted.
        for (int j = 0; j <= pairs; ++j) {
          final Z count = Binomial.binomial(pairs, j).multiply(Binomial.binomial(2 * pairs + 2 - 2 * j, n - 2));
          sum = ((r + j) & 1) == 0 ? sum.add(count) : sum.subtract(count);
        }
        assertEquals(sum, seq.next());
      }
    }
  }

  public void testPrimitivePart() {
    final Sequence seq = new A327320();
    for (int n = 1; n <= 20; ++n) {
      Z value = Z.ZERO;
      Z content = Z.ZERO;
      for (int k = 0; k < n; ++k) {
        final Z coefficient = seq.next();
        content = content.gcd(coefficient);
        value = value.add(coefficient.multiply(Z.THREE.pow(k)));
      }
      assertEquals(Z.ONE, content);
      assertEquals(value, A327320.value(n, 2, 1, 3));
      final Z a = Z.valueOf(8).pow(n).subtract(Z.FIVE.pow(n));
      final Z b = Z.TWO.pow(n).subtract(Z.NEG_ONE.pow(n));
      assertEquals(a.multiply(A327320.value(n, 2, 1, 0)), b.multiply(value));
    }
  }
}
