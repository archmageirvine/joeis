package irvine.oeis.a002;

import java.util.ArrayList;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A002040 Related to partitions.
 * @author Sean A. Irvine
 */
public class A002040 extends Sequence0 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);
  private int mN = -1;

  private Polynomial<Z> f(final int n) {
    Polynomial<Z> p = RING.one();
    for (int k = 1; k <= n; ++k) {
      p = RING.multiply(p, RING.oneMinusXToTheN(k), n);
    }
    return p;
  }

  private Polynomial<Z> fn(final Polynomial<Z> p) {
    final ArrayList<Z> c = new ArrayList<>();
    for (int k = 0; k <= p.degree(); ++k) {
      c.add((k & 1) == 0 ? p.coeff(k) : p.coeff(k).negate());
    }
    return RING.create(c);
  }

  @Override
  public Z next() {
    ++mN;
    return SeriesRing.SZ.inverse(RING.diff(fn(f(mN + 1)))).coeff(mN);
  }
}
