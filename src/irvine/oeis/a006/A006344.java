package irvine.oeis.a006;

import irvine.math.polynomial.Polynomial;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A006344 Number of rooted maps with n edges on Klein bottle.
 * @author Sean A. Irvine
 */
public class A006344 extends Sequence2 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private final Series<Q> mGf;
  private int mN = 1;

  {
    // z = (V-1)(3-2V)/V^2, taking the branch with V(0) = 1.
    final Series<Q> v = RING.divide(RING.subtract(Series.create("5"), RING.sqrt(Series.create("1-12*x"))), Series.create("4+2*x"));
    final Series<Q> root = RING.sqrt(RING.substitute(Polynomial.create("12-16*x+5*x^2"), v));
    final Series<Q> a = RING.substitute(Polynomial.create("12-17*x+6*x^2"), v);
    final Series<Q> b = RING.substitute(Polynomial.create("-3+2*x"), v);
    final Series<Q> den = RING.substitute(Polynomial.create("72-156*x+110*x^2-25*x^3"), v);
    mGf = RING.divide(RING.multiply(RING.multiply(v, Q.TWO), RING.add(a, RING.multiply(b, root))), den);
  }

  @Override
  public Z next() {
    return mGf.coeff(++mN).toZ();
  }
}
