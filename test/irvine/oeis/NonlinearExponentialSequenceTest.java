package irvine.oeis;

import irvine.math.group.PolynomialRingField;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.oeis.a179.A179322;
import irvine.oeis.a179.A179323;
import irvine.oeis.a179.A179324;
import irvine.oeis.a198.A198785;
import irvine.oeis.a206.A206293;
import irvine.oeis.a219.A219261;
import irvine.oeis.a219.A219262;
import irvine.oeis.a226.A226907;
import irvine.oeis.a226.A226908;

import junit.framework.TestCase;

/**
 * Check nonlinear exponentials by literal truncated polynomial identities.
 * @author Gregory Morse
 */
public class NonlinearExponentialSequenceTest extends TestCase {
  private static final PolynomialRingField<Q> RING = new PolynomialRingField<>(Rationals.SINGLETON);
  private static final int DEGREE = 10;

  private Polynomial<Q> series(final Sequence seq) {
    final Q[] coefficients = new Q[DEGREE + 1];
    for (int j = 0; j <= DEGREE; ++j) {
      coefficients[j] = j < seq.getOffset() ? Q.ZERO : Q.valueOf(seq.next());
    }
    return Polynomial.create(coefficients);
  }

  private Polynomial<Q> exponential(final Polynomial<Q> e) {
    Polynomial<Q> result = RING.one();
    Polynomial<Q> term = RING.one();
    for (int j = 1; j <= DEGREE; ++j) {
      term = RING.multiply(RING.multiply(term, e, DEGREE), new Q(1, j));
      result = RING.add(result, term);
    }
    return result;
  }

  private void checkCoefficients(final Polynomial<Q> expected, final Polynomial<Q> actual) {
    for (int n = 0; n <= DEGREE; ++n) {
      assertEquals("coefficient " + n, expected.coeff(n), actual.coeff(n));
    }
  }

  public void testProductsInExponent() {
    for (final boolean reciprocal : new boolean[] {false, true}) {
      final Polynomial<Q> a = series(reciprocal ? new A219262() : new A219261());
      Polynomial<Q> e = RING.zero();
      for (int k = 1; k <= DEGREE; ++k) {
        final int degree = DEGREE - k;
        Polynomial<Q> product = reciprocal ? RING.pow(a, k, degree) : a.substitutePower(k, degree);
        for (int j = 1; j * k <= degree; ++j) {
          final Polynomial<Q> s = a.substitutePower(reciprocal ? j : k, degree);
          final Polynomial<Q> v = RING.pow(s, reciprocal ? k : j, degree - k * j).shift(k * j);
          final Polynomial<Q> factor = reciprocal
            ? RING.series(RING.one(), RING.subtract(RING.one(), v), degree)
            : RING.add(RING.one(), v);
          product = RING.multiply(product, factor, degree);
        }
        e = RING.add(e, RING.multiply(product.shift(k), new Q(1, k)));
      }
      checkCoefficients(a, exponential(e));
    }
  }

  public void testSignedQuotient() {
    final Polynomial<Q> a = series(new A198785());
    final Polynomial<Q> negated = RING.substitute(a, RING.negate(RING.x()), DEGREE);
    final Polynomial<Q> quotient = RING.series(a, negated, DEGREE);
    Polynomial<Q> e = RING.zero();
    for (int k = 1; k <= DEGREE; ++k) {
      e = RING.add(e, RING.multiply(quotient.substitutePower(k, DEGREE - k).shift(k), new Q(1, k)));
    }
    checkCoefficients(a, exponential(e));
  }

  public void testCompositionAndDerivative() {
    final Polynomial<Q> g = series(new A179322());
    final Polynomial<Q> gg = RING.substitute(g, g, DEGREE);
    checkCoefficients(gg, series(new A179323()));
    Polynomial<Q> e = RING.zero();
    for (int k = 1; k <= DEGREE; ++k) {
      e = RING.add(e, RING.multiply(gg.substitutePower(k, DEGREE), new Q(1, k)));
    }
    checkCoefficients(g, exponential(e).shift(1));
    checkCoefficients(RING.diff(e).shift(1), series(new A179324()));
  }

  public void testShiftedLogarithm() {
    final Polynomial<Q> a = series(new A226907());
    final Polynomial<Q> log = series(new A226908());
    checkCoefficients(RING.diff(a).shift(1), RING.multiply(a, log, DEGREE));
    Polynomial<Q> e = RING.zero();
    for (int k = 1; k < DEGREE; ++k) {
      e = RING.add(e, RING.multiply(a.substitutePower(k, DEGREE - k).shift(k), log.coeff(k).divide(k)));
    }
    checkCoefficients(a, RING.add(RING.one(), exponential(e).shift(1)));
  }

  public void testSumOfReversionProducts() {
    final Polynomial<Q> a = series(new A206293());
    Polynomial<Q> product = RING.one();
    Polynomial<Q> sum = RING.one();
    for (int k = 1; k <= DEGREE; ++k) {
      final Polynomial<Q> fraction = RING.series(RING.x(), a.substitutePower(k, DEGREE), DEGREE);
      product = RING.multiply(product, RING.reversion(fraction, DEGREE), DEGREE);
      sum = RING.add(sum, product);
    }
    checkCoefficients(a, sum);
  }
}
