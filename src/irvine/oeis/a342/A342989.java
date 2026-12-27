package irvine.oeis.a342;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.PolynomialUtils;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A342989 Triangle read by rows: T(n,k) is the number of nonseparable rooted toroidal maps with n edges and k faces, n &gt;= 2, k = 1..n-1.
 * @author Sean A. Irvine
 */
public class A342989 extends AbstractSequence {

  /** Construct the sequence. */
  public A342989() {
    super(2);
  }

  // After Andrew Howroyd

  protected static final PolynomialRing<Q> RING = new PolynomialRing<>("z", Rationals.SINGLETON);
  private static final PolynomialRing<Polynomial<Q>> YRING = new PolynomialRing<>("y", RING);
  protected static final PolynomialRing<Polynomial<Polynomial<Q>>> XRING = new PolynomialRing<>("x", YRING);
  private int mN = 1;
  private int mM = 1;
  private Polynomial<Q> mRow = RING.zero();

  private Polynomial<Polynomial<Polynomial<Q>>> mAll = XRING.empty();
  private int mOrder = -1;

  protected Polynomial<Polynomial<Polynomial<Q>>> f(final int n, final int m) {
    // Store q divided by z. Extend the rows once, keeping genus through m.
    if (mOrder != m) {
      mOrder = m;
      mAll = XRING.empty();
      mAll.add(YRING.one());
    }
    while (mAll.size() <= n) {
      final int row = mAll.size();
      final Polynomial<Polynomial<Q>> series = YRING.empty();
      for (int col = 0; col <= Math.min(row / 2, m); ++col) {
        final Polynomial<Q> prev = mAll.get(row - 1).coeff(col);
        Polynomial<Q> t = RING.multiply(RING.add(prev, prev.shift(1)), new Q(2 * (2L * row - 1)));
        if (col > 0) {
          t = RING.add(t, RING.multiply(mAll.get(row - 2).coeff(col - 1), new Q(2L * row - 3).multiply(row - 1).multiply(2L * row - 1)));
        }
        for (int k = 1; k < row; ++k) {
          for (int j = 0; j <= col; ++j) {
            final Polynomial<Q> product = RING.multiply(mAll.get(k - 1).coeff(j), mAll.get(row - k - 1).coeff(col - j));
            t = RING.add(t, RING.multiply(product.shift(1), new Q(2L * k - 1).multiply(2L * (row - k) - 1).multiply(3)));
          }
        }
        series.add(RING.multiply(t, new Q(1, row + 1)));
      }
      mAll.add(series);
    }
    return mAll.truncate(n);
  }

  // [x^n] f(x)^r / r, keeping terms only through genus m.
  protected static Polynomial<Polynomial<Q>> powerTerm(final Polynomial<Polynomial<Polynomial<Q>>> f, final int n, final int r, final int m) {
    final Polynomial<Polynomial<Polynomial<Q>>> a = XRING.empty();
    a.add(YRING.one());
    for (int k = 1; k <= n; ++k) {
      Polynomial<Polynomial<Q>> sum = YRING.zero();
      for (int i = 1; i <= k; ++i) {
        final Polynomial<Polynomial<Q>> prod = YRING.multiply(f.coeff(i), a.get(k - i), m);
        sum = YRING.add(sum, YRING.multiply(prod, RING.monomial(new Q((r + 1L) * i - k), 0)));
      }
      a.add(YRING.multiply(sum, RING.monomial(new Q(1, k), 0)));
    }
    return YRING.multiply(a.get(n), RING.monomial(new Q(1, r), 0));
  }

  protected Polynomial<Polynomial<Polynomial<Q>>> g(final int n, final int m) {
    final Polynomial<Polynomial<Polynomial<Q>>> p = f(n, m);
    final Polynomial<Polynomial<Polynomial<Q>>> result = XRING.empty();
    for (int k = 0; k <= n; ++k) {
      result.add(powerTerm(p, k, 1 - 2 * k, k / 2));
    }
    return result;
  }

  private static final PolynomialRing<Z> FACE = new PolynomialRing<>(Integers.SINGLETON);
  private static final PolynomialRing<Polynomial<Z>> EDGE = new PolynomialRing<>(FACE);

  // Lagrange inversion, extracting just the linear term in the genus
  // variable. Write f = f0 + y*f1 + O(y^2), x = u*f(u)^2, g(x) = f(u).
  // Then [x^n y] g = [u^n] f1*f0^(-2n). For h(x) = g(x*h^2)-x*h^2
  // we instead have u = x*(1-u*f(u))^2, h = f(u)*(1-u*f(u)),
  // giving [x^n y] h = [u^n] f1*(1-u*f0)^(2n).
  protected Polynomial<Q> genusOne(final int n, final boolean noIsthmuses) {
    final Polynomial<Polynomial<Polynomial<Q>>> f = f(n, 1);
    final Polynomial<Polynomial<Z>> base = EDGE.empty();
    base.add(FACE.one());
    for (int i = 1; i <= n; ++i) {
      final Polynomial<Z> row = PolynomialUtils.qToZ(f.get(noIsthmuses ? i - 1 : i).coeff(0));
      base.add(noIsthmuses ? FACE.negate(row) : row);
    }
    final int r = (noIsthmuses ? 2 : -2) * n;
    // Compute a = base^r via base*a' = r*base'*a.
    final Polynomial<Polynomial<Z>> a = EDGE.empty();
    a.add(FACE.one());
    Polynomial<Z> result = FACE.zero();
    for (int k = 0; k <= n - 2; ++k) {
      if (k > 0) {
        Polynomial<Z> sum = FACE.zero();
        for (int i = 1; i <= k; ++i) {
          final Polynomial<Z> product = FACE.multiply(base.get(i), a.get(k - i));
          sum = FACE.add(sum, FACE.multiply(product, Z.valueOf((r + 1L) * i - k)));
        }
        final Polynomial<Z> row = FACE.empty();
        for (final Z c : sum) {
          row.add(c.divide(k));
        }
        a.add(row);
      }
      result = FACE.add(result, FACE.multiply(a.get(k), PolynomialUtils.qToZ(f.get(n - k).coeff(1))));
    }
    return PolynomialUtils.zToQ(result);
  }

  @Override
  public Z next() {
    if (++mM > mRow.degree()) {
      ++mN;
      mM = 0;
      mRow = genusOne(mN, false);
    }
    return mRow.coeff(mM).toZ();
  }
}
