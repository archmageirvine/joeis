package irvine.oeis.a091;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A091068 a(0) = 0; for n&gt;0, a(n) = a(n-1) - n if that is &gt;= 0, else a(n) = a(n-1) + n - 1.
 * @author Gregory Morse
 */
public class A091068 extends Sequence0 {

  private long mN = -1;
  private long mRank = 0;

  @Override
  public Z next() {
    ++mN;
    if (mN > 0) {
      mRank = mRank >= mN ? mRank - mN : Math.addExact(mRank, mN - 1);
    }
    return Z.valueOf(mRank);
  }
}
