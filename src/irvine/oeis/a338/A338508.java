package irvine.oeis.a338;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.transform.LcmSubsetCounts;

/**
 * A338508 Irregular table T(n, k) read by rows, n &gt; 0 and k = 1..A000005(n); T(n, k) is the number of nonempty subsets of divisors of n with greatest common divisor of elements equal to the k-th divisor of n.
 * @author Gregory Morse
 */
public class A338508 extends Sequence1 {

  private long mN = 0;
  private Z[] mRow = new Z[0];
  private int mK = 0;

  @Override
  public Z next() {
    if (mK == mRow.length) {
      mRow = Jaguar.factor(++mN).divisorsSorted();
      mK = 0;
    }
    final Z d = mRow[mK++];
    return LcmSubsetCounts.lcmCount(Z.valueOf(mN).divide(d));
  }
}
