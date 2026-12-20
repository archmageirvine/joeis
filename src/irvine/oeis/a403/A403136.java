package irvine.oeis.a403;

import irvine.math.q.Q;
import irvine.math.series.ProxySeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403136 Number of unlabeled rooted series-parallel (N-free) n-element posets with Hasse in-degree in {1,2} off the unique minimum and Hasse out-degree at most 2.
 * @author Sean A. Irvine
 */
public class A403136 extends Sequence1 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final Series<Q> mGf = gf();
  private int mN = 0;

  /** Construct the sequence. */
  public A403136() {
    mGf.coeff(0);
  }

  private static Series<Q> gf() {
    final ProxySeries<Q> a = Series.createProxy();
    final Series<Q> b = SQ.shift(Series.create(new A403137()), 1);
    final Series<Q> i = SQ.add(SQ.x(), SQ.divide(SQ.add(SQ.square(b), SQ.substitute(b, 2)), Q.TWO));
    final Series<Q> pairs = SQ.divide(SQ.add(SQ.square(a), SQ.substitute(a, 2)), Q.TWO);
    return a.set(SQ.add(b, SQ.shift(SQ.multiply(pairs, SQ.divide(SQ.one(), SQ.subtract(SQ.one(), i))), 1)));
  }

  @Override
  public Z next() {
    return mGf.coeff(++mN).toZ();
  }
}
