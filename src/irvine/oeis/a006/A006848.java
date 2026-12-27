package irvine.oeis.a006;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A006848 Number of extreme points of the set of n X n symmetric doubly-substochastic matrices.
 * @author Sean A. Irvine
 */
public class A006848 extends Sequence0 {

  private final Series<Q> mEgf = SeriesParser.parse("sqrt(sqrt((1+x)/(1-x)))*exp((-3*x-x^2+2*x^3+x^4)/(-2+2*x^2))");
  private int mN = -1;

  @Override
  public Z next() {
    return mEgf.coeff(++mN).multiply(Functions.FACTORIAL.z(mN)).toZ();
  }
}
