package irvine.oeis.a060;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A060092 Triangle T(n,k) of k-block ordered bicoverings of an unlabeled n-set, n &gt;= 2, k = 3..n+floor(n/2).
 * @author Sean A. Irvine
 */
public class A060092 extends Sequence2 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>(Rationals.SINGLETON);
  private final Polynomial<Polynomial<Q>> mEgf = new PolynomialRing<>(RING).empty();
  private final List<Z> mCounts = new ArrayList<>();
  private final List<Z> mFirst = new ArrayList<>();
  private final List<Z> mSecond = new ArrayList<>();
  private int mDegree = 0;

  {
    mEgf.add(Polynomial.create(Q.ONE));
    mCounts.add(Z.ONE);
    mFirst.add(Z.ZERO);
    mSecond.add(Z.ZERO);
  }

  // With Y=y/(1-y), the bicovering e.g.f. F is the multigraph e.g.f.
  // times exp(-x-x^2*Y/2), removing components of orders 1 and 2.
  // Thus (1-y)*F_y = x^2/2*(F_xx+2*(1+x*Y)*F_x+(2*x*Y+x^2*Y^2)*F).
  // mFirst and mSecond track coefficients of Y*F and Y^2*F.
  private void step() {
    final int m = ++mDegree;
    final int max = m + m / 2;
    while (mCounts.size() <= max) {
      mCounts.add(Z.ZERO);
      mFirst.add(Z.ZERO);
      mSecond.add(Z.ZERO);
      final Polynomial<Q> row = RING.empty();
      for (int j = 0; j < m; ++j) {
        row.add(Q.ZERO);
      }
      mEgf.add(row);
    }
    for (int k = max; k >= 0; --k) {
      final long pairs = (long) k * (k - 1);
      Z count = mCounts.get(k).multiply(m - 1 + pairs / 2);
      if (k >= 3) {
        count = count.add(mCounts.get(k - 1).multiply(pairs));
        count = count.add(mFirst.get(k - 2).add(mFirst.get(k - 3)).multiply(pairs).multiply(k - 2));
      }
      if (k >= 4) {
        count = count.add(mSecond.get(k - 4).multiply(pairs / 2).multiply(k - 2).multiply(k - 3));
      }
      mSecond.set(k, mSecond.get(k).add(mFirst.get(k)));
      mFirst.set(k, mFirst.get(k).add(mCounts.get(k)));
      mCounts.set(k, count.divide(m));
      mEgf.get(k).add(new Q(mCounts.get(k), Functions.FACTORIAL.z(k)));
    }
  }

  protected Polynomial<Polynomial<Q>> egf(final int n, final int m) {
    while (mDegree < m) {
      step();
    }
    return mEgf;
  }

  private int mN = 1;
  private int mM = 3;

  @Override
  public Z next() {
    if (++mM > mN + mN / 2) {
      ++mN;
      mM = 3;
    }
    return egf(mM, mN).coeff(mM).coeff(mN).multiply(Functions.FACTORIAL.z(mM)).toZ();
  }
}
