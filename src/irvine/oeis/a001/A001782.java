package irvine.oeis.a001;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A001782 Discriminants of Shapiro polynomials.
 * @author Sean A. Irvine
 */
public class A001782 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = -1;
  private Polynomial<Z> mP = RING.one();
  private Polynomial<Z> mQ = RING.one();

  // Subresultant polynomial remainder sequence of P and P', whose
  // degrees differ by one. Keep the pseudo-remainders integral.
  private Z discriminant(final Polynomial<Z> p) {
    final int n = p.degree();
    if (n == 1) {
      return Z.ONE;
    }
    Polynomial<Z> f = p;
    Polynomial<Z> g = RING.diff(f);
    Z scale = Z.ONE;
    Z c = g.leadingCoeff().negate();
    while (g.degree() > 0) {
      final Z lead = g.leadingCoeff();
      // Multiply by lead at every step, even if a coefficient vanishes.
      for (int j = f.degree() - g.degree(); j >= 0; --j) {
        f = RING.subtract(RING.multiply(f, lead), RING.multiply(g, f.coeff(g.degree() + j)).shift(j));
      }
      if (RING.isZero(f)) {
        return Z.ZERO;
      }
      final Polynomial<Z> r = RING.empty();
      for (final Z z : f) {
        r.add(z.divide(scale));
      }
      final int d = g.degree() - r.degree();
      scale = lead.negate().multiply(c.pow(d));
      c = r.leadingCoeff().negate().pow(d).divide(c.pow(d - 1));
      f = g;
      g = r;
    }
    // The resultant is -c. The leading coefficient of P is +/-1.
    final Z res = c.negate().multiply(p.leadingCoeff());
    return (n & 2) == 0 ? res : res.negate();
  }

  @Override
  public Z next() {
    if (++mN > 30) {
      throw new UnsupportedOperationException();
    }
    final Polynomial<Z> t = RING.shift(mQ, 1 << mN);
    mQ = RING.subtract(mP, t);
    mP = RING.add(mP, t);
    return discriminant(mP);
  }
}
