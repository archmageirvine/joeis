package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A359350 Irregular triangle T(n,k) (n &gt;= 1, k &gt;= 1) read by rows: row n is constructed by replacing A336811(n,k) with the largest partition into consecutive parts of A000217(A336811(n,k)).
 * @author Gregory Morse
 */
public class A359350 extends Sequence1 {

  private int mN = 0;
  private int mPart = 0;
  private int mValue = 0;
  private Z mCopies = Z.ZERO;

  @Override
  public Z next() {
    if (mValue == 0) {
      while (mCopies.isZero()) {
        if (mPart <= 1) {
          mPart = ++mN;
        } else {
          --mPart;
        }
        // Partitions of n-1 with k-1 ones give blocks of length k.
        final int m = mN - mPart;
        mCopies = m == 0 ? Z.ONE : Functions.PARTITIONS.z(m).subtract(Functions.PARTITIONS.z(m - 1));
      }
      mCopies = mCopies.subtract(1);
      mValue = mPart;
    }
    return Z.valueOf(mValue--);
  }
}
