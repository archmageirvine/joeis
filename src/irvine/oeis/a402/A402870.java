package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402870 a(n) is the number obtained when the k-digit number n is rounded to nearest tens, then the obtained number is rounded to nearest hundreds, and so on k-1 times. (Examples of rounding: 191-&gt;190-&gt;200; 135-&gt;140-&gt;100.).
 * @author Sean A. Irvine
 */
public class A402870 extends Sequence1 {

  private long mN = 0;
  private long mLim = 10;

  @Override
  public Z next() {
    if (++mN == mLim) {
      mLim *= 10;
    }
    long m = mN;
    for (long r = 5, s = 10; s < mLim; s *= 10, r *= 10) {
      m = ((m + r) / s) * s;
    }
    return Z.valueOf(m);
  }
}
