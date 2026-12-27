package irvine.oeis.a062;

import irvine.math.function.Functions;
import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A062154 Number T(n,m) of n X m matrices over {0,1,2} with all row and column sums equal to 1 or 2, m=0,..,2*n.
 * @author Sean A. Irvine
 */
public class A062154 extends Sequence0 {

  private static final PolynomialRing<Q> RING = new PolynomialRing<>("y", Rationals.SINGLETON);
  protected Polynomial<Polynomial<Q>> mEgf = null;
  private int mN = -1;
  private int mM = 0;

  protected void step() {
    if (++mN == 0) {
      mEgf = new PolynomialRing<>(RING).empty();
      mEgf.add(RING.one());
      return;
    }
    // Logarithmically differentiate the bivariate e.g.f. F in x and clear
    // (1-xy)^2. The multiplier of F is z*(2+x+y/2)-(3+x)*z^2/2+z^3/2, z=xy.
    final Polynomial<Q> a = mEgf.coeff(mN - 1).shift(1);
    Polynomial<Q> row = RING.add(RING.multiply(a, new Q(2L * mN)), RING.multiply(a.shift(1), Q.HALF));
    if (mN >= 2) {
      final Polynomial<Q> b = mEgf.coeff(mN - 2).shift(1);
      row = RING.add(row, RING.subtract(b, RING.multiply(b.shift(1), new Q(2L * mN - 1, 2))));
    }
    if (mN >= 3) {
      final Polynomial<Q> c = mEgf.coeff(mN - 3).shift(2);
      row = RING.add(row, RING.multiply(RING.subtract(c.shift(1), c), Q.HALF));
    }
    mEgf.add(RING.multiply(row, new Q(1, mN)));
  }

  @Override
  public Z next() {
    if (mEgf == null || ++mM > mEgf.coeff(mN).degree()) {
      step();
      mM = 0;
    }
    return mEgf.coeff(mN).coeff(mM).multiply(Functions.FACTORIAL.z(mN)).multiply(Functions.FACTORIAL.z(mM)).toZ();
  }
}
