package irvine.oeis.a100;

import java.util.ArrayList;
import java.util.List;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence3;

/**
 * A100960 Triangle read by rows: T(n,k) is the number of labeled 2-connected planar graphs with n nodes and k edges, n &gt;= 3, n &lt;= k &lt;= 3(n-2).
 * @author Sean A. Irvine
 */
public class A100960 extends Sequence3 {

  private Polynomial<Polynomial<Q>> mGf = null;
  private int mN = 2;
  private int mM = 0;

  // c-nets with n edges and k vertices
  protected Z q(final int n, final int k) {
    if (k < 2 + (n + 2) / 3 || k > 2 * n / 3) {
      return Z.ZERO;
    }
    return Integers.SINGLETON.sum(2, k,
      i -> Integers.SINGLETON.sum(k, n,
        j -> Z.NEG_ONE.pow(i + j + 1 - k)
          .multiply(Binomial.binomial(i + j - k, i))
          .multiply(i).multiply(i - 1).divide2()
          .multiply(Binomial.binomial(2L * n - 2L * k + 2, k - i).multiply(Binomial.binomial(2L * k - 2, n - j)).subtract(Binomial.binomial(2L * n - 2L * k + 1, k - i - 1).multiply(Binomial.binomial(2L * k - 3, n - j - 1).multiply(4))))
      )
    );
  }

  // Evaluate the network equations directly rather than reverting a bivariate
  // series. Write D = (1+y)E - 1, E = exp(W), 2W = R+P, R = xD(D-R).
  // The c-net parametrization U = xDZ^2, Z = 1+D(1+U)^2, T = U+Z gives
  // P = D/(1+D) - (Z-1)Z^2/T^3. Clear denominators to get PH = UL with
  // H = (1+D)T^3 and L = D(T^2+U(Z-Z^2)). This makes each row explicit.
  // Store the coefficient of x^n multiplied by n!/y^n to omit leading zeros.
  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final PolynomialRing<Q> POLY = new PolynomialRing<>(Rationals.SINGLETON);
  private static final Polynomial<Z> ONE_PLUS_Y = Polynomial.create(1, 1);
  private final List<Polynomial<Z>> mU = new ArrayList<>();
  private final List<Polynomial<Z>> mZ = new ArrayList<>();
  private final List<Polynomial<Z>> mJ = new ArrayList<>();
  private final List<Polynomial<Z>> mT = new ArrayList<>();
  private final List<Polynomial<Z>> mK = new ArrayList<>();
  private final List<Polynomial<Z>> mC = new ArrayList<>();
  private final List<Polynomial<Z>> mH = new ArrayList<>();
  private final List<Polynomial<Z>> mL = new ArrayList<>();
  private final List<Polynomial<Z>> mP = new ArrayList<>();
  private final List<Polynomial<Z>> mR = new ArrayList<>();
  private final List<Polynomial<Z>> mW = new ArrayList<>();
  private final List<Polynomial<Z>> mE = new ArrayList<>();
  private final List<Polynomial<Z>> mD = new ArrayList<>();
  private final List<Polynomial<Z>> mSquare = new ArrayList<>();
  private final List<Polynomial<Z>> mDiff = new ArrayList<>();
  private final List<Polynomial<Z>> mBracket = new ArrayList<>();
  private final List<Polynomial<Z>> mReduced = new ArrayList<>();
  private final Polynomial<Polynomial<Q>> mRows = new PolynomialRing<>(POLY).empty();
  {
    mRows.add(POLY.zero());
    mRows.add(POLY.zero());
    mRows.add(POLY.zero());
  }

  // Karatsuba multiplication for the dense edge polynomials.
  private static Polynomial<Z> multiply(final Polynomial<Z> a, final Polynomial<Z> b) {
    final int m = (Math.max(a.degree(), b.degree()) + 2) / 2;
    if (Math.min(a.degree(), b.degree()) < 24) {
      return RING.multiply(a, b);
    }
    final Polynomial<Z> lo = a.truncate(m - 1);
    final Polynomial<Z> hi = a.shift(-m);
    final Polynomial<Z> u = b.truncate(m - 1);
    final Polynomial<Z> v = b.shift(-m);
    final Polynomial<Z> low = multiply(lo, u);
    if (hi.isEmpty() || v.isEmpty()) {
      return RING.add(low, (hi.isEmpty() ? multiply(lo, v) : multiply(hi, u)).shift(m));
    }
    final Polynomial<Z> high = multiply(hi, v);
    final Polynomial<Z> mid = RING.subtract(multiply(RING.add(lo, hi), RING.add(u, v)), RING.add(low, high));
    return RING.add(low, RING.add(mid.shift(m), high.shift(2 * m)));
  }

