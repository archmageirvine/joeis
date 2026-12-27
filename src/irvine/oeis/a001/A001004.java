package irvine.oeis.a001;

import java.util.ArrayList;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;

/**
 * A001004 Number of nonequivalent dissections of an (n+2)-gon by nonintersecting diagonals up to rotation and reflection.
 * @author Sean A. Irvine
 */
public class A001004 extends A001003 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> PA = Polynomial.create(0, 0, 3);
  private static final Polynomial<Z> PB = Polynomial.create(2, 2, 7);

  private final ArrayList<Z> mLog = new ArrayList<>();
  private final ArrayList<Z> mCoeff = new ArrayList<>();

  {
    mCoeff.add(Z.ZERO);
    mCoeff.add(super.next());
    mCoeff.add(super.next());
  }

  @Override
  public Z next() {
    mCoeff.add(super.next());
    if (mN == 2) {
      return Z.ONE;
    }
    final Polynomial<Z> f = RING.create(mCoeff);
    final Polynomial<Z> fSquared = RING.pow(f, 2, mN);
    final Polynomial<Z> g = RING.add(RING.subtract(PB, RING.shift(RING.multiply(f, Z.FOUR), 1)), RING.multiply(fSquared, Z.TWO));
    final Polynomial<Z> u = f.substitutePower(2, mN);
    final Polynomial<Z> h = RING.multiply(g, u, mN);
    final Polynomial<Z> v = RING.multiply(RING.pow(u, 2, mN), Z.TWO);
    final Polynomial<Z> num = RING.add(RING.subtract(RING.add(RING.subtract(PA, RING.shift(RING.multiply(f, Z.TWO), 1)), fSquared), h), v);
    final Polynomial<Z> den = RING.multiply(RING.subtract(RING.multiply(u, Z.TWO), RING.one()), Z.TWO);
    final Z c = SeriesRing.SZ.divide(num, den).coeff(mN);

    // L = x*f'/(1-f).  The rotation sum uses L with the k=1 and k=2 cycles removed.
    while (mLog.size() <= mN) {
      final int n = mLog.size();
      Z t = f.coeff(n).multiply(n);
      for (int j = 1; j < n; ++j) {
        t = t.add(f.coeff(j).multiply(mLog.get(n - j)));
      }
      mLog.add(t);
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      sum = sum.add(mLog.get(mN / d.intValue()).multiply(Functions.PHI.z(d)));
    }
    final Z pairs = fSquared.coeff(mN).add(u.coeff(mN)).divide2();
    return c.add(sum.divide(mN)).subtract(f.coeff(mN)).subtract(pairs).divide2();
  }
}
