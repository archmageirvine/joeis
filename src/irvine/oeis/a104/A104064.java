package irvine.oeis.a104;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A104064 Triangle read by rows: T(n,k)=(-1)^k*(2n/(2n-k))5^(n-k)*binomial(2n-k,k) (0&lt;=k&lt;=n, n&gt;=1).
 * @author Gregory Morse
 */
public class A104064 extends Sequence1 {

  private int mN = 1;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    final int k = mK;
    return Functions.BINOMIAL.z(2 * mN - k, k).multiply(Z.FIVE.pow(mN - k))
      .multiply(((k & 1) == 0 ? 2L : -2L) * mN).divide(2L * mN - k);
  }
}
