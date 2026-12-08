package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.oeis.a205.A205777;
import irvine.oeis.a308.A308368;
import irvine.oeis.a308.A308379;
import irvine.oeis.a308.A308380;
import irvine.oeis.a329.A329802;
import irvine.oeis.a385.A385635;

import junit.framework.TestCase;

/**
 * Check self-referential products by direct truncated polynomial substitution.
 * @author Gregory Morse
 */
public class ImplicitProductSequenceTest extends TestCase {
  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private static final int DEGREE = 12;

  private Polynomial<Q> series(final Sequence seq, final boolean egf) {
    final Q[] coefficients = new Q[DEGREE + 1];
    for (int j = 0; j <= DEGREE; ++j) {
      coefficients[j] = egf ? new Q(seq.next(), Functions.FACTORIAL.z(j + 1)) : Q.valueOf(seq.next());
    }
    return Polynomial.create(coefficients);
  }

  private Polynomial<Q> binomialSeries(final Polynomial<Q> x, final Q exponent) {
    Polynomial<Q> sum = RING.one();
    Polynomial<Q> power = RING.one();
    Q c = Q.ONE;
    for (int j = 1; j <= DEGREE; ++j) {
      c = c.multiply(exponent.subtract(j - 1)).divide(j);
      power = RING.multiply(power, x, DEGREE);
      sum = RING.add(sum, RING.multiply(power, c));
    }
    return sum;
  }

  public void testNegativeVariablePower() {
    final Polynomial<Q> a = series(new A205777(), false);
    final Polynomial<Q> minusOne = Polynomial.create(Q.NEG_ONE);
    Polynomial<Q> product = RING.one();
    for (int k = 1; k <= DEGREE; ++k) {
      final Polynomial<Q> u = binomialSeries(RING.add(a, minusOne), new Q(-k));
      final Polynomial<Q> v = RING.negate(u.truncate(DEGREE / k - 1).substitutePower(k, DEGREE).shift(k));
      product = RING.multiply(product, binomialSeries(v, Q.NEG_ONE), DEGREE);
    }
    for (int n = 0; n <= DEGREE; ++n) {
      assertEquals(a.coeff(n), product.coeff(n));
    }
  }

  public void testRatio() {
    final Polynomial<Q> a = series(new A308368(), false);
    Polynomial<Q> product = RING.one();
    for (int k = 1; k <= DEGREE; ++k) {
      final Polynomial<Q> u = a.truncate(DEGREE / k - 1).substitutePower(k, DEGREE).shift(k);
      product = RING.multiply(product, RING.add(RING.one(), u), DEGREE);
      product = RING.multiply(product, binomialSeries(RING.negate(u), Q.NEG_ONE), DEGREE);
    }
    assertEquals(a, product);
  }

  public void testFractionalExponents() {
    for (final int sign : new int[] {-1, 1}) {
      final Polynomial<Q> a = series(sign < 0 ? new A308379() : new A308380(), true);
      Polynomial<Q> product = RING.one();
      for (int k = 1; k <= DEGREE; ++k) {
        final Polynomial<Q> u = a.truncate(DEGREE / k - 1).substitutePower(k, DEGREE).shift(k);
        product = RING.multiply(product, binomialSeries(RING.multiply(u, Q.valueOf(sign)), new Q(sign, k)), DEGREE);
      }
      assertEquals(a, product);
    }
  }

  public void testDilatedProducts() {
    final Polynomial<Q> a = series(new A385635(), false);
    final Polynomial<Q> b = series(new A329802(), false);
    Polynomial<Q> productA = RING.one();
    Polynomial<Q> productB = RING.one();
    for (int k = 1; k <= DEGREE; ++k) {
      if (k > 1) {
        productA = RING.multiply(productA, a.substitutePower(k, DEGREE), DEGREE);
      }
      productB = RING.multiply(productB, b.substitutePower(k, DEGREE), DEGREE);
    }
    assertEquals(a, RING.add(RING.x(), productA));
    assertEquals(RING.one(), RING.multiply(b, RING.subtract(RING.one(), productB.shift(1)), DEGREE));
  }
}
