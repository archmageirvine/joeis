package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.base.BelgianNumbers;

/**
 * A257770 Table read by rows: Row n &gt;= 0 lists numbers k, 0 &lt;= k &lt;= 9, such that n is a Belgian-k number.
 * @author Gregory Morse
 */
public class A257770 extends Sequence0 {

  private long mN = 0;
  private int mMask = 0;

  @Override
  public Z next() {
    if (mMask == 0) {
      mMask = BelgianNumbers.starts(mN++);
    }
    final int k = Integer.numberOfTrailingZeros(mMask);
    mMask &= mMask - 1;
    return Z.valueOf(k);
  }
}
