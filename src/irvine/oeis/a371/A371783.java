package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.EqualBlockSums;
import irvine.oeis.Sequence1;

/**
 * A371783 Irregular triangle read by rows where T(n,k) is the number of integer partitions of n that can be partitioned into d = A027750(n,k) blocks with equal sums.
 * @author Gregory Morse
 */
public class A371783 extends Sequence1 {

  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    if (mK == mN) {
      ++mN;
      mK = 0;
    }
    while (mN % ++mK != 0) {
      // Only divisors are possible block counts.
    }
    return EqualBlockSums.count(mN, mK);
  }
}
