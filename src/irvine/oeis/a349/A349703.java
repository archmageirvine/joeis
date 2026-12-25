package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A349703 Irregular triangle read by rows where T(n,k) is the number of free trees attaining the maximum terminal Wiener index (A349702) for a tree of n vertices among which k are leaves.
 * @author Gregory Morse
 */
public class A349703 extends Sequence0 {

  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    final Z result = mN <= 2 || (mK & 1) == 0 ? Z.ONE
      : mK == 3 ? Z.valueOf(mN - 1L).square().add(6).divide(12) : Z.valueOf((mN - mK + 1L) / 2);
    if (mN < 3 || mK == mN - 1) {
      ++mN;
      mK = Math.min(mN, 2);
    } else {
      ++mK;
    }
    return result;
  }
}
