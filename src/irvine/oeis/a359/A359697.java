package irvine.oeis.a359;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.CarrylessDigitArithmetic;

/**
 * A359697 Triangle T(n,k), n &gt;= 1, 1 &lt;= k &lt;= n, read by rows, where T(n,k) is carryless product n X k base 10.
 * @author Gregory Morse
 */
public class A359697 extends Sequence1 {

  private long mN = 0;
  private long mK = 0;

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 1;
    }
    return CarrylessDigitArithmetic.multiply(10, Z.valueOf(mN), mK);
  }
}
