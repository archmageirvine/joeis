package irvine.oeis.a113;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A113926 Triangle where a(1,1)=1. a(n,m) = GCD of m and sum of terms in row (n-1).
 * @author Gregory Morse
 */
public class A113926 extends Sequence1 {

  private Z mPrevious = Z.ONE;
  private Z mSum = Z.ZERO;
  private long mN = 1;
  private long mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      mPrevious = mSum;
      mSum = Z.ZERO;
      ++mN;
      mK = 1;
    }
    final Z t = mPrevious.gcd(Z.valueOf(mK));
    mSum = mSum.add(t);
    return t;
  }
}