  private static Polynomial<Z> product(final List<Polynomial<Z>> a, final List<Polynomial<Z>> b, final int n) {
    Polynomial<Z> res = RING.zero();
    final int max = a == b ? n / 2 : n;
    for (int i = Math.max(0, n + 1 - b.size()); i <= max && i < a.size(); ++i) {
      final Z c = Binomial.binomial(n, i);
      res = RING.add(res, RING.multiply(multiply(a.get(i), b.get(n - i)), a == b && 2 * i != n ? c.multiply2() : c));
    }
    return res;
  }

  private static Polynomial<Z> divide(final Polynomial<Z> p, final int power) {
    Polynomial<Z> a = p;
    for (int j = 0; j < power; ++j) {
      final Polynomial<Z> b = RING.empty();
      Z c = Z.ZERO;
      for (int i = 0; i < a.degree(); ++i) {
        c = a.coeff(i).subtract(c);
        b.add(c);
      }
      if (!a.isEmpty() && !a.coeff(a.degree()).equals(c)) {
        throw new ArithmeticException();
      }
      a = b;
    }
    return a;
  }

  private void step(final int n) {
    mU.add(n == 0 ? RING.zero() : RING.multiply(product(mD, mJ, n - 1).shift(-1), Z.valueOf(n)));
    mR.add(n == 0 ? RING.zero() : RING.multiply(product(mD, mReduced, n - 1).shift(-1), Z.valueOf(n)));
    mP.add(divide(RING.subtract(product(mU, mL, n), product(mP, mH, n)), 4));
    final Polynomial<Z> w = RING.empty();
    for (final Z v : RING.add(mR.get(n), mP.get(n))) {
      if (v.isOdd()) {
        throw new ArithmeticException();
      }
      w.add(v.divide2());
    }
    mW.add(w);
    Polynomial<Z> e = n == 0 ? RING.one() : RING.zero();
    for (int i = 1; i <= n; ++i) {
      e = RING.add(e, RING.multiply(multiply(mW.get(i), mE.get(n - i)), Binomial.binomial(n - 1, i - 1)));
    }
    mE.add(e);
    mD.add(n == 0 ? RING.x() : RING.multiply(e, ONE_PLUS_Y));
    mReduced.add(RING.subtract(mD.get(n), mR.get(n)));
    mSquare.add(n == 0 ? RING.one() : RING.add(product(mU, mU, n), RING.multiply(mU.get(n), Z.TWO)));
    mZ.add(n == 0 ? ONE_PLUS_Y : product(mD, mSquare, n));
    mJ.add(product(mZ, mZ, n));
    mT.add(RING.add(mU.get(n), mZ.get(n)));
    mK.add(product(mT, mT, n));
    mC.add(product(mK, mT, n));
    mH.add(RING.add(mC.get(n), product(mC, mD, n)));
    mDiff.add(RING.subtract(mZ.get(n), mJ.get(n)));
    mBracket.add(RING.add(mK.get(n), product(mU, mDiff, n)));
    mL.add(product(mD, mBracket, n));
    // Derivative of the bivariate graph series with respect to y is x^2(E-1)/2.
    if (n > 0) {
      final Polynomial<Q> row = POLY.empty();
      row.add(Q.ZERO);
      for (int i = 0; i <= e.degree(); ++i) {
        row.add(new Q(e.coeff(i).multiply(n + 1).multiply(n + 2), 2L * (n + i + 1)));
      }
      mRows.add(row.shift(n));
    }
  }

  protected Polynomial<Polynomial<Q>> series(final int n) {
    while (mRows.size() <= n) {
      step(mU.size());
    }
    return mRows;
  }

  @Override
  public Z next() {
    if (++mM > 3 * (mN - 2)) {
      mM = ++mN;
      mGf = series(mN);
    }
    return mGf.coeff(mN).coeff(mM).toZ();
  }
}
