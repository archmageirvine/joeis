package irvine.oeis.a000;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EulerTransform;

/**
 * A000677 Number of bicentered trees with n nodes.
 * @author Sean A. Irvine
 */
public class A000677 extends Sequence0 implements Serializable {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private static final Polynomial<Z> NUM = Polynomial.create(0, 0, 1);
  private static final Polynomial<Z> DEN = Polynomial.create(1, -1);

  private int mN = -1;
  private Polynomial<Z> mPoly = null;
  private int mLim = 1;

  private Polynomial<Z> munch(final int m) {
    final ArrayList<Polynomial<Z>> rr = new ArrayList<>();
    rr.add(RING.x());
    rr.add(SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(NUM, DEN), m));

    final Z[] r = new Z[m];
    Z[] s = new Z[m];
    Arrays.fill(s, Z.ONE);
    Arrays.fill(r, Z.ONE);
    r[0] = Z.ZERO;
    for (int h = 1; h < m; ++h) {
      final EulerTransform et = new EulerTransform(new FiniteSequence(s), 1);
      final Z[] b = new Z[m];
      for (int k = 0; k < m; ++k) {
        b[k] = et.next();
      }
      for (int n = 0; n < m; ++n) {
        r[n] = b[n].subtract(s[n]);
      }
      s = b;
      rr.add(RING.shift(RING.create(Arrays.asList(r)), 1));
    }
    Polynomial<Z> t1 = RING.zero();
    for (final Polynomial<Z> p : rr) {
      t1 = RING.add(t1, RING.add(RING.pow(p, 2, m), p.substitutePower(2)));
    }
    return t1;
  }

  @Override
  public Z next() {
    if (++mN < 2) {
      return Z.ZERO;
    }
    if (mN > mLim) {
      mLim *= 2;
      mPoly = munch(mLim);
    }
    return mPoly.coeff(mN).divide2();
  }
}
