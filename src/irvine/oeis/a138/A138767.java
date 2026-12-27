package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A138767 Triangle read by rows: T(n,k) = binomial(n,k)*binomial(2*n-2*k,n-1), n&gt;=1, 0&lt;=k&lt;=floor(n/2+1/2).
 * @author Gregory Morse
 */
public class A138767 extends Sequence1 {

  private int mN = 1;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > (mN + 1) / 2) {
      ++mN;
      mK = 0;
    }
    final int k = mK;
    return Functions.BINOMIAL.z(mN, k).multiply(Functions.BINOMIAL.z(2L * (mN - k), mN - 1));
  }
}
