package irvine.oeis.a212;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A212119 Triangle read by rows T(n,k), n&gt;=1, k&gt;=1, where T(n,k) is the number of divisors d of n with min(d, n/d) = k.
 * @author Gregory Morse
 */
public class A212119 extends Sequence1 {

  private long mN = 0;
  private long mK = 0;

  @Override
  public Z next() {
    if (++mK > mN / mK) {
      ++mN;
      mK = 1;
    }
    return mN % mK != 0 ? Z.ZERO : mK == mN / mK ? Z.ONE : Z.TWO;
  }
}
