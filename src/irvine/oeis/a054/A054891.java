package irvine.oeis.a054;

import irvine.math.group.PolynomialRing;
import irvine.math.polynomial.Polynomial;
import irvine.math.polynomial.ThetaFunctions;
import irvine.math.series.SeriesRing;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A054891 Cusp form of weight 13/2 associated to the unique cusp form of weight 12 under Shimura correspondence.
 * @author Sean A. Irvine
 */
public class A054891 extends Sequence1 {

  private static final PolynomialRing<Z> RING = new PolynomialRing<>(Integers.SINGLETON);

  /**
   * Cusp form of weight 1 3/2.
   * @param n maximum term to compute
   * @return polynomial of cusp form
   */
  public static Polynomial<Z> kz(final int n) {
    final Polynomial<Z> t = ThetaFunctions.theta3z(n);
    final Polynomial<Z> t4 = RING.pow(t, 4, n);
    final Polynomial<Z> u = ThetaFunctions.theta4z(n);
    final Polynomial<Z> u4 = RING.pow(u, 4, n);
    final Polynomial<Z> a = SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(RING.add(RING.multiply(t4, Z.SEVEN), u4), Z.EIGHT), n);
    final Polynomial<Z> b = SeriesRing.SZ.toPolynomial(SeriesRing.SZ.divide(RING.subtract(t4, u4), Z.valueOf(16)), n);
    return RING.multiply(RING.multiply(RING.multiply(a, b, n), u4, n), t, n);
  }

  private int mN = 0;

  @Override
  public Z next() {
    return kz(++mN).coeff(mN);
  }
}
