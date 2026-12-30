package irvine.oeis.a050;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A050175 T(n,k)=S(n,k,k-3), 2&lt;=k&lt;=n-3, n &gt;= 5, array S as in A050157.
 * @author Gregory Morse
 */
public class A050175 extends Sequence0 {

  private int mN = 4;
  private int mK = 1;

  @Override
  public Z next() {
    if (++mK > mN - 3) {
      ++mN;
      mK = 2;
    }
    return mK == 2
      ? Binomial.binomial(mN - 1, 2).subtract(mN - 1)
      : Binomial.binomial(mN, mK).subtract(Binomial.binomial(mN, 2));
  }
}
