package irvine.oeis.a060;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A060517 Triangle T(n,k) of series-reduced (or homeomorphically irreducible) graphs with loops on n labeled nodes and with k edges, k=0..binomial(n+1,2).
 * @author Sean A. Irvine
 */
public class A060517 extends Sequence0 {

  protected static final PolynomialRing<Q> INNER = new PolynomialRing<>("y", Rationals.SINGLETON);
  private static final PolynomialRing<Polynomial<Q>> RING = new PolynomialRing<>(INNER);
  private static final Polynomial<Q> Y1 = INNER.onePlusXToTheN(1);
  private Polynomial<Polynomial<Q>> mEgf = RING.one();
  private int mN = 0;
  private int mM = -1;

  protected Polynomial<Polynomial<Q>> t(final int n) {
    // The kth summand, with the factor x^k removed, is
    // (1+y)^binomial(k+1,2) / (k! sqrt(1+xy))
    //   * exp(-xy/2 - (xy)^2/4 + xky^2/2 - xk^2y^2/(2(1+xy))).
    // Multiplying its logarithmic derivative by 2(1+xy)^2 gives a cubic.
    Polynomial<Polynomial<Q>> sum = RING.zero();
    for (int k = 0; k <= n; ++k) {
      final Polynomial<Polynomial<Q>> f = RING.empty();
      f.add(INNER.multiply(INNER.pow(Y1, (long) k * (k + 1) / 2), new Q(Z.ONE, Functions.FACTORIAL.z(k))));
      for (int j = 1; j <= n - k; ++j) {
        final Polynomial<Q> a = f.get(j - 1).shift(1);
        Polynomial<Q> term = INNER.add(INNER.multiply(a, new Q(2 - 4L * j)), INNER.multiply(a.shift(1), new Q((1L - k) * k)));
        if (j >= 2) {
          final Polynomial<Q> b = f.get(j - 2).shift(2);
          term = INNER.add(term, INNER.add(INNER.multiply(b, new Q(-2L * j)), INNER.multiply(b.shift(1), new Q(2L * k))));
        }
        if (j >= 3) {
          final Polynomial<Q> c = f.get(j - 3).shift(3);
          term = INNER.add(term, INNER.add(INNER.multiply(c, new Q(-3)), INNER.multiply(c.shift(1), new Q(k))));
        }
        if (j >= 4) {
          term = INNER.subtract(term, f.get(j - 4).shift(4));
        }
        f.add(INNER.multiply(term, new Q(1, 2L * j)));
      }
      sum = RING.add(sum, f.shift(k));
    }
    return sum;
  }

  @Override
  public Z next() {
    if (++mM > mN * (mN + 1) / 2) {
      ++mN;
      mM = 0;
      mEgf = t(mN);
    }
    return mEgf.coeff(mN).coeff(mM).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
