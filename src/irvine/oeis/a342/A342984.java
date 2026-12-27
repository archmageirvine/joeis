package irvine.oeis.a342;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * A342984 Triangle read by rows: T(n,k) is the number of nonseparable tree-rooted planar maps with n edges and k faces, n &gt;= 0, k = 1..n+1.
 * @author Sean A. Irvine
 */
public class A342984 extends A342982 {

  // After Andrew Howroyd

  protected static final PolynomialRing<Z> YRING = new PolynomialRing<>("y", Integers.SINGLETON);
  protected static final PolynomialRing<Polynomial<Z>> XRING = new PolynomialRing<>("x", YRING);
  private int mN = -1;
  private int mM = 0;
  private Polynomial<Z> mRow = YRING.zero();

  private final Polynomial<Polynomial<Z>> mAll = XRING.empty();
  private final Polynomial<Polynomial<Z>> mConnected = XRING.empty();

  private static Polynomial<Z> divide(final Polynomial<Z> p, final int d) {
    final Polynomial<Z> res = YRING.empty();
    for (final Z c : p) {
      res.add(c.divide(d));
    }
    return res;
  }

  // [x^n] f(x)^r / r for f(0) = 1, via f (f^r)' = r f' f^r.
  protected static Polynomial<Z> powerTerm(final Polynomial<Polynomial<Z>> f, final int n, final int r) {
    final Polynomial<Polynomial<Z>> a = XRING.empty();
    a.add(YRING.one());
    for (int k = 1; k <= n; ++k) {
      Polynomial<Z> sum = YRING.zero();
      for (int i = 1; i <= k; ++i) {
        final Polynomial<Z> prod = YRING.multiply(f.coeff(i), a.get(k - i));
        sum = YRING.add(sum, YRING.multiply(prod, Z.valueOf((r + 1L) * i - k)));
      }
      a.add(divide(sum, k));
    }
    return divide(a.get(n), r);
  }

  protected Polynomial<Polynomial<Z>> g(final int n) {
    while (mAll.size() <= n) {
      final int k = mAll.size();
      final Polynomial<Z> row = YRING.empty();
      for (int j = 0; j <= k; ++j) {
        row.add(t(k, j));
      }
      mAll.add(row);
      // Lagrange inversion with x = u*f(u)^2, g(x) = f(u).
      mConnected.add(powerTerm(mAll, k, 1 - 2 * k));
    }
    return mConnected.truncate(n);
  }

  @Override
  public Z next() {
    if (++mM > mN) {
      ++mN;
      mM = 0;
      mRow = g(mN).coeff(mN);
    }
    return mRow.coeff(mM);
  }
}
