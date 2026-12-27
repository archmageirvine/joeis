package irvine.oeis.a000;

import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;

/**
 * A000636 Number of paraffins C_n H_{2n} X_2 with n carbon atoms.
 * @author Sean A. Irvine
 */
public class A000636 extends A000642 {

  {
    super.next();
  }

  @Override
  public Z next() {
    super.next();
    final Polynomial<Q> bigR = g();
    final Q a = SeriesRing.SQ.inverse(RING.subtract(RING.one(), bigR.shift(1))).coeff(mN);
    final Q b = SeriesRing.SQ.divide(RING.add(RING.one(), bigR.shift(1)), RING.subtract(RING.one(), bigR.substitutePower(2).shift(2))).coeff(mN);
    return a.add(b).toZ().divide2();
  }
}
