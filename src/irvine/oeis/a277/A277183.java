package irvine.oeis.a277;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.RationalSeriesEnum;
import irvine.math.series.Series;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A277183 E.g.f.: logarithm of G(x)/x where G(x) = x*exp(x) o x*exp(x^2) o x*exp(x^3) o x*exp(x^4) o ..., a composition of functions x*exp(x^n) for n = ...,3,2,1.
 * @author Gregory Morse
 */
public class A277183 extends Sequence1 {

  private static final SeriesRing<Q> RING = SeriesRing.SQ;
  private int mN = 0;

  @Override
  public Z next() {
    Series<Q> f = RING.x();
    Series<Q> sum = RING.zero();
    for (int k = ++mN; k >= 1; --k) {
      final Series<Q> g = RING.pow(f, k);
      sum = RING.add(sum, g);
      f = RING.cache(RING.multiply(f, RationalSeriesEnum.EXP.s(g)));
    }
    return sum.coeff(mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
