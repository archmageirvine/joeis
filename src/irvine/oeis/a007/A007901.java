package irvine.oeis.a007;

import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A007901 Number of minimal unavoidable n-celled pebbling configurations.
 * @author Sean A. Irvine
 */
public class A007901 extends Sequence1 {

  private final Series<Q> mGf = SeriesParser.parse("((1-3*x+x^2)*sqrt(1-4*x)-1+5*x-x^2-6*x^3)/(1-7*x+14*x^2-9*x^3)");
  private int mN = -3;

  @Override
  public Z next() {
    return ++mN <= 0 ? Z.ZERO : mGf.coeff(mN).toZ();
  }
}
