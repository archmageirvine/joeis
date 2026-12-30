package irvine.oeis.a050;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A050167 T(n,k)=M(n,k,f(n,k)), 0&lt;=k&lt;=n, n &gt;= 0, array M as in A050144 and f(n,k)=least number t for which M(n,k,t) is not 0.
 * @author Gregory Morse
 */
public class A050167 extends Sequence0 {

  private int mN = -1;
  private int mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    // A negative minimum possible maximum forces an initial down-step.
    final int n = mK < mN - mK ? mN - 1 : mN;
    final int k = Math.min(mK, mN - mK);
    return Binomial.binomial(n, k).subtract(Binomial.binomial(n, k - 1));
  }
}
