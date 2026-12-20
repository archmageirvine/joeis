package irvine.oeis.a002;

import irvine.math.q.Q;
import irvine.math.series.ProxySeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a000.A000260;

/**
 * A002712 Number of unrooted triangulations of a disk that have reflection symmetry with n interior nodes and 3 nodes on the boundary.
 * @author Sean A. Irvine
 */
public class A002712 extends Sequence0 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final Series<Q> mGf = gf();
  private int mN = -1;

  private static Series<Q> gf() {
    final ProxySeries<Q> a = Series.createProxy();
    final Series<Q> d = SQ.substitute(Series.create((Sequence) new A000260()), 2);
    final Series<Q> b = SQ.multiply(SQ.subtract(SQ.square(a), d), a);
    final Series<Q> c = SQ.add(SQ.one(), SQ.shift(SQ.divide(a, Q.TWO), 1));
    return a.set(SQ.add(SQ.add(SQ.one(), SQ.shift(a, 1)), SQ.shift(SQ.multiply(b, c), 2)));
  }

  @Override
  public Z next() {
    return mGf.coeff(++mN).toZ();
  }
}
