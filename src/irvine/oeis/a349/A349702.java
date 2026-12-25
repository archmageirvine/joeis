package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349702 Irregular triangle read by rows where T(n,k) is the maximum terminal Wiener index for a tree of n vertices among which k are leaves.
 * @author Gregory Morse
 */
public class A349702 extends Sequence0 {

  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    final Z result = Z.valueOf(mK).multiply(mK - 1L)
      .add(Z.valueOf(mN - 1L - mK).multiply(mK / 2).multiply((mK + 1L) / 2));
    if (mN < 3 || mK == mN - 1) {
      ++mN;
      mK = Math.min(mN, 2);
    } else {
      ++mK;
    }
    return result;
  }
}
