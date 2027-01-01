package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A173022 Number of numbers &lt;= n whose binary representation is without isolated ones.
 * @author Gregory Morse
 */
public class A173022 extends Sequence0 {

  private long mN = -1;
  private long mCount = 0;

  @Override
  public Z next() {
    ++mN;
    if ((mN & ~((mN >>> 1) | (mN << 1))) == 0) {
      ++mCount;
    }
    return Z.valueOf(mCount);
  }
}
