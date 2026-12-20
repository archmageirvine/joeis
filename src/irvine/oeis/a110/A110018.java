package irvine.oeis.a110;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A110018 Numbers n such that the perfect deficiency of n (A109883) equals the perfect deficiency of n + 1.
 * @author Georg Fischer
 */
public class A110018 extends Sequence1 {

  private long mN = 0;
  private long mPrev = 0;

  private static long deficiency(final long n) {
    long r = n;
    for (final Z d : Jaguar.factor(n).divisorsSorted()) {
      if (d.longValue() > r) {
        break;
      }
      r -= d.longValue();
    }
    return r;
  }

  @Override
  public Z next() {
    while (true) {
      final long prev = mPrev;
      mPrev = deficiency(++mN + 1);
      if (prev == mPrev) {
        return Z.valueOf(mN);
      }
    }
  }
}
