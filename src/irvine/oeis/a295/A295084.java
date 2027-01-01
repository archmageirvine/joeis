package irvine.oeis.a295;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A295084 Number of sqrt(n)-smooth numbers &lt;= n.
 * @author Gregory Morse
 */
public class A295084 extends Sequence1 {

  private long mN;
  private long mCount;

  @Override
  public Z next() {
    final long p = Functions.GPF.l(++mN);
    if (mN == 1 || p <= mN / p) {
      ++mCount;
    }
    // When n = p^2, the products p, 2p, ..., (p-1)p also enter.
    if (mN > 1 && p == mN / p) {
      mCount += p - 1;
    }
    return Z.valueOf(mCount);
  }
}
