package irvine.oeis.a163;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A163353 G.f.: A(x,y) = Sum_{n&gt;=0,m&gt;=0} (2^m-1)^n*x^n * log(1+y)^m/m!.
 * @author Gregory Morse
 */
public class A163353 extends Sequence0 {

  private int mN = 0;
  private Z mK = Z.NEG_ONE;

  @Override
  public Z next() {
    mK = mK.add(1);
    if (mK.compareTo(Z.ONE.shiftLeft(mN)) > 0) {
      ++mN;
      mK = Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (int j = 0; j <= mN; ++j) {
      sum = sum.signedAdd(((mN - j) & 1) == 0, Binomial.binomial(mN, j).multiply(Binomial.binomial(Z.ONE.shiftLeft(j), mK)));
    }
    return sum;
  }
}
