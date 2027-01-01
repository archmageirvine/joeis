package irvine.oeis.a403;

import irvine.math.q.Q;
import irvine.math.series.ProxySeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403137 Number of unlabeled n-element bounded (unique minimum and unique maximum) series-parallel (N-free) posets with Hasse in-degree and out-degree at most 2.
 * @author Sean A. Irvine
 */
public class A403137 extends Sequence1 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final Series<Q> mGf = gf();
  private int mN = 0;

  private static Series<Q> gf() {
    // Write B = x*C so the constant term of 1-I is known before C is defined.
    final ProxySeries<Q> c = Series.createProxy();
    final Series<Q> b = SQ.shift(c, 1);
    final Series<Q> pairs = SQ.divide(SQ.add(SQ.square(b), SQ.substitute(b, 2)), Q.TWO);
    final Series<Q> i = SQ.add(SQ.x(), pairs);
    c.set(SQ.add(SQ.one(), SQ.shift(SQ.divide(SQ.one(), SQ.subtract(SQ.one(), i)), 1)));
    return b;
  }

  @Override
  public Z next() {
    return mGf.coeff(++mN).toZ();
  }
}
