package irvine.oeis.a075;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.series.SeriesRing;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A075263 Triangle of coefficients of polynomials H(n,x) formed from the first (n+1) terms of the power series expansion of ( -x/log(1-x) )^(n+1), multiplied by n!.
 * @author Sean A. Irvine
 */
public class A075263 extends Sequence0 {

  private static final Series<Q> BASE = SeriesParser.parse("-x/log(1-x)");
  private Series<Q> mRow = SeriesRing.SQ.one();
  private int mN = 0;
  private int mM = 0;

  @Override
  public Z next() {
    if (++mM >= mN) {
      ++mN;
      mM = 0;
      mRow = SeriesRing.SQ.multiply(mRow, BASE);
    }
    return mRow.coeff(mM).multiply(Functions.FACTORIAL.z(mN - 1)).toZ();
  }
}
