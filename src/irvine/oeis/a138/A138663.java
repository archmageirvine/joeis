package irvine.oeis.a138;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A138663 a(n) = number of positive integers k, k &lt;= n, where the number of ones in the binary representation of each k is coprime to n.
 * @author Gregory Morse
 */
public class A138663 extends Sequence1 {

  private final long[] mCounts = new long[Long.SIZE];
  private long mN = 0;

  @Override
  public Z next() {
    ++mCounts[Long.bitCount(++mN)];
    long sum = 0;
    for (int k = 1; k < mCounts.length; ++k) {
      if (Functions.GCD.l(k, mN) == 1) {
        sum += mCounts[k];
      }
    }
    return Z.valueOf(sum);
  }
}
