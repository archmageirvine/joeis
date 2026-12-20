package irvine.oeis.a391;

import irvine.math.q.Q;
import irvine.math.series.ProxySeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A391194 Number of ternary trees with n internal nodes labeled 1 or 2; nodes labeled 1 have three linearly ordered children, but nodes labeled 2 have three children which are reversible (the first and third children may be transposed but the middle child must remain in place).
 * @author Sean A. Irvine
 */
public class A391194 extends Sequence0 {

  private static final SeriesRing<Q> SQ = SeriesRing.SQ;
  private final Series<Q> mGf = gf();
  private int mN = -1;

  private static Series<Q> gf() {
    final ProxySeries<Q> a = Series.createProxy();
    final Series<Q> pairs = SQ.add(SQ.multiply(SQ.square(a), Q.THREE), SQ.substitute(a, 2));
    return a.set(SQ.add(SQ.one(), SQ.shift(SQ.multiply(SQ.divide(pairs, Q.TWO), a), 1)));
  }

  @Override
  public Z next() {
    return mGf.coeff(++mN).toZ();
  }
}
