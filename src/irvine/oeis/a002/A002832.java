package irvine.oeis.a002;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.series.Series;
import irvine.math.series.SeriesParser;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A002832 Median Euler numbers.
 * @author Sean A. Irvine
 */
public class A002832 extends Sequence1 {

  // After Barbara Haas Margolius and Mathar.

  private final Series<Q> mEgf = SeriesParser.parse("(exp(x)-1)/cosh(x)");
  private int mN = -1;

  @Override
  public Z next() {
    // The middle entry is a signed binomial transform of the derivative values at zero.
    mN += 2;
    Z sum = Z.ZERO;
    for (int j = 0; j <= mN / 2; ++j) {
      final Z d = mEgf.coeff(mN - j).multiply(Functions.FACTORIAL.z(mN - j)).toZ();
      sum = sum.signedAdd((j & 1) == 0, Binomial.binomial(mN / 2, j).multiply(d));
    }
    return sum.abs();
  }
}
