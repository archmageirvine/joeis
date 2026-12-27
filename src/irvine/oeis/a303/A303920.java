package irvine.oeis.a303;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A303920 G.f.: A(x,y) = (1-y) * Sum_{n&gt;=0} y^n * (1 + x*(1-y)^2)^(n^2).
 * @author Gregory Morse
 */
public class A303920 extends Sequence0 {

  private int mN = 0;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > 2 * mN) {
      ++mN;
      mK = 0;
    }
    // Extract the coefficient of y^k after multiplying by (1-y)^(2n+1).
    Z sum = Z.ZERO;
    for (long j = 0; j <= mK; ++j) {
      sum = Binomial.binomial(2L * mN + 1, mK - j).multiply(Binomial.binomial(j * j, mN)).subtract(sum);
    }
    return sum;
  }
}
