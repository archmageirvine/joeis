package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A158483 Triangle read by rows: T(n,k) = (4k+3)/(n+2k+2)*binomial(2n,n+2k+1).
 * @author Gregory Morse
 */
public class A158483 extends Sequence0 {

  private int mN = 0;
  private int mK = -1;

  @Override
  public Z next() {
    if (++mK > (mN - 1) / 2) {
      ++mN;
      mK = 0;
    }
    final int k = mK;
    return Functions.BINOMIAL.z(2L * mN, mN + 2L * k + 1).multiply(4L * k + 3).divide(mN + 2L * k + 2);
  }
}
