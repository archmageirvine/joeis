package irvine.oeis.a403;

import irvine.math.LongUtils;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A403030 allocated for Paolo Xausa.
 * @author Sean A. Irvine
 */
public class A403030 extends Sequence2 {

  private long mN = 1;

  @Override
  public Z next() {
    ++mN;
    long max = 0;
    for (long k = 1; k < mN; ++k) {
      if (Functions.GCD.l(k, mN) == 1) {
        max = Math.max(max, LongUtils.modInverse(k, mN) - k);
      }
    }
    return Z.valueOf(mN - max);
  }
}
