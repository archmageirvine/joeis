package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.AbstractInfiniteSeries;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A402705 allocated for Geoffrey Critzer.
 * @author Sean A. Irvine
 */
public class A402705 extends Sequence0 {

  private static Z b(final long n) {
    return Functions.FACTORIAL.z(n).shiftLeft(Functions.BINOMIAL.l(n, 2));
  }

  private long mN = -1;
  private final Series<Q> mE = new AbstractInfiniteSeries<>() {
    @Override
    public Q coeff(final long n) {
      return new Q(Z.ONE, b(n));
    }
  };
  private final Series<Q> mEE = SeriesRing.SQ.substitute(mE, SeriesRing.SQ.subtract(mE, SeriesRing.SQ.one()));

  @Override
  public Z next() {
    return mEE.coeff(++mN).multiply(b(mN)).toZ();
  }
}
