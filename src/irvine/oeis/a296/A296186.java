package irvine.oeis.a296;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A296186 Triangle read by rows, T(n,m) = (1/n)*Sum_{i=1..n} C(n,i-1)*C(n,i)*C(n,m+1-i), T(0,0)=0, m&lt;2n.
 * @author Gregory Morse
 */
public class A296186 extends Sequence0 {

  private int mN = 0;
  private int mK = -1;

  @Override
  public Z next() {
    if (mN == 0) {
      ++mN;
      return Z.ZERO;
    }
    if (++mK >= 2 * mN) {
      ++mN;
      mK = 0;
    }
    Z sum = Z.ZERO;
    for (int i = Math.max(1, mK + 1 - mN); i <= Math.min(mN, mK + 1); ++i) {
      sum = sum.add(Functions.BINOMIAL.z(mN, i - 1).multiply(Functions.BINOMIAL.z(mN, i)).multiply(Functions.BINOMIAL.z(mN, mK + 1 - i)));
    }
    return sum.divide(mN);
  }
}
