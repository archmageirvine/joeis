package irvine.oeis.a394;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.PolynomialUtils;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A394216 Triangle read by rows: T(n,k) is the number of iterated snakes with n intersections and k tangential intersections.
 * @author Sean A. Irvine
 */
public class A394216 extends Sequence0 {

  private static final PolynomialRing<Z> INNER = new PolynomialRing<>("t", Integers.SINGLETON);
  private static final PolynomialRing<Polynomial<Z>> RING = new PolynomialRing<>(INNER);
  private static final Polynomial<Polynomial<Z>> TWO = RING.monomial(INNER.monomial(Z.TWO, 0), 0);
  private static final Polynomial<Polynomial<Z>> ONE_PLUS_T = RING.monomial(INNER.onePlusXToTheN(1), 0);

  private int mN = -1;
  private int mM = 0;

  private Polynomial<Z> oneMinusTPowMinus(final long k, final long maxT) {
    // (1 - t)^(-k)
    final Polynomial<Z> res = INNER.empty();
    for (long j = 0; j <= maxT; ++j) {
      res.add(Binomial.binomial(k + j - 1, j));
    }
    return res;
  }

  private Polynomial<Polynomial<Z>> halfOdd(final Polynomial<Polynomial<Z>> p, final int maxX, final int maxT) {
    Polynomial<Polynomial<Z>> result = RING.zero();
    for (long m = 0; 2 * m + 1 <= maxX; ++m) {
      final Polynomial<Z> coeff = oneMinusTPowMinus(2 * m + 2, maxT);
      final Polynomial<Polynomial<Z>> term = RING.multiply(RING.pow(p, 2L * m + 1, maxX), coeff);
      result = RING.add(result, term);
    }
    result = RING.subtract(result, p);
    return PolynomialUtils.deepTruncate(result, maxX, maxT);
  }

  private Polynomial<Polynomial<Z>> sEven(final Polynomial<Polynomial<Z>> p, final int maxX, final int maxT) {
    Polynomial<Polynomial<Z>> result = RING.zero();
    for (int m = 0; 2 * m <= maxX; ++m) {
      final Polynomial<Z> coeff = oneMinusTPowMinus(2L * m + 1, maxT);
      final Polynomial<Polynomial<Z>> term = RING.multiply(RING.pow(p, 2L * m, maxX), coeff);
      result = RING.add(result, term);
    }
    // subtract (1 + t)
    result = RING.subtract(result, ONE_PLUS_T);
    return PolynomialUtils.deepTruncate(result, maxX, maxT);
  }

  private Z t(final int n, final int k) {
    final int maxX = n - k;
    Polynomial<Polynomial<Z>> halfLam = RING.zero();
    for (int i = 0; i < n + 2; ++i) {
      halfLam = halfOdd(RING.add(RING.x(), halfLam), maxX, k);
    }
    final Polynomial<Polynomial<Z>> lam = RING.multiply(halfLam, TWO);
    final Polynomial<Polynomial<Z>> p = RING.add(RING.x(), halfLam);
    final Polynomial<Polynomial<Z>> result = RING.add(RING.add(RING.add(lam, sEven(p, maxX, k)), RING.x()), ONE_PLUS_T);
    if (maxX <= result.degree()) {
      final Polynomial<Z> c = result.coeff(maxX);
      if (k <= c.degree()) {
        return c.coeff(k);
      }
    }
    return Z.ZERO;
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
    }
    return t(mN, mM);
  }
}
