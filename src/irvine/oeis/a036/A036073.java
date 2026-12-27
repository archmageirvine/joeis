package irvine.oeis.a036;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A036073 Triangle of coefficients arising in calculation of A002872 and A002874 (sorting numbers).
 * @author Sean A. Irvine
 */
public class A036073 extends Sequence0 {

  private int mN = -1;
  private int mM = 0;

  @Override
  public Z next() {
    if (++mM > mN) {
      mM = Math.min(++mN, 1);
    }
    // Split exp(exp(xy) - 1 + y(exp(x) - 1)) into the Bell and Stirling factors.
    Z sum = Z.ZERO;
    for (int j = 0; j <= mM; ++j) {
      sum = sum.add(Binomial.binomial(mN, j).multiply(Functions.BELL.z(j)).multiply(Functions.STIRLING2.z(mN - j, mM - j)));
    }
    return sum;
  }
}
