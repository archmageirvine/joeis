package irvine.oeis;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.oeis.a191.A191412;
import irvine.oeis.a192.A192634;
import irvine.oeis.a192.A192635;
import irvine.oeis.a363.A363293;
import irvine.oeis.a363.A363468;
import irvine.oeis.a401.A401563;
import irvine.oeis.a401.A401604;

import junit.framework.TestCase;

/**
 * Check dilated exponentials using truncated polynomial substitution and Taylor expansion.
 * @author Gregory Morse
 */
public class DilatedExponentialSequenceTest extends TestCase {
  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private static final int DEGREE = 12;

  private Polynomial<Q> series(final Sequence seq, final boolean egf) {
    final Q[] coefficients = new Q[DEGREE + 1];
    for (int j = 0; j <= DEGREE; ++j) {
      if (j < seq.getOffset()) {
        coefficients[j] = Q.ZERO;
      } else {
        coefficients[j] = egf ? new Q(seq.next(), Functions.FACTORIAL.z(j)) : Q.valueOf(seq.next());
      }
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

  private Polynomial<Q> geometric(final int k) {
    Polynomial<Q> g = RING.zero();
    for (int j = k; j <= DEGREE; j += k) {
      g = RING.add(g, RING.one().shift(j));
    }
    return g;
  }

  public void testGeometricSubstitution() {
    final Polynomial<Q> a = series(new A191412(), false);
    final Polynomial<Q> b = series(new A192635(), false);
    Polynomial<Q> e = RING.zero();
    Polynomial<Q> f = RING.zero();
    for (int k = 1; k <= DEGREE; ++k) {
      final Polynomial<Q> g = geometric(k);
      e = RING.add(e, RING.multiply(RING.substitute(a, g, DEGREE), new Q(1, k)));
      f = RING.add(f, RING.multiply(RING.substitute(b, g, DEGREE).shift(k), new Q(1, k)));
    }
    checkCoefficients(a, exponential(e).shift(1));
    checkCoefficients(b, exponential(f));
  }

  public void testQuadraticSubstitution() {
    final Polynomial<Q> a = series(new A192634(), false);
    Polynomial<Q> e = RING.zero();
    for (int k = 1; k <= DEGREE; ++k) {
      final Polynomial<Q> g = RING.add(RING.one().shift(k), RING.one().shift(2 * k));
      e = RING.add(e, RING.multiply(RING.substitute(a, g, DEGREE).shift(k), new Q(1, k)));
    }
    checkCoefficients(a, exponential(e));
  }

  public void testAlternatingSignsInArgument() {
    final Polynomial<Q> a = series(new A363293(), false);
    Polynomial<Q> e = RING.zero();
    for (int k = 1; k <= DEGREE; ++k) {
      final long sign = (k & 1) == 0 ? -1 : 1;
      final Polynomial<Q> g = RING.multiply(RING.one().shift(k), Q.valueOf(sign));
      final Polynomial<Q> sub = RING.substitute(a, g, DEGREE + k);
      e = RING.add(e, RING.multiply(RING.pow(sub, 2, DEGREE + k).shift(-k), new Q(sign, k)));
    }
    checkCoefficients(a, exponential(e).shift(1));
  }

  public void testShiftedQuartic() {
    final Polynomial<Q> a = series(new A363468(), false);
    Polynomial<Q> e = RING.zero();
    for (int k = 1; k <= DEGREE; ++k) {
      final Polynomial<Q> sub = a.substitutePower(k, DEGREE + 3 * k);
      final Polynomial<Q> power = RING.pow(sub, 4, DEGREE + 3 * k).shift(-3 * k);
      e = RING.add(e, RING.multiply(power, new Q((k & 1) == 0 ? -1 : 1, k)));
    }
    checkCoefficients(a, RING.add(RING.x(), exponential(e).shift(2)));
  }

  public void testFactorialScaling() {
    for (final boolean divideByFactorial : new boolean[] {false, true}) {
      final Polynomial<Q> a = series(divideByFactorial ? new A401563() : new A401604(), true);
      Polynomial<Q> e = RING.zero();
      for (int k = 1; k <= DEGREE; ++k) {
        final Q weight = divideByFactorial ? Q.ONE.divide(Functions.FACTORIAL.z(k)) : Q.ONE;
        e = RING.add(e, RING.multiply(a.substitutePower(k, DEGREE), weight));
      }
      checkCoefficients(a, exponential(e).shift(1));
    }
  }
}
